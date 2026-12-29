#!/usr/bin/env python3
"""Validate OB56 TeaEncryptECB against an independent TEA model."""
from __future__ import annotations

import random
import struct
import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).parent))
from unicorn_native import ElfImage, NativeMachine
import test_ob56_tea_ecb as common

TEMP = 0x62080000
KEY_ARRAY = 0x62081000
INPUT = 0x62082000
OUTPUT = 0x62083000
ENC_K = 0x62084000
DELTA = 0x9E3779B9
ROUNDS = 16
MASK = 0xFFFFFFFF


def encrypt_block(block: bytes, key: bytes) -> bytes:
    v0, v1 = struct.unpack('<II', block)
    k0, k1, k2, k3 = struct.unpack('<IIII', key)
    total = 0
    for _ in range(ROUNDS):
        total = (total + DELTA) & MASK
        v0 = (v0 + ((((v1 << 4) & MASK) + k0) ^ ((v1 + total) & MASK) ^ ((v1 >> 5) + k1))) & MASK
        v1 = (v1 + ((((v0 << 4) & MASK) + k2) ^ ((v0 + total) & MASK) ^ ((v0 >> 5) + k3))) & MASK
    return struct.pack('<II', v0, v1)


def main():
    image = ElfImage('/home/user/ff_ob56/split_tmp/lib/arm64-v8a/libil2cpp.so')
    machine = NativeMachine(image)
    machine.map_code(0x86f2000, 0x1000)
    machine.map_code(0x9cbd000, 0x2000)
    common.setup(machine)
    machine.map_buffer(TEMP, 0x1000)
    common.make_array(machine, ENC_K, b'\0' * 16)
    common.put64(machine, TEMP + 0x28, ENC_K)
    rng = random.Random(0xECB)
    failures = []
    for case in range(40):
        key = bytes(rng.randrange(256) for _ in range(16))
        plaintext = bytes(rng.randrange(256) for _ in range(8))
        common.make_array(machine, KEY_ARRAY, key)
        common.make_array(machine, INPUT, plaintext)
        common.make_array(machine, OUTPUT, b'\xa5' * 32)
        # As with decryption, the native ECB routine reads the input block at
        # offset zero.  The output index is honored independently.
        machine.call(0x86f213c, [TEMP, INPUT, 8, KEY_ARRAY, OUTPUT, 8], count=100000)
        native = machine.read(OUTPUT + 0x20 + 8, 8)
        expected = encrypt_block(plaintext, key)
        if native != expected:
            failures.append((case, native.hex(), expected.hex()))
            print('FAIL', failures[-1])
            break
        if machine.read(OUTPUT + 0x20, 8) != b'\xa5' * 8:
            failures.append((case, 'prefix overwritten'))
            print('FAIL', failures[-1])
            break
    print(f'checked {case + 1} native TeaEncryptECB cases; failures={len(failures)}')
    image.close()
    if failures:
        raise SystemExit(1)


if __name__ == '__main__':
    main()
