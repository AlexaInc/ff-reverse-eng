"""UDP send/encrypt helper functions extracted from ff_research/autoshow_homor.py.

Scope: pure TEA encrypt/decrypt, RUDP frame and CRC7 helpers only.
Excluded: all skill/match/account automation, live endpoints, tokens and keys.
"""
import struct
from typing import Optional

#   _DELTA (original lines 17)
#   _ROUNDS (original lines 18)
#   _key_words (original lines 24)
#   _tea_dec_block (original lines 28)
#   _tea_enc_block (original lines 45)
#   _tea_cbc_decrypt (original lines 62)
#   _tea_cbc_encrypt (original lines 86)
#   _oicq_pad (original lines 112)
#   _oicq_unpad (original lines 118)
#   tea_encode (original lines 129)
#   tea_decode (original lines 135)
#   _crc7_table (original lines 168)
#   _CRC7 (original lines 181)
#   _crc7_buf (original lines 184)
#   _build_rudp_frame (original lines 211)

_DELTA  = 0x9E3779B9


_ROUNDS = 16


def _key_words(key: bytes):
    return tuple(struct.unpack_from("<I", key, o)[0] for o in (0, 4, 8, 12))


def _tea_dec_block(v0: int, v1: int, k0, k1, k2, k3):
    s = (_DELTA * _ROUNDS) & 0xFFFFFFFF
    for _ in range(_ROUNDS):
        v1 = (v1 - (
            (((v0 << 4) & 0xFFFFFFFF) + k2) & 0xFFFFFFFF
            ^ ((v0 + s) & 0xFFFFFFFF)
            ^ (((v0 >> 5) + k3) & 0xFFFFFFFF)
        )) & 0xFFFFFFFF
        v0 = (v0 - (
            (((v1 << 4) & 0xFFFFFFFF) + k0) & 0xFFFFFFFF
            ^ ((v1 + s) & 0xFFFFFFFF)
            ^ (((v1 >> 5) + k1) & 0xFFFFFFFF)
        )) & 0xFFFFFFFF
        s = (s - _DELTA) & 0xFFFFFFFF
    return v0, v1


def _tea_enc_block(v0: int, v1: int, k0, k1, k2, k3):
    s = 0
    for _ in range(_ROUNDS):
        s = (s + _DELTA) & 0xFFFFFFFF
        v0 = (v0 + (
            (((v1 << 4) + k0) & 0xFFFFFFFF)
            ^ ((v1 + s) & 0xFFFFFFFF)
            ^ (((v1 >> 5) + k1) & 0xFFFFFFFF)
        )) & 0xFFFFFFFF
        v1 = (v1 + (
            (((v0 << 4) + k2) & 0xFFFFFFFF)
            ^ ((v0 + s) & 0xFFFFFFFF)
            ^ (((v0 >> 5) + k3) & 0xFFFFFFFF)
        )) & 0xFFFFFFFF
    return v0, v1


def _tea_cbc_decrypt(data: bytes, key: bytes) -> bytes:
    k0, k1, k2, k3 = _key_words(key)
    out = bytearray(len(data))
    pi = bytearray(8)
    pc = bytearray(8)
    for i in range(0, len(data), 8):
        x = bytearray(8)
        for j in range(8):
            x[j] = data[i + j] ^ pi[j]
        d0, d1 = _tea_dec_block(
            struct.unpack_from("<I", x, 0)[0],
            struct.unpack_from("<I", x, 4)[0],
            k0, k1, k2, k3,
        )
        dec = bytearray(8)
        struct.pack_into("<I", dec, 0, d0)
        struct.pack_into("<I", dec, 4, d1)
        for j in range(8):
            out[i + j] = dec[j] ^ pc[j]
        pc[:] = data[i: i + 8]
        pi[:] = dec
    return bytes(out)


def _tea_cbc_encrypt(data: bytes, key: bytes) -> bytes:
    if len(data) % 8:
        data += b"\x00" * (8 - len(data) % 8)
    k0, k1, k2, k3 = _key_words(key)
    out = bytearray(len(data))
    pi = bytearray(8)
    pc = bytearray(8)
    for i in range(0, len(data), 8):
        block = bytearray(8)
        for j in range(8):
            block[j] = data[i + j] ^ pc[j]
        e0, e1 = _tea_enc_block(
            struct.unpack_from("<I", block, 0)[0],
            struct.unpack_from("<I", block, 4)[0],
            k0, k1, k2, k3,
        )
        enc = bytearray(8)
        struct.pack_into("<I", enc, 0, e0)
        struct.pack_into("<I", enc, 4, e1)
        for j in range(8):
            out[i + j] = enc[j] ^ pi[j]
        pi[:] = data[i: i + 8]
        pc[:] = out[i: i + 8]
    return bytes(out)


def _oicq_pad(payload: bytes) -> bytes:
    """FIXED: deterministic OICQ padding — [pad_len][0][0][pad][payload][7 zero]."""
    pad_len = (8 - (len(payload) + 10) % 8) % 8
    return bytes([pad_len, 0, 0]) + b"\x00" * pad_len + payload + b"\x00" * 7


def _oicq_unpad(padded: bytes) -> Optional[bytes]:
    if not padded or len(padded) < 10:
        return None
    if any(padded[-1 - i] != 0 for i in range(7)):
        return None
    pad_len = padded[0] & 0x07
    s = 3 + pad_len
    e = len(padded) - 7
    return padded[s:e] if s < e else b""


def tea_encode(payload: bytes, key: bytes) -> bytes:
    if not key or len(key) != 16:
        raise ValueError("tea_encode requires a 16-byte key")
    return _tea_cbc_encrypt(_oicq_pad(payload), key)


def tea_decode(data: bytes, key: bytes) -> Optional[bytes]:
    if not key or len(key) != 16:
        return None
    if len(data) < 8 or len(data) % 8 != 0:
        return None
    return _oicq_unpad(_tea_cbc_decrypt(data, key))


def _crc7_table():
    t = []
    for b in range(256):
        c = 0
        for i in range(8):
            top = ((c >> 6) & 1) ^ ((b >> (7 - i)) & 1)
            c = (c << 1) & 0x7F
            if top:
                c ^= 0x09
        t.append(c)
    return t


_CRC7 = _crc7_table()


def _crc7_buf(data: bytes) -> int:
    crc = 0
    for b in data:
        crc = _CRC7[((crc << 1) ^ b) & 0xFF]
    return crc


def _build_rudp_frame(key_bytes: bytes, msg_key: int, order_id: int,
                      cmd: int, enc_payload: bytes) -> bytes:
    k = key_bytes[0]
    kk = (k << 8) | k

    plen = len(enc_payload)
    frame = bytearray()
    frame.append(msg_key)
    frame.append(0x00)
    frame += struct.pack("<H", order_id ^ kk)
    frame += struct.pack("<H", cmd ^ kk)
    frame += struct.pack("<H", plen ^ kk)
    frame += enc_payload
    frame[1] = _crc7_buf(bytes(frame[2:]))
    return bytes(frame)
