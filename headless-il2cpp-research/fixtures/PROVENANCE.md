# Fixture provenance

Every fixture in this directory is either a **structural slice of a preserved
reference artifact** or **fully synthetic data**. Nothing here contains
credentials, tokens, account identifiers, real IPs, or captured production
traffic.

| File | Kind | Provenance / sanitization |
|---|---|---|
| `metadata_header_v31.bin` | real artifact slice (512 B) | First 512 bytes of `global-metadata.dat` from the preserved XAPK extraction (full-file MD5 `c8f82af2dac39bfd3ce6a9ae95609837`, SHA-256 `b5c17097…22f`; see report §3). Contains only the binary header (ends at byte 296) plus the first bytes of the identifier string heap — no code, no assets, no data tables. Slice MD5 `39a218c1f44224173d0c48e429adef6b`. |
| `expected_header_v31.json` | derived structural facts | Section offsets/sizes read from the header above; structural metadata only. |
| `frames/roundtrip_batch.json` | synthetic | Research-defined frame descriptions for codec round-trip tests; payloads are arbitrary hex patterns with no relationship to any real message. |
| `sessions/*.jsonl` | synthetic (sanitized) | Event-name transcripts for the state machine; no payloads, no identifiers, modeled only on documented stage ordering (report §7). |

No fixture was produced by contacting any server. No fixture is used for
anything except in-process offline tests.
