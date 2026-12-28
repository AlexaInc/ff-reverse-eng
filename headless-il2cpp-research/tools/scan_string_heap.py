#!/usr/bin/env python3
"""Reproduce the graphics-vs-network identifier scan (report §6.1 table).

Static, read-only keyword classification over the metadata string heap of
the preserved artifact. Requires the artifact on this machine (see
hlre.metadata.discover_metadata_path).
"""

import sys
import os

sys.path.insert(0, os.path.join(os.path.dirname(os.path.dirname(
    os.path.abspath(__file__))), "src"))

from hlre import graphics_scan, metadata  # noqa: E402


def main() -> int:
    path = metadata.discover_metadata_path()
    if not path:
        print("reference artifact not found (set HLRE_METADATA_PATH)")
        return 1
    print(f"artifact: {path}")
    header = metadata.parse_header(path)
    print(f"metadata v{header.version}, header_end={header.header_end}, "
          f"sections={len(header.sections)}")
    strings = metadata.read_string_heap(path, header)
    rep = graphics_scan.classify(strings)
    print(f"identifiers: {rep.total}\n")
    print(f"{'category':28s} {'count':>8s}  samples")
    print("-" * 100)
    for name, count, samples in rep.table_rows():
        print(f"{name:28s} {count:8d}  {samples}")
    return 0


if __name__ == "__main__":
    sys.exit(main())
