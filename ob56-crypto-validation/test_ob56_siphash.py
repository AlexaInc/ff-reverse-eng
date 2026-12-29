#!/usr/bin/env python3
"""Validate OB56 SipHash24/SipHash13 against native code.

The Python model intentionally reproduces this artifact's nonstandard round
and initialization constant; it is not a claim of standard SipHash equivalence.
"""
from __future__ import annotations

import random
import struct
import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).parent))
from unicorn_native import ElfImage, NativeMachine, u64
import test_ob56_tea_ecb as common

MASK64 = (1 << 64) - 1


def rotl(x: int, b: int) -> int:
    return u64((x << b) | (x >> (64 - b)))


def sip_round(v):
    v0, v1, v2, v3 = v
    v0 = u64(v0 + v1); v1 = rotl(v1, 13) ^ v0; v0 = rotl(v0, 32)
    v2 = u64(v2 + v3); v3 = rotl(v3, 16) ^ v2
    # Native OB56 also omits v2's usual rotation after step 2.
    # OB56's helper does not rotate v0 after this third addition.  This is
    # an artifact-specific deviation from the standard SipHash round.
    v0 = u64(v0 + v3); v3 = rotl(v3, 21) ^ v0
    v2 = u64(v2 + v1); v1 = rotl(v1, 17) ^ v2; v2 = rotl(v2, 32)
    return [v0, v1, v2, v3]


def siphash(c: int, d: int, k0: int, k1: int, head: int, msg: bytes) -> int:
    # The native routine hashes head as its first eight-byte block, followed
    # by msg, then applies its own final-block and round sequence.
    data = struct.pack('<Q', head & MASK64) + msg
    v = [k0 ^ 0x736F6D6570736575, k1 ^ 0x646F72616E646F6D,
         k0 ^ 0x6C7967656E657261, k1 ^ 0x7465646279746573]
    offset = 0
    while offset + 8 <= len(data):
        m = struct.unpack_from('<Q', data, offset)[0]
        v[3] ^= m
        for _ in range(c):
            v = sip_round(v)
        v[0] ^= m
        offset += 8
    last = (len(data) & 0xFF) << 56
    tail = data[offset:]
    for j, b in enumerate(tail):
        last |= b << (j * 8)
    v[3] ^= last
    for _ in range(c):
        v = sip_round(v)
    v[0] ^= last
    v[2] ^= 0xFF
    for _ in range(d):
        v = sip_round(v)
    return v[0] ^ v[1] ^ v[2] ^ v[3]


def main():
    image = ElfImage('/home/user/ff_ob56/split_tmp/lib/arm64-v8a/libil2cpp.so')
    machine = NativeMachine(image)
    machine.map_code(0x86f2000, 0x1000)
    common.setup(machine)
    src = machine.BUFFER
    machine.map_buffer(machine.BUFFER, 0x4000)
    rng = random.Random(0x51F)
    failures = []
    count = 0
    for c, d, entry in [(2, 4, 0x86f25a0), (1, 3, 0x86f29fc)]:
        for n in list(range(0, 33)) + [47, 48, 63, 64, 65]:
            k0 = rng.getrandbits(64)
            k1 = rng.getrandbits(64)
            head = rng.getrandbits(64)
            msg = bytes(rng.randrange(256) for _ in range(256))
            machine.write(src, msg)
            native = machine.call(entry, [k0, k1, head, src, n], count=100000)
            expected = siphash(c, d, k0, k1, head, msg[:n])
            count += 1
            if native != expected:
                failures.append((c, d, n, hex(native), hex(expected)))
                print('FAIL', failures[-1])
                break
        if failures:
            break
    print(f'checked {count} native SipHash cases; failures={len(failures)}')
    if not failures:
        # A fixed vector makes failures reproducible and provides a compact
        # artifact for later wrapper tests.
        k0 = 0x0706050403020100
        k1 = 0x0F0E0D0C0B0A0908
        head = 0x0706050403020100
        msg = bytes(range(8, 64))
        for c, d, entry in [(2, 4, 0x86f25a0), (1, 3, 0x86f29fc)]:
            machine.write(src, msg)
            native = machine.call(entry, [k0, k1, head, src, len(msg)], count=100000)
            expected = siphash(c, d, k0, k1, head, msg)
            print(f'SipHash{c}{d} native={native:#018x} model={expected:#018x}')
            assert native == expected
    image.close()
    if failures:
        raise SystemExit(1)


if __name__ == '__main__':
    main()
