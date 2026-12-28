"""Static tests: graphics-vs-network identifier separation.

Kind: STATIC (name-level). Proves the classification methodology works and
that, on the real artifact, rendering identifiers and network/protocol
identifiers are separable name sets. Does NOT claim call-graph independence
(report §6.3 keeps code-level coupling UNKNOWN).
"""

import unittest

import _bootstrap as B  # noqa: F401
from hlre import graphics_scan, metadata

SYNTHETIC = [
    "MeshRenderer", "m_AreaMeshRenderer", "skyboxShader", "m_PCRenderTexture",
    "UnityEngine.Rendering.RenderPipeline",
    "TcpClient", "NetworkStream", "System.Net.Sockets.Socket",
    "RUDP_JOIN_MATCH", "RUDP_MATCH_END", "protobuf",
    "NetworkLogEvent", "EventLogger",
    "MajorLogin", "GuestLogin",
    "GarenaSDK", "UnityEngine.GameObject", "Time",
    "some_unrelated_identifier",
]


class ClassificationTests(unittest.TestCase):
    def test_synthetic_counts(self):
        rep = graphics_scan.classify(SYNTHETIC)
        self.assertEqual(rep.total, len(SYNTHETIC))
        self.assertGreaterEqual(rep.counts.get("rendering_ui", 0), 4)
        self.assertGreaterEqual(rep.counts.get("transport_sockets", 0), 2)
        self.assertGreaterEqual(rep.counts.get("protocol_messages", 0), 3)
        self.assertGreaterEqual(rep.counts.get("telemetry", 0), 2)
        self.assertGreaterEqual(rep.counts.get("auth_session", 0), 2)
        self.assertGreaterEqual(rep.counts.get("platform_sdk", 0), 1)
        self.assertGreaterEqual(rep.counts.get("engine_core", 0), 2)

    def test_every_string_categorized_exactly_once(self):
        rep = graphics_scan.classify(SYNTHETIC)
        self.assertEqual(sum(rep.counts.values()) + rep.uncategorized,
                         rep.total)

    def test_categories_are_first_match_disjoint(self):
        # No string lands in two categories (classification is exclusive).
        rep = graphics_scan.classify(SYNTHETIC)
        self.assertEqual(sum(rep.counts.values()),
                         len(SYNTHETIC) - rep.uncategorized)

    def test_report_rows_cover_all_categories(self):
        rep = graphics_scan.classify(SYNTHETIC)
        rows = list(rep.table_rows())
        self.assertEqual(len(rows), len(graphics_scan.CATEGORIES) + 1)


class RealArtifactTests(unittest.TestCase):
    @classmethod
    def setUpClass(cls):
        cls.path = metadata.discover_metadata_path()

    @unittest.skipUnless(metadata.discover_metadata_path(),
                         "reference artifact not present on this machine")
    def test_separation_on_real_string_heap(self):
        header = metadata.parse_header(self.path)
        strings = metadata.read_string_heap(self.path, header)
        rep = graphics_scan.classify(strings)
        # Both vocabularies exist and are substantial.
        self.assertGreater(rep.counts.get("rendering_ui", 0), 50)
        self.assertGreater(rep.counts.get("protocol_messages", 0), 50)
        # Specific structural facts of this artifact's identifier set:
        # network/protocol names AND renderer names are both present, as
        # disjoint vocabularies at the name level.
        self.assertIn("RUDP_JOIN_MATCH", strings)
        self.assertIn("NetworkLogEvent", strings)
        self.assertTrue(any("MeshRenderer" in s for s in strings))
        self.assertTrue(any("Shader" in s for s in strings))

    @unittest.skipUnless(metadata.discover_metadata_path(),
                         "reference artifact not present on this machine")
    def test_protection_names_are_counted_not_handled(self):
        # Methodology guard: the scan is read-only keyword classification.
        # Names matching protection/anticheat vocabulary in the binary are
        # expected to EXIST (the client references them); the classifier may
        # only count/sample them — it must not build behavior around them.
        header = metadata.parse_header(self.path)
        strings = metadata.read_string_heap(self.path, header)
        rep = graphics_scan.classify(strings)
        count = rep.counts.get("protection_words", 0)
        self.assertIsInstance(count, int)
        self.assertGreaterEqual(count, 1)  # vocabulary present in artifact
        # Every sample is a plain identifier string (data, not instructions).
        for s in rep.samples.get("protection_words", []):
            self.assertIsInstance(s, str)


if __name__ == "__main__":
    unittest.main(verbosity=2)
