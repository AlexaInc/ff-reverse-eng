"""Static tests: IL2CPP metadata header interpretation.

Kind: STATIC. Uses only the committed512-byte header slice (always) and the
full reference artifact when discoverable on this machine (auto-skip).
"""

import json
import unittest

import _bootstrap as B  # noqa: F401  (path setup)
from hlre import metadata


class HeaderFixtureTests(unittest.TestCase):
    """Pinned structural facts from the committed header slice."""

    @classmethod
    def setUpClass(cls):
        cls.header = metadata.parse_header(B.fixture("metadata_header_v31.bin"))
        cls.expected = json.load(
            open(B.fixture("expected_header_v31.json"), encoding="utf-8"))

    def test_magic_and_version(self):
        self.assertEqual(self.header.magic, metadata.MAGIC)
        self.assertEqual(self.header.magic, self.expected["magic"])
        self.assertEqual(self.header.version, 31)
        self.assertEqual(self.header.version, self.expected["version"])

    def test_header_end_matches_applicable_pair_count(self):
        # v31 →31 conditional pairs →8 +31*8 =256
        self.assertEqual(self.header.header_end, self.expected["header_end"])
        self.assertEqual(self.header.header_end, 8 + len(self.header.sections) * 8)

    def test_pinned_sections_match_expected(self):
        for name, (off, size) in self.expected["sections"].items():
            self.assertEqual(self.header.section(name), (off, size), name)

    def test_string_section_readable(self):
        off, size = self.header.section("string")
        self.assertGreater(off, 0)
        self.assertGreater(size, 1_000_000)

    def test_bad_magic_rejected(self):
        blob = bytearray(open(B.fixture("metadata_header_v31.bin"), "rb").read())
        blob[0] ^= 0xFF
        with self.assertRaises(metadata.MetadataError):
            metadata.parse_header_bytes(bytes(blob))

    def test_truncated_blob_rejected(self):
        with self.assertRaises(metadata.MetadataError):
            metadata.parse_header_bytes(b"\xAF\x11\xB1\xFA\x1F\x00\x00\x00\x01")

    def test_unsupported_version_rejected(self):
        import struct
        blob = struct.pack("<Ii", metadata.MAGIC, 99) + bytes(504)
        with self.assertRaises(metadata.MetadataError):
            metadata.parse_header_bytes(blob)


class FullArtifactTests(unittest.TestCase):
    """Live static analysis against the preserved artifact (auto-skip)."""

    @classmethod
    def setUpClass(cls):
        cls.path = metadata.discover_metadata_path()
        if cls.path:
            cls.header = metadata.parse_header(cls.path)

    @unittest.skipUnless(metadata.discover_metadata_path(),
                         "reference artifact not present on this machine")
    def test_full_header_consistent_with_fixture(self):
        fx = metadata.parse_header(B.fixture("metadata_header_v31.bin"))
        self.assertEqual(self.header, fx)

    @unittest.skipUnless(metadata.discover_metadata_path(),
                         "reference artifact not present on this machine")
    def test_string_heap_sanity(self):
        strings = metadata.read_string_heap(self.path, self.header, limit=1 << 20)
        self.assertGreater(len(strings), 10_000)  # first1 MiB alone

    @unittest.skipUnless(metadata.discover_metadata_path(),
                         "reference artifact not present on this machine")
    def test_known_identifiers_present_in_heap(self):
        # Identifier membership is a structural fact of this artifact.
        strings = metadata.read_string_heap(self.path, self.header)
        self.assertGreater(len(strings), 500_000)
        known = {"RUDP_JOIN_MATCH", "NetworkLogEvent"}
        sample = set(strings[:])  # full set membership
        for k in known:
            self.assertIn(k, sample)


if __name__ == "__main__":
    unittest.main(verbosity=2)
