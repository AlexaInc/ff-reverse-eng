#!/usr/bin/env python3
"""Reproduce the artifact hash table recorded in the feasibility report §3.

Reads the preserved reference artifacts from their documented workspace
paths (OUTSIDE this repository — artifacts are never committed) and prints
MD5 + SHA-256 for each. Read-only.
"""

import hashlib
import os
import sys

ARTIFACTS = [
    ("base APK (com.dts.freefireth.apk)",
     "/home/user/ff_xapk_extract/com.dts.freefireth.apk"),
    ("config split (config.arm64_v8a.apk)",
     "/home/user/ff_xapk_extract/config.arm64_v8a.apk"),
    ("asset pack (asset_pack_install_time.apk)",
     "/home/user/ff_xapk_extract/asset_pack_install_time.apk"),
    ("libil2cpp.so (arm64-v8a)",
     "/home/user/ff_xapk_extract/lib/arm64-v8a/libil2cpp.so"),
    ("libFFWebRequest.so (arm64-v8a)",
     "/home/user/ff_xapk_extract/lib/arm64-v8a/libFFWebRequest.so"),
    ("global-metadata.dat (in-APK copy)",
     "/home/user/ff_xapk_extract/assets/bin/Data/Managed/Metadata/global-metadata.dat"),
    ("global-metadata.dat (dumper working copy)",
     "/home/user/il2cppdumper/global-metadata.dat"),
]


def digest(path: str) -> tuple:
    md5, sha = hashlib.md5(), hashlib.sha256()
    with open(path, "rb") as f:
        while True:
            chunk = f.read(1 << 20)
            if not chunk:
                break
            md5.update(chunk)
            sha.update(chunk)
    return md5.hexdigest(), sha.hexdigest()


def main() -> int:
    missing = 0
    print(f"{'artifact':46s} {'MD5':32s} SHA-256")
    print("-" * 120)
    for name, path in ARTIFACTS:
        if not os.path.isfile(path):
            print(f"{name:46s} MISSING: {path}")
            missing += 1
            continue
        md5, sha = digest(path)
        print(f"{name:46s} {md5} {sha}")
    if missing:
        print(f"\n({missing} artifact(s) not found on this machine — "
              f"hashes in report §3 remain the recorded reference)")
        return 1
    print("\nAll artifacts found; compare against report §3.")
    return 0


if __name__ == "__main__":
    sys.exit(main())
