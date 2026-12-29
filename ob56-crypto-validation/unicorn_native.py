#!/usr/bin/env python3
"""Small, bounded ARM64 Unicorn runner for individual libil2cpp routines.

The ELF is read through pyelftools; no native library is loaded or executed by
the host.  Only explicitly requested virtual-address pages are mapped.
"""
from __future__ import annotations

import mmap
import struct
from pathlib import Path
from typing import Iterable, Sequence

from elftools.elf.elffile import ELFFile
from unicorn import (
    Uc, UC_ARCH_ARM64, UC_MODE_ARM, UC_PROT_ALL,
    UC_HOOK_CODE, UC_HOOK_MEM_INVALID,
    UcError,
)
from unicorn.arm64_const import (
    UC_ARM64_REG_X0, UC_ARM64_REG_X1, UC_ARM64_REG_X2, UC_ARM64_REG_X3,
    UC_ARM64_REG_X4, UC_ARM64_REG_X5, UC_ARM64_REG_X6, UC_ARM64_REG_X7,
    UC_ARM64_REG_X30, UC_ARM64_REG_SP, UC_ARM64_REG_PC,
)

MASK64 = (1 << 64) - 1


class ElfImage:
    def __init__(self, path: str | Path):
        self.path = Path(path)
        self._file = self.path.open("rb")
        self.elf = ELFFile(self._file)
        if self.elf["e_machine"] != "EM_AARCH64":
            raise ValueError("only ARM64 ELF images are supported")
        self.mm = mmap.mmap(self._file.fileno(), 0, access=mmap.ACCESS_READ)
        self.segments = [s for s in self.elf.iter_segments() if s["p_type"] == "PT_LOAD"]

    def close(self):
        self.mm.close()
        self._file.close()

    def file_offset(self, va: int, size: int = 1) -> int | None:
        for seg in self.segments:
            start = int(seg["p_vaddr"])
            if start <= va and va + size <= start + int(seg["p_filesz"]):
                return int(seg["p_offset"]) + va - start
        return None

    def read_va(self, va: int, size: int) -> bytes:
        off = self.file_offset(va, size)
        if off is None:
            raise ValueError(f"VA range {va:#x}..{va + size:#x} is not file-backed")
        return self.mm[off:off + size]

    def map_pages(self, uc: Uc, start: int, size: int):
        """Map and populate whole pages intersecting [start, start+size)."""
        first = start & ~0xFFF
        last = (start + size - 1) & ~0xFFF
        for page in range(first, last + 1, 0x1000):
            # Map one page at a time.  A page is expected to belong to one
            # PT_LOAD segment for the bounded routines used by this harness.
            data = self.read_va(page, 0x1000)
            uc.mem_map(page, 0x1000, UC_PROT_ALL)
            uc.mem_write(page, data)


class NativeMachine:
    STACK = 0x70000000
    STACK_SIZE = 0x20000
    SENTINEL = 0x71000000
    BUFFER = 0x60000000

    def __init__(self, image: ElfImage):
        self.image = image
        self.uc = Uc(UC_ARCH_ARM64, UC_MODE_ARM)
        self.uc.mem_map(self.STACK, self.STACK_SIZE, UC_PROT_ALL)
        self.uc.reg_write(UC_ARM64_REG_SP, self.STACK + self.STACK_SIZE - 0x100)
        self.trace: list[int] = []
        self.invalid: list[str] = []
        self._code_pages: set[int] = set()
        self._buffer_pages: set[int] = set()
        self.uc.hook_add(UC_HOOK_CODE, self._code)
        self.uc.hook_add(UC_HOOK_MEM_INVALID, self._invalid)

    def _code(self, uc: Uc, address: int, size: int, _user_data):
        # Keep the trace bounded even for an accidental loop.
        if len(self.trace) < 20000:
            self.trace.append(address)

    def _invalid(self, uc: Uc, access: int, address: int, size: int, value: int, _user_data):
        self.invalid.append(f"access={access} address={address:#x} size={size} value={value:#x} pc={uc.reg_read(UC_ARM64_REG_PC):#x}")
        return False

    def map_code(self, start: int, size: int):
        first = start & ~0xFFF
        last = (start + size - 1) & ~0xFFF
        for page in range(first, last + 1, 0x1000):
            if page not in self._code_pages:
                self.image.map_pages(self.uc, page, 0x1000)
                self._code_pages.add(page)

    def map_buffer(self, address: int, size: int, data: bytes = b""):
        page = address & ~0xFFF
        end = (address + size + 0xFFF) & ~0xFFF
        if end <= page:
            end = page + 0x1000
        for mapped_page in range(page, end, 0x1000):
            if mapped_page not in self._buffer_pages:
                self.uc.mem_map(mapped_page, 0x1000, UC_PROT_ALL)
                self._buffer_pages.add(mapped_page)
        self.uc.mem_write(address, data)
        return address

    def call(self, entry: int, args: Sequence[int] = (), *, count: int = 100000) -> int:
        regs = [UC_ARM64_REG_X0, UC_ARM64_REG_X1, UC_ARM64_REG_X2, UC_ARM64_REG_X3,
                UC_ARM64_REG_X4, UC_ARM64_REG_X5, UC_ARM64_REG_X6, UC_ARM64_REG_X7]
        for reg in regs:
            self.uc.reg_write(reg, 0)
        for reg, value in zip(regs, args):
            self.uc.reg_write(reg, int(value) & MASK64)
        self.uc.reg_write(UC_ARM64_REG_X30, self.SENTINEL)
        self.uc.reg_write(UC_ARM64_REG_SP, self.STACK + self.STACK_SIZE - 0x100)
        self.trace.clear()
        self.invalid.clear()
        try:
            self.uc.emu_start(entry, self.SENTINEL, count=count)
        except UcError as exc:
            raise RuntimeError(f"Unicorn {exc}; pc={self.uc.reg_read(UC_ARM64_REG_PC):#x}; invalid={self.invalid}; tail={[hex(x) for x in self.trace[-12:]]}") from exc
        if self.invalid:
            raise RuntimeError(f"invalid memory access: {self.invalid}; tail={[hex(x) for x in self.trace[-12:]]}")
        return self.uc.reg_read(UC_ARM64_REG_X0) & MASK64

    def read(self, address: int, size: int) -> bytes:
        return bytes(self.uc.mem_read(address, size))

    def write(self, address: int, data: bytes):
        self.uc.mem_write(address, data)


def u64(x: int) -> int:
    return x & MASK64


def main():
    # A minimal smoke test: XorHead packs three integer fields into x0.
    image = ElfImage('/home/user/ff_ob56/split_tmp/lib/arm64-v8a/libil2cpp.so')
    machine = NativeMachine(image)
    machine.map_code(0x86f27a4, 0x1000)
    got = machine.call(0x86f27a4, [0x11223344, 0x5566, 0x7788])
    print(f"XorHead(0x11223344,0x5566,0x7788) = {got:#018x}")
    assert got == 0x7788556611223344
    # XorStream: eight input bytes are transformed in two 32-bit lanes.
    machine.map_buffer(machine.BUFFER, 0x1000)
    inp = bytes(range(16))
    out = machine.BUFFER + 0x100
    machine.write(machine.BUFFER, inp)
    machine.write(out, b'\0' * 16)
    machine.call(0x86f282c, [0, machine.BUFFER, out, 16], count=10000)
    print('XorStream(input=00..0f, seed=0) =', machine.read(out, 16).hex())
    image.close()


if __name__ == '__main__':
    main()
