#!/usr/bin/env python3
"""Compare the OB56 native XorStream with an independent Python model."""
from __future__ import annotations

import random
import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).parent))
from unicorn_native import ElfImage, NativeMachine, u64

MASK64 = (1 << 64) - 1
MASK32 = (1 << 32) - 1
FALLBACK = 0x9E3779B97F4A7C15
MUL = 0x2545F4914F6CDD1D


def xorshift(x: int) -> int:
    x = u64(x ^ (x >> 12))
    x = u64(x ^ u64(x << 25))
    x = u64(x ^ (x >> 27))
    return x


def model(seed: int, src: bytes, n: int) -> bytes:
    state = seed & MASK64
    if state == 0:
        state = FALLBACK
    src = bytes(src) + b'\0' * max(0, n - len(src))
    dst = bytearray(n)
    offset = 0
    while n - offset >= 8:
        state = xorshift(state)
        product = u64(state * MUL)
        key = product.to_bytes(8, 'little')
        for j in range(8):
            dst[offset + j] = src[offset + j] ^ key[j]
        offset += 8
    if offset < n:
        state = xorshift(state)
        product = u64(state * MUL)
        for j in range(n - offset):
            dst[offset + j] = src[offset + j] ^ ((product >> ((j * 8) & 0x38)) & 0xff)
    return bytes(dst)


def main():
    image = ElfImage('/home/user/ff_ob56/split_tmp/lib/arm64-v8a/libil2cpp.so')
    machine = NativeMachine(image)
    machine.map_code(0x86f282c, 0x1000)
    src_addr = machine.BUFFER
    dst_addr = machine.BUFFER + 0x1000
    machine.map_buffer(machine.BUFFER, 0x4000)
    rng = random.Random(0x0B56)
    cases = []
    for seed in [0, 1, 0x11223344, 0x0123456789abcdef, MASK64]:
        for n in list(range(0, 33)) + [47, 48, 63, 64, 65]:
            src = bytes(rng.randrange(256) for _ in range(256))
            cases.append((seed, src, n))
    failures = []
    for index, (seed, src, n) in enumerate(cases):
        machine.write(src_addr, src)
        machine.write(dst_addr, b'\xa5' * 256)
        machine.call(0x86f282c, [seed, src_addr, dst_addr, n], count=20000)
        native = machine.read(dst_addr, n)
        expected = model(seed, src, n)
        if native != expected:
            failures.append((index, seed, n, native.hex(), expected.hex()))
            print('FAIL', failures[-1])
            break
        # Ensure the routine did not write beyond the requested output length.
        guard = machine.read(dst_addr + n, 32)
        if guard != b'\xa5' * 32:
            failures.append((index, seed, n, 'guard overwritten', guard.hex()))
            print('FAIL', failures[-1])
            break
    print(f'checked {len(cases) if not failures else index + 1} native cases; failures={len(failures)}')
    if not failures:
        for seed, n in [(0, 0), (0, 1), (0, 8), (0, 9), (1, 16), (0x0123456789abcdef, 65)]:
            src = bytes(range(256))
            print(f'seed={seed:#x} n={n} native/model={model(seed, src, n).hex()}')
    image.close()
    if failures:
        raise SystemExit(1)


if __name__ == '__main__':
    main()
