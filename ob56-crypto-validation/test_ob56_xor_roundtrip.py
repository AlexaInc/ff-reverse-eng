#!/usr/bin/env python3
"""End-to-end native OB56 XOR encrypt/decrypt differential tests."""
from __future__ import annotations

import random
import struct
import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).parent))
from unicorn_native import ElfImage, NativeMachine
import test_ob56_tea_ecb as common
import test_ob56_siphash as sip
import test_ob56_xor_stream as xs
import test_ob56_xor_key as xk

ENC_TEMP = 0x62030000
DEC_TEMP = 0x62040000
ENC_CACHE = 0x62050000
DEC_CACHE = 0x62051000
KEY = 0x62060000
PLAIN = 0x62061000
ENC_OUT = 0x62062000
CIPHER = 0x62063000
DEC_OUT = 0x62064000
OUT_LEN = 0x63030000
DEC_OUT_LEN = 0x63031000
NONCE_OUT = 0x63032000


def put64(machine, address, value):
    machine.write(address, struct.pack('<Q', value))


def get32(machine, address):
    return struct.unpack('<I', machine.read(address, 4))[0]


def key_material(key: bytes):
    words = struct.unpack('<4I', key)
    k0 = words[0] | (words[1] << 32)
    k1 = words[2] | (words[3] << 32)
    enc0 = sip.siphash(2, 4, k0, k1, xk.label_head(0x4E43, 0x5845, 1), b'')
    enc1 = sip.siphash(2, 4, k0, k1, xk.label_head(0x4E43, 0x5845, 2), b'')
    mac0 = sip.siphash(2, 4, k0, k1, xk.label_head(0x4143, 0x584D, 1), b'')
    mac1 = sip.siphash(2, 4, k0, k1, xk.label_head(0x4143, 0x584D, 2), b'')
    return k0, k1, enc0, enc1, mac0, mac1


def model_packet(key: bytes, nonce: int, cmd: int, plaintext: bytes):
    _, _, enc0, enc1, mac0, mac1 = key_material(key)
    n = len(plaintext)
    head = (nonce & 0xFFFFFFFF) | ((cmd & 0xFFFF) << 32) | ((n & 0xFFFF) << 48)
    seed = sip.siphash(2, 4, enc0, enc1, head, b'')
    ciphertext = xs.model(seed, plaintext, n)
    h = sip.siphash(1, 3, mac0, mac1, head, ciphertext)
    tag = ((h >> 32) ^ (h & 0xFFFFFFFF)) & 0xFFFFFFFF
    return struct.pack('<I', nonce) + ciphertext + struct.pack('<I', tag), head, seed


def main():
    image = ElfImage('/home/user/ff_ob56/split_tmp/lib/arm64-v8a/libil2cpp.so')
    machine = NativeMachine(image)
    machine.map_code(0x86f2000, 0x1000)
    common.setup(machine)
    for address in [ENC_TEMP, DEC_TEMP, ENC_CACHE, DEC_CACHE]:
        machine.map_buffer(address, 0x1000)
        machine.write(address, b'\0' * 0x100)
    put64(machine, ENC_TEMP + 0x30, ENC_CACHE)
    put64(machine, DEC_TEMP + 0x38, DEC_CACHE)
    for address in [OUT_LEN, DEC_OUT_LEN, NONCE_OUT]:
        machine.map_buffer(address, 0x1000)
    rng = random.Random(0xB56)
    failures = []
    lengths = [8, 9, 15, 16, 17, 31, 32, 33, 47, 48, 63, 64, 65, 128, 256]
    for case, n in enumerate(lengths):
        key = bytes(rng.randrange(256) for _ in range(16))
        nonce = rng.getrandbits(32)
        cmd = rng.getrandbits(16)
        plaintext = bytes(rng.randrange(256) for _ in range(n))
        common.make_array(machine, KEY, key)
        common.make_array(machine, PLAIN, plaintext + bytes(256 - n), length=n)
        common.make_array(machine, ENC_OUT, b'\xa5' * 512)
        machine.write(OUT_LEN, b'\0' * 4)
        result = machine.call(0x86f2c68, [ENC_TEMP, KEY, nonce, cmd, PLAIN, n, ENC_OUT, OUT_LEN], count=200000)
        packet_len = get32(machine, OUT_LEN)
        packet = machine.read(ENC_OUT + 0x20, packet_len) if packet_len <= 512 else b''
        expected, head, seed = model_packet(key, nonce, cmd, plaintext)
        if result != 1 or packet_len != n + 8 or packet != expected:
            failures.append(('encrypt', case, n, result, packet_len, packet.hex(), expected.hex()))
            print('FAIL', failures[-1])
            break
        common.make_array(machine, CIPHER, packet + bytes(512 - len(packet)), length=len(packet))
        common.make_array(machine, DEC_OUT, b'\x5a' * 512)
        machine.write(DEC_OUT_LEN, b'\0' * 4)
        machine.write(NONCE_OUT, b'\0' * 4)
        result = machine.call(0x86f2e00, [DEC_TEMP, KEY, cmd, CIPHER, n + 8, DEC_OUT, DEC_OUT_LEN, NONCE_OUT], count=200000)
        plain_len = get32(machine, DEC_OUT_LEN)
        native_nonce = get32(machine, NONCE_OUT)
        native_plain = machine.read(DEC_OUT + 0x20, plain_len) if plain_len <= 512 else b''
        if result != 1 or plain_len != n or native_nonce != nonce or native_plain != plaintext:
            failures.append(('decrypt', case, n, result, plain_len, native_nonce, native_plain.hex(), plaintext.hex()))
            print('FAIL', failures[-1])
            break
        # Corrupt only the tag; decryption must fail before producing plaintext.
        damaged = bytearray(packet)
        damaged[-1] ^= 0x80
        common.make_array(machine, CIPHER, bytes(damaged) + bytes(512 - len(damaged)), length=len(damaged))
        machine.write(DEC_OUT_LEN, b'\0' * 4)
        machine.write(NONCE_OUT, b'\0' * 4)
        result = machine.call(0x86f2e00, [DEC_TEMP, KEY, cmd, CIPHER, n + 8, DEC_OUT, DEC_OUT_LEN, NONCE_OUT], count=200000)
        if result != 0 or get32(machine, DEC_OUT_LEN) != 0 or get32(machine, NONCE_OUT) != 0:
            failures.append(('tamper', case, n, result, get32(machine, DEC_OUT_LEN), get32(machine, NONCE_OUT)))
            print('FAIL', failures[-1])
            break
    print(f'checked {case + 1 if lengths else 0} native XOR encrypt/decrypt/tamper cases; failures={len(failures)}')
    image.close()
    if failures:
        raise SystemExit(1)


if __name__ == '__main__':
    main()
