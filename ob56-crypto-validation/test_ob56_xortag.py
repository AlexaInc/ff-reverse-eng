#!/usr/bin/env python3
"""Native OB56 XorTag differential test."""
from __future__ import annotations

import random
import struct
import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).parent))
from unicorn_native import ElfImage, NativeMachine
import test_ob56_tea_ecb as common
import test_ob56_siphash as sip

CACHE = 0x62010000
MSG = 0x62011000


def main():
    image = ElfImage('/home/user/ff_ob56/split_tmp/lib/arm64-v8a/libil2cpp.so')
    machine = NativeMachine(image)
    machine.map_code(0x86f2000, 0x1000)
    common.setup(machine)
    machine.map_buffer(CACHE, 0x1000)
    machine.map_buffer(MSG, 0x1000)
    rng = random.Random(0x7A6)
    failures = []
    count = 0
    for n in list(range(0, 33)) + [47, 48, 63, 64, 65, 256]:
        k0 = rng.getrandbits(64)
        k1 = rng.getrandbits(64)
        head = rng.getrandbits(64)
        msg = bytes(rng.randrange(256) for _ in range(256))
        machine.write(CACHE + 0x30, struct.pack('<QQ', k0, k1))
        machine.write(MSG, msg)
        native = machine.call(0x86f2bd8, [CACHE, head, MSG, n], count=100000)
        h = sip.siphash(1, 3, k0, k1, head, msg[:n])
        expected = ((h >> 32) ^ (h & 0xFFFFFFFF)) & 0xFFFFFFFF
        count += 1
        if native != expected:
            failures.append((n, hex(native), hex(expected)))
            print('FAIL', failures[-1])
            break
    print(f'checked {count} native XorTag cases; failures={len(failures)}')
    image.close()
    if failures:
        raise SystemExit(1)


if __name__ == '__main__':
    main()
