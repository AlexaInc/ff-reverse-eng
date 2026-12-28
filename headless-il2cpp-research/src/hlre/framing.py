"""Length-prefixed frame codec + JSON event codec (offline, fixture-tested).

HONESTY NOTE (report §5.2): the frame layout implemented here is a
*research-defined* codec modeled on length-prefix patterns observed during
earlier authorized sessions. Byte-for-byte identity with the original
client's wire format is UNDEMONSTRATED and is not claimed. These codecs
exist so serialization correctness, ordering, and error handling can be
tested offline against fixtures — they are never sent anywhere.

Frame layout (research-defined):

    +--------------+--------------+--------------+-------------------+
    | len  u32 BE  | cmd  u16 BE  | flags u16 BE | payload (len-4 B)|
    +--------------+--------------+--------------+-------------------+

    len counts everything after itself (cmd + flags + payload).
    Minimum frame size = 4 (empty payload). Maximum payload is bounded to
    reject hostile/corrupt lengths (MAX_PAYLOAD).

JSON event codec: canonical encode/decode of dict events with a required
``event_type`` key; preserves key order on round-trip (Python dicts are
ordered; decode returns insertion-ordered dict).
"""

from __future__ import annotations

import json
import struct

MIN_FRAME_BODY = 4          # cmd + flags
MAX_PAYLOAD = 1 << 20       # 1 MiB hard bound — corrupt-length guard

FLAG_NONE = 0x0000


class CodecError(ValueError):
    """Raised on malformed frames or invalid event documents."""


class Frame:
    __slots__ = ("cmd", "flags", "payload")

    def __init__(self, cmd: int, payload: bytes = b"",
                 flags: int = FLAG_NONE):
        if not (0 <= cmd <= 0xFFFF):
            raise CodecError(f"cmd out of range: {cmd}")
        if not (0 <= flags <= 0xFFFF):
            raise CodecError(f"flags out of range: {flags}")
        if len(payload) > MAX_PAYLOAD:
            raise CodecError(f"payload too large: {len(payload)}")
        self.cmd = cmd
        self.flags = flags
        self.payload = bytes(payload)

    def encode(self) -> bytes:
        body = struct.pack(">HH", self.cmd, self.flags) + self.payload
        return struct.pack(">I", len(body)) + body

    @classmethod
    def decode(cls, body: bytes) -> "Frame":
        """Decode a frame body (everything after the length prefix)."""
        if len(body) < MIN_FRAME_BODY:
            raise CodecError(f"frame body too short: {len(body)}")
        cmd, flags = struct.unpack_from(">HH", body, 0)
        return cls(cmd, body[4:], flags)

    def __eq__(self, other):
        return (isinstance(other, Frame)
                and (self.cmd, self.flags, self.payload)
                == (other.cmd, other.flags, other.payload))

    def __repr__(self):
        return (f"Frame(cmd=0x{self.cmd:04x}, flags=0x{self.flags:04x}, "
                f"payload={len(self.payload)}B)")


def encode_frames(frames) -> bytes:
    return b"".join(f.encode() for f in frames)


class FrameDecoder:
    """Incremental decoder: feed arbitrary TCP chunks, get complete frames.

    Guarantees: never emits a partial frame; rejects frames whose declared
    length exceeds MAX_PAYLOAD + MIN_FRAME_BODY (protects against corrupt
    or hostile length prefixes before allocating).
    """

    def __init__(self):
        self._buf = bytearray()

    def feed(self, data: bytes) -> list:
        self._buf.extend(data)
        out = []
        while True:
            if len(self._buf) < 4:
                break
            (body_len,) = struct.unpack_from(">I", self._buf, 0)
            if body_len < MIN_FRAME_BODY:
                raise CodecError(f"illegal frame length {body_len}")
            if body_len > MAX_PAYLOAD + MIN_FRAME_BODY:
                raise CodecError(f"frame length exceeds bound: {body_len}")
            if len(self._buf) < 4 + body_len:
                break
            body = bytes(self._buf[4:4 + body_len])
            del self._buf[:4 + body_len]
            out.append(Frame.decode(body))
        return out

    @property
    def pending(self) -> int:
        return len(self._buf)


def encode_event(event: dict) -> bytes:
    """Encode a JSON event document (UTF-8, key order preserved)."""
    if not isinstance(event, dict):
        raise CodecError("event must be a dict")
    if "event_type" not in event:
        raise CodecError("event missing required key 'event_type'")
    if not isinstance(event["event_type"], str) or not event["event_type"]:
        raise CodecError("'event_type' must be a non-empty string")
    try:
        return json.dumps(event, ensure_ascii=False,
                          separators=(",", ":")).encode("utf-8")
    except (TypeError, ValueError) as e:
        raise CodecError(f"event not serializable: {e}") from e


def decode_event(blob: bytes) -> dict:
    """Decode a JSON event document, validating the required key."""
    try:
        doc = json.loads(blob.decode("utf-8"))
    except (UnicodeDecodeError, json.JSONDecodeError) as e:
        raise CodecError(f"invalid event JSON: {e}") from e
    if not isinstance(doc, dict) or "event_type" not in doc:
        raise CodecError("event document must be an object with 'event_type'")
    return doc
