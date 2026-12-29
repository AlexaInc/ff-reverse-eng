#!/usr/bin/env python3
"""Native OB56 TEA wrapper round trips with bounded IL2CPP array stubs."""
from __future__ import annotations

import random
import struct
import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).parent))
from unicorn import UC_HOOK_CODE
from unicorn.arm64_const import (
    UC_ARM64_REG_PC, UC_ARM64_REG_X0, UC_ARM64_REG_X1, UC_ARM64_REG_X2,
    UC_ARM64_REG_X3, UC_ARM64_REG_X4, UC_ARM64_REG_X30,
)
from unicorn_native import ElfImage, NativeMachine
import test_ob56_tea_ecb as common

ENC_TEMP = 0x62070000
DEC_TEMP = 0x62071000
ENC_SRC = 0x62072000
ENC_IV_PLAIN = 0x62073000
ENC_IV_CRYPT = 0x62074000
ENC_K = 0x62075000
DEC_DEST = 0x62076000
DEC_ZERO = 0x62077000
DEC_IV_PRE = 0x62078000
DEC_IV_CUR = 0x62079000
DEC_K = 0x6207A000
INPUT = 0x6207B000
KEY = 0x6207C000
ENC_OUT = 0x6207D000
DEC_OUT = 0x6207E000
OUT_LEN = 0x63040000
DEC_OUT_LEN = 0x63041000
COPY_HELPER = 0x9D61B08


def put64(machine, address, value):
    machine.write(address, struct.pack('<Q', value))


def get32(machine, address):
    return struct.unpack('<I', machine.read(address, 4))[0]


def install_copy_stub(machine):
    calls = []

    def hook(uc, address, size, _user_data):
        if address != COPY_HELPER:
            return
        regs = [uc.reg_read(r) for r in [UC_ARM64_REG_X0, UC_ARM64_REG_X1,
                 UC_ARM64_REG_X2, UC_ARM64_REG_X3, UC_ARM64_REG_X4]]
        src, src_index, dst, dst_index, count = regs
        calls.append((src, src_index, dst, dst_index, count))
        if count:
            if not src or not dst:
                raise RuntimeError(f'null block-copy array: {calls[-1]!r}')
            src_len = get32(machine, src + 0x18)
            dst_len = get32(machine, dst + 0x18)
            if src_index < 0 or dst_index < 0 or src_index + count > src_len or dst_index + count > dst_len:
                raise RuntimeError(f'block-copy bounds failure: {calls[-1]!r}, lengths={(src_len, dst_len)!r}')
            data = machine.read(src + 0x20 + src_index, count)
            machine.write(dst + 0x20 + dst_index, data)
        uc.reg_write(UC_ARM64_REG_X0, 0)
        uc.reg_write(UC_ARM64_REG_PC, uc.reg_read(UC_ARM64_REG_X30))

    machine.uc.hook_add(UC_HOOK_CODE, hook)
    return calls


def main():
    image = ElfImage('/home/user/ff_ob56/split_tmp/lib/arm64-v8a/libil2cpp.so')
    machine = NativeMachine(image)
    machine.map_code(0x86f1000, 0x1000)
    machine.map_code(0x86f2000, 0x1000)
    machine.map_code(0x9cbd000, 0x2000)
    machine.map_code(COPY_HELPER, 0x1000)
    common.setup(machine)
    calls = install_copy_stub(machine)

    for address in [ENC_TEMP, DEC_TEMP]:
        machine.map_buffer(address, 0x1000)
        machine.write(address, b'\0' * 0x100)
    for offset, value in [(0x10, ENC_SRC), (0x18, ENC_IV_PLAIN), (0x20, ENC_IV_CRYPT), (0x28, ENC_K)]:
        put64(machine, ENC_TEMP + offset, value)
    for offset, value in [(0x10, DEC_DEST), (0x18, DEC_ZERO), (0x20, DEC_IV_PRE), (0x28, DEC_IV_CUR), (0x30, DEC_K)]:
        put64(machine, DEC_TEMP + offset, value)
    for address in [OUT_LEN, DEC_OUT_LEN]:
        machine.map_buffer(address, 0x1000)

    rng = random.Random(0x7EA)
    failures = []
    lengths = [8, 16, 24, 32, 40, 64]
    for case, n in enumerate(lengths):
        key = bytes(rng.randrange(256) for _ in range(16))
        plaintext = bytes(rng.randrange(256) for _ in range(n))
        common.make_array(machine, KEY, key)
        common.make_array(machine, INPUT, plaintext + bytes(512 - n), length=n)
        common.make_array(machine, ENC_SRC, b'\0' * 512)
        common.make_array(machine, ENC_IV_PLAIN, b'\0' * 8)
        common.make_array(machine, ENC_IV_CRYPT, b'\0' * 8)
        common.make_array(machine, ENC_K, b'\0' * 16)
        common.make_array(machine, DEC_DEST, b'\0' * 512)
        common.make_array(machine, DEC_ZERO, b'\0' * 8)
        common.make_array(machine, DEC_IV_PRE, b'\0' * 8)
        common.make_array(machine, DEC_IV_CUR, b'\0' * 8)
        common.make_array(machine, DEC_K, b'\0' * 16)
        common.make_array(machine, ENC_OUT, b'\xa5' * 512)
        common.make_array(machine, DEC_OUT, b'\x5a' * 512)
        machine.write(OUT_LEN, b'\0' * 4)
        # TeaDecrypt treats pOutBufLen as an in/out capacity/length value.
        machine.write(DEC_OUT_LEN, struct.pack('<I', 512))
        calls.clear()
        machine.call(0x86f1a80, [ENC_TEMP, INPUT, n, KEY, ENC_OUT, OUT_LEN], count=300000)
        encrypted_len = get32(machine, OUT_LEN)
        encrypted = machine.read(ENC_OUT + 0x20, encrypted_len) if encrypted_len <= 512 else b''
        if encrypted_len < 16 or encrypted_len % 8 or encrypted_len > 512:
            failures.append(('encrypt-length', case, n, encrypted_len, calls[-10:]))
            print('FAIL', failures[-1])
            break
        machine.call(0x86f1248, [DEC_TEMP, ENC_OUT, encrypted_len, KEY, DEC_OUT, DEC_OUT_LEN], count=300000)
        decrypted_len = get32(machine, DEC_OUT_LEN)
        decrypted = machine.read(DEC_OUT + 0x20, decrypted_len) if decrypted_len <= 512 else b''
        if decrypted_len != n or decrypted != plaintext:
            failures.append(('roundtrip', case, n, encrypted_len, decrypted_len, decrypted.hex(), plaintext.hex(), calls[-20:]))
            print('FAIL', failures[-1])
            break
    print(f'checked {case + 1} native TEA wrapper round trips; failures={len(failures)}; copy_calls={len(calls)}')
    if not failures:
        print('last encrypted length', encrypted_len, 'last decrypted length', decrypted_len)
    image.close()
    if failures:
        raise SystemExit(1)


if __name__ == '__main__':
    main()
