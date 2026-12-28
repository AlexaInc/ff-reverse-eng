"""IL2CPP ``global-metadata.dat`` header + string-heap parser (v24–v31).

Static analysis only: reads structure, never executes or patches anything.
Layout follows the well-documented Il2CppDumper header (offset/size pairs
applied conditionally on the version), validated against the real artifact of
this research (metadata v31 →31 applicable pairs → header end =256 bytes;
pair conditions replicate the documented v24–v31 layout family).

Provenance: pair order/conditions verified against the reference parser used
in earlier sessions (``metadata_re.py``) and cross-checked byte-for-byte
against the preserved artifact (see report §3 for hashes).
"""

from __future__ import annotations

import os
import struct
from dataclasses import dataclass, field

MAGIC = 0xFAB11BAF  # standard Il2Cpp sanity value (verified on our artifact)

# (name, condition) — condition on float(version), exactly as documented for
# the Il2CppDumper header family. Order matters: it is the on-disk order.
_PAIR_ORDER = [
    ("stringLiteral", None),
    ("stringLiteralData", None),
    ("string", None),
    ("events", None),
    ("properties", None),
    ("methods", None),
    ("parameterDefaultValues", None),
    ("fieldDefaultValues", None),
    ("fieldAndParameterDefaultValueData", None),
    ("fieldMarshaledSizes", None),
    ("parameters", None),
    ("fields", None),
    ("genericParameters", None),
    ("genericParameterConstraints", None),
    ("genericContainers", None),
    ("nestedTypes", None),
    ("interfaces", None),
    ("vtableMethods", None),
    ("interfaceOffsets", None),
    ("typeDefinitions", None),
    ("rgctxEntries", lambda v: v <= 24.1),
    ("images", None),
    ("assemblies", None),
    ("metadataUsageLists", lambda v: 19 <= v <= 24.5),
    ("metadataUsagePairs", lambda v: 19 <= v <= 24.5),
    ("fieldRefs", lambda v: v >= 19),
    ("referencedAssemblies", lambda v: v >= 20),
    ("attributesInfo", lambda v: 21 <= v <= 27.2),
    ("attributeTypes", lambda v: 21 <= v <= 27.2),
    ("attributeData", lambda v: v >= 29),
    ("attributeDataRange", lambda v: v >= 29),
    ("unresolvedVirtualCallParameterTypes", lambda v: v >= 22),
    ("unresolvedVirtualCallParameterRanges", lambda v: v >= 22),
    ("windowsRuntimeTypeNames", lambda v: v >= 23),
    ("windowsRuntimeStrings", lambda v: v >= 27),
    ("exportedTypeDefinitions", lambda v: v >= 24),
]

SUPPORTED_VERSIONS = (24, 25, 27, 29, 31)


class MetadataError(ValueError):
    """Raised when a file is not a parseable Il2Cpp global-metadata blob."""


@dataclass(frozen=True)
class MetadataHeader:
    magic: int
    version: int
    sections: dict  # name -> (offset, size)
    header_end: int

    def section(self, name: str) -> tuple:
        try:
            return self.sections[name]
        except KeyError:
            raise MetadataError(f"no such section: {name}") from None


def _expected_header_size(version: int) -> int:
    v = float(version)
    n = sum(1 for _, cond in _PAIR_ORDER if cond is None or cond(v))
    return 8 + n * 8


def parse_header_bytes(blob: bytes) -> MetadataHeader:
    """Parse a metadata header from an in-memory byte blob (>= header size)."""
    if len(blob) < 8:
        raise MetadataError("blob too small for magic/version")
    magic, version = struct.unpack_from("<Ii", blob, 0)
    if magic != MAGIC:
        raise MetadataError(f"bad magic 0x{magic:08X} (expected 0x{MAGIC:08X})")
    if version not in SUPPORTED_VERSIONS:
        raise MetadataError(f"unsupported metadata version {version}")
    v = float(version)
    pos = 8
    sections = {}
    for name, cond in _PAIR_ORDER:
        if cond is not None and not cond(v):
            continue
        if pos + 8 > len(blob):
            raise MetadataError(
                f"blob truncated before section {name!r} at offset {pos}")
        off, size = struct.unpack_from("<Ii", blob, pos)
        sections[name] = (off, size)
        pos += 8
    return MetadataHeader(magic=magic, version=version,
                          sections=sections, header_end=pos)


def parse_header(path: str) -> MetadataHeader:
    """Parse the header of a metadata file (reads only the first KiB)."""
    with open(path, "rb") as f:
        blob = f.read(1024)
    return parse_header_bytes(blob)


def read_string_heap(path: str, header: MetadataHeader,
                     limit: int | None = None) -> list:
    """Read the identifier string heap (null-separated UTF-8 strings).

    ``limit`` caps bytes read — used by tests for smoke-sized passes.
    """
    off, size = header.section("string")
    if off <= 0 or size <= 0:
        raise MetadataError("string section empty")
    to_read = size if limit is None else min(size, limit)
    with open(path, "rb") as f:
        f.seek(off)
        heap = f.read(to_read)
    # If we truncated, cut at the last complete string.
    if limit is not None and to_read < size:
        cut = heap.rfind(b"\x00")
        if cut > 0:
            heap = heap[:cut]
    return [s.decode("utf-8", "replace") for s in heap.split(b"\x00") if s]


def discover_metadata_path() -> str | None:
    """Locate the reference artifact on this machine, or None.

    Search order (documented, read-only):
      1. $HLRE_METADATA_PATH
      2. workspace reference paths used by earlier research sessions
    """
    env = os.environ.get("HLRE_METADATA_PATH")
    if env and os.path.isfile(env):
        return env
    candidates = [
        "/home/user/ff_xapk_extract/assets/bin/Data/Managed/Metadata/global-metadata.dat",
        "/home/user/il2cppdumper/global-metadata.dat",
    ]
    for c in candidates:
        if os.path.isfile(c):
            return c
    return None
