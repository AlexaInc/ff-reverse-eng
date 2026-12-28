# OB56 reverse-engineering archive

Private, screened research archive for `AlexaInc/ff-reverse-eng`.

Branches:

- `ob56-reports`: static/offline analysis reports and exclusion notes.
- `ob56-decompiled`: offline IL2CPP research, both Jadx outputs, clean static
  disassembly/bytecode, dumper/capture source, and compiled tool binaries.
- `ob56-arm64`: arm64 package metadata and SHA-256 provenance for raw binaries.
- `ob56-v7a`: v7a package metadata and SHA-256 provenance for raw binaries.

No account credentials, tokens, passwords, device identifiers, account/team
records, live account/session data, or live logs are intentionally published.
Raw executable game binaries (APK/XAPK/DEX/native libraries/DAT metadata) are
represented by hashes rather than uploaded. The architecture branches also
include non-code package metadata: JSON manifests, a binary Android manifest
(AXML) and the app icon on `ob56-arm64`. The plaintext signaling endpoint in
the two `VodkaConst.java` copies is retained; only the hardcoded key values are
redacted. See each branch's `SCREENING.md` or inventory.
