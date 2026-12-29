#!/usr/bin/env python3
"""Validate OB56 LoadXorKey and XorSeed against the native routines."""
from __future__ import annotations

import random
import struct
import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).parent))
from unicorn_native import ElfImage, NativeMachine
import test_ob56_tea_ecb as common
import test_ob56_siphash as sip

CACHE = 0x62020000
KEY = 0x62021000


def label_head(low: int, high: int, version: int) -> int:
    return low | (high << 16) | (version << 32)


def main():
    image = ElfImage('/home/user/ff_ob56/split_tmp/lib/arm64-v8a/libil2cpp.so')
    machine = NativeMachine(image)
    machine.map_code(0x86f2000, 0x1000)
    common.setup(machine)
    machine.map_buffer(CACHE, 0x1000)
    rng = random.Random(0x4B)
    failures = []
    for case in range(20):
        key = bytes(rng.randrange(256) for _ in range(16))
        common.make_array(machine, KEY, key)
        machine.write(CACHE, b'\0' * 0x48)
        machine.call(0x86f241c, [CACHE, KEY], count=100000)
        words = struct.unpack('<4I', key)
        k0 = words[0] | (words[1] << 32)
        k1 = words[2] | (words[3] << 32)
        enc_head_0 = label_head(0x4E43, 0x5845, 1)
        enc_head_1 = label_head(0x4E43, 0x5845, 2)
        mac_head_0 = label_head(0x4143, 0x584D, 1)
        mac_head_1 = label_head(0x4143, 0x584D, 2)
        expected = [
            k0,
            k1,
            sip.siphash(2, 4, k0, k1, enc_head_0, b''),
            sip.siphash(2, 4, k0, k1, enc_head_1, b''),
            sip.siphash(2, 4, k0, k1, mac_head_0, b''),
            sip.siphash(2, 4, k0, k1, mac_head_1, b''),
        ]
        native = list(struct.unpack('<6Q', machine.read(CACHE + 0x10, 48)))
        if native != expected or machine.read(CACHE + 0x40, 1) != b'\x01':
            failures.append((case, [hex(x) for x in native], [hex(x) for x in expected]))
            print('FAIL load', failures[-1])
            break
        head = rng.getrandbits(64)
        native_seed = machine.call(0x86f27b8, [CACHE, head], count=100000)
        expected_seed = sip.siphash(2, 4, expected[2], expected[3], head, b'')
        if native_seed != expected_seed:
            failures.append((case, 'seed', hex(native_seed), hex(expected_seed)))
            print('FAIL seed', failures[-1])
            break
    print(f'checked {case + 1} native LoadXorKey/XorSeed cases; failures={len(failures)}')
    if not failures:
        print('label heads', [hex(x) for x in [enc_head_0, enc_head_1, mac_head_0, mac_head_1]])
    image.close()
    if failures:
        raise SystemExit(1)


if __name__ == '__main__':
    main()
