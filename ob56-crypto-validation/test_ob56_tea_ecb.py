#!/usr/bin/env python3
"""Native OB56 TeaDecryptECB tests with synthetic IL2CPP arrays."""
from __future__ import annotations

import random
import struct
import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).parent))
from unicorn_native import ElfImage, NativeMachine

DELTA = 0x9E3779B9
ROUNDS = 16
LOG_ROUNDS = 4
MASK32 = 0xFFFFFFFF

# Synthetic managed objects.  These addresses do not overlap ELF mappings.
TEMP = 0x62000000
CLASS_CELL = 0x63000000
CLASS = 0x63001000
FIELD_INFO = 0x63002000
GUARD = 0xacf6000
CLASS_GOT = 0xa474ba0


def put32(machine: NativeMachine, address: int, value: int):
    machine.write(address, struct.pack('<I', value & MASK32))


def put64(machine: NativeMachine, address: int, value: int):
    machine.write(address, struct.pack('<Q', value & ((1 << 64) - 1)))


mapped_array_pages = set()


def make_array(machine: NativeMachine, address: int, data: bytes, length: int | None = None):
    page = address & ~0xFFF
    if page not in mapped_array_pages:
        machine.map_buffer(address, 0x1000)
        mapped_array_pages.add(page)
    put32(machine, address + 0x18, len(data) if length is None else length)
    machine.write(address + 0x20, data)
    return address


def setup(machine: NativeMachine):
    # Skip per-type initialization guards; the test supplies the class data
    # explicitly instead of running the IL2CPP runtime initializer.
    machine.uc.mem_map(GUARD, 0x1000)
    machine.write(GUARD + 0x790, b'\x01' * 0x20)
    machine.image.map_pages(machine.uc, CLASS_GOT & ~0xFFF, 0x1000)
    put64(machine, CLASS_GOT, CLASS_CELL)
    machine.map_buffer(CLASS_CELL, 0x4000)
    put64(machine, CLASS_CELL, CLASS)
    put64(machine, CLASS + 0xb8, FIELD_INFO)
    put32(machine, CLASS + 0xe0, 1)
    put32(machine, FIELD_INFO + 0x10, DELTA)
    put32(machine, FIELD_INFO + 0x14, ROUNDS)
    put32(machine, FIELD_INFO + 0x18, LOG_ROUNDS)


def tea_decrypt_block(block: bytes, key: bytes) -> bytes:
    v0, v1 = struct.unpack('<II', block)
    k0, k1, k2, k3 = struct.unpack('<IIII', key)
    total = (DELTA * (1 << LOG_ROUNDS)) & MASK32
    for _ in range(ROUNDS):
        v1 = (v1 - ((((v0 << 4) & MASK32) + k2) ^ ((v0 + total) & MASK32) ^ ((v0 >> 5) + k3))) & MASK32
        v0 = (v0 - ((((v1 << 4) & MASK32) + k0) ^ ((v1 + total) & MASK32) ^ ((v1 >> 5) + k1))) & MASK32
        total = (total - DELTA) & MASK32
    return struct.pack('<II', v0, v1)


def main():
    image = ElfImage('/home/user/ff_ob56/split_tmp/lib/arm64-v8a/libil2cpp.so')
    machine = NativeMachine(image)
    # ECB, IntToBytes, and the valid-path array word reader.
    machine.map_code(0x86f1824, 0x1000)
    machine.map_code(0x86f22fc, 0x1000)
    machine.map_code(0x9cbdf40, 0x1000)
    setup(machine)

    # Temporary TeaDecTempBuffer object and its array fields.
    machine.map_buffer(TEMP, 0x1000)
    dest = make_array(machine, 0x62001000, b'\0' * 32)
    zero = make_array(machine, 0x62002000, b'\0' * 8)
    iv_pre = make_array(machine, 0x62003000, b'\0' * 8)
    iv_cur = make_array(machine, 0x62004000, b'\0' * 8)
    dec_k = make_array(machine, 0x62005000, b'\0' * 16)
    xor_key = make_array(machine, 0x62006000, b'\0' * 16)
    for offset, value in [(0x10, dest), (0x18, zero), (0x20, iv_pre), (0x28, iv_cur), (0x30, dec_k), (0x38, xor_key)]:
        put64(machine, TEMP + offset, value)

    rng = random.Random(0x7EA)
    failures = []
    for case in range(40):
        key = bytes(rng.randrange(256) for _ in range(16))
        plaintext = bytes(rng.randrange(256) for _ in range(16))
        # Encrypt with the inverse Python TEA model to make a known ciphertext.
        # Use a local encryption implementation for test-vector generation.
        def encrypt(block):
            v0, v1 = struct.unpack('<II', block)
            k0, k1, k2, k3 = struct.unpack('<IIII', key)
            total = 0
            for _ in range(ROUNDS):
                total = (total + DELTA) & MASK32
                v0 = (v0 + ((((v1 << 4) & MASK32) + k0) ^ ((v1 + total) & MASK32) ^ ((v1 >> 5) + k1))) & MASK32
                v1 = (v1 + ((((v0 << 4) & MASK32) + k2) ^ ((v0 + total) & MASK32) ^ ((v0 >> 5) + k3))) & MASK32
            return struct.pack('<II', v0, v1)
        ciphertext = encrypt(plaintext[:8]) + encrypt(plaintext[8:])
        # ECB reads the first block of pInBuf; inBufIndex is not used by
        # this native routine.  Put the second block at offset zero and use
        # outBufIndex=8 to verify the independent output offset.
        inp = make_array(machine, 0x62007000, ciphertext[8:])
        key_array = make_array(machine, 0x62008000, key)
        out = make_array(machine, 0x62009000, b'\xa5' * 32)
        machine.call(0x86f1824, [TEMP, inp, 8, key_array, out, 8], count=100000)
        native = machine.read(out + 0x20 + 8, 8)
        expected = plaintext[8:]
        if native != expected:
            failures.append((case, native.hex(), expected.hex()))
            print('FAIL', failures[-1])
            break
        # The first output block must remain untouched.
        if machine.read(out + 0x20, 8) != b'\xa5' * 8:
            failures.append((case, 'prefix overwritten'))
            print('FAIL', failures[-1])
            break
    print(f'checked {case + 1 if not failures else case + 1} native ECB cases; failures={len(failures)}')
    if not failures:
        key = bytes(range(16))
        block = bytes(range(8, 16))
        # Print a native/model vector using a fresh output array.
        inp = make_array(machine, 0x6200a000, block)
        key_array = make_array(machine, 0x6200b000, key)
        out = make_array(machine, 0x6200c000, b'\0' * 8)
        machine.call(0x86f1824, [TEMP, inp, 0, key_array, out, 0], count=100000)
        print('native decrypt', machine.read(out + 0x20, 8).hex(), 'model', tea_decrypt_block(block, key).hex())
    image.close()
    if failures:
        raise SystemExit(1)


if __name__ == '__main__':
    main()
