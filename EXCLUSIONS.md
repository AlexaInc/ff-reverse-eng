# Publication exclusions

The publication set excludes runtime credential stores, tokens, passwords,
device identifiers, account/team state, live account/session data, live logs,
and operational reports containing those details. Raw executable game binaries
are not uploaded; their sizes and SHA-256 hashes are recorded on the
architecture branches. Non-code package metadata is included on `ob56-arm64`:
JSON manifests, the binary Android manifest (AXML) and the app icon. Both
`VodkaConst.java` copies are included with their two hardcoded key values
replaced by `<REDACTED_KEY>`; their plaintext signaling endpoint is retained.

The complete machine-readable staging inventory is `staging-inventory.json` in
the local work area; branch documentation lists the publication rules.
