"""Offline tests: serialization correctness (frame + JSON event codecs).

Kind: OFFLINE. Fixture-driven; nothing touches a socket.
"""

import json
import unittest

import _bootstrap as B  # noqa: F401
from hlre import framing


class FrameRoundTripTests(unittest.TestCase):
    @classmethod
    def setUpClass(cls):
        with open(B.fixture("frames", "roundtrip_batch.json"),
                  encoding="utf-8") as f:
            cls.batch = json.load(f)["frames"]

    def _build(self, spec):
        if "payload_json" in spec:
            payload = framing.encode_event(spec["payload_json"])
        else:
            payload = bytes.fromhex(spec["payload_hex"])
        return framing.Frame(spec["cmd"], payload, spec["flags"])

    def test_batch_roundtrip(self):
        for spec in self.batch:
            frame = self._build(spec)
            encoded = frame.encode()
            # length prefix equals remaining body length
            body_len = int.from_bytes(encoded[:4], "big")
            self.assertEqual(body_len, len(encoded) - 4, spec)
            decoded = framing.Frame.decode(encoded[4:])
            self.assertEqual(decoded, frame, spec)

    def test_batch_incremental_decoder(self):
        wire = b"".join(self._build(s).encode() for s in self.batch)
        dec = framing.FrameDecoder()
        got = []
        # feed in awkward chunk sizes to stress partial reads
        for i in range(0, len(wire), 7):
            got.extend(dec.feed(wire[i:i + 7]))
        self.assertEqual(len(got), len(self.batch))
        self.assertEqual(dec.pending, 0)
        for spec, frame in zip(self.batch, got):
            self.assertEqual(frame, self._build(spec))

    def test_decoder_never_emits_partial(self):
        frame = framing.Frame(42, b"x" * 100)
        wire = frame.encode()
        dec = framing.FrameDecoder()
        self.assertEqual(dec.feed(wire[:-1]), [])
        self.assertEqual(dec.feed(wire[-1:]), [frame])

    def test_oversize_length_rejected(self):
        dec = framing.FrameDecoder()
        evil = (framing.MAX_PAYLOAD + framing.MIN_FRAME_BODY + 1).to_bytes(
            4, "big") + b"\x00\x01\x00\x00"
        with self.assertRaises(framing.CodecError):
            dec.feed(evil)

    def test_illegal_short_length_rejected(self):
        dec = framing.FrameDecoder()
        with self.assertRaises(framing.CodecError):
            dec.feed((3).to_bytes(4, "big") + b"\x00\x01")

    def test_cmd_and_flags_bounds(self):
        with self.assertRaises(framing.CodecError):
            framing.Frame(0x10000)
        with self.assertRaises(framing.CodecError):
            framing.Frame(1, flags=0x10000)
        with self.assertRaises(framing.CodecError):
            framing.Frame(1, b"x" * (framing.MAX_PAYLOAD + 1))


class JsonEventTests(unittest.TestCase):
    def test_roundtrip_preserves_order_and_values(self):
        event = {"event_type": "fixture.telemetry", "b": 2, "a": 1,
                 "nested": {"k": [1, 2, 3]}}
        blob = framing.encode_event(event)
        back = framing.decode_event(blob)
        self.assertEqual(back, event)
        self.assertEqual(list(back.keys()), ["event_type", "b", "a", "nested"])

    def test_missing_event_type_rejected(self):
        with self.assertRaises(framing.CodecError):
            framing.encode_event({"n": 1})

    def test_invalid_json_rejected(self):
        with self.assertRaises(framing.CodecError):
            framing.decode_event(b"{not json")

    def test_non_object_json_rejected(self):
        with self.assertRaises(framing.CodecError):
            framing.decode_event(b"[1,2,3]")

    def test_non_dict_event_rejected(self):
        with self.assertRaises(framing.CodecError):
            framing.encode_event(["not", "a", "dict"])


if __name__ == "__main__":
    unittest.main(verbosity=2)
