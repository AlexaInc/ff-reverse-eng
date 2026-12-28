# Reverse-engineering analysis artifacts

This folder contains a deliberately limited, non-sensitive publish set for the
static reverse-engineering work. It does not contain account credentials,
tokens, device records, team records, passwords, live logs, or APK/DEX binaries.

## Included

- `reports/EXTRACTION_REPORT.md` — static APK extraction findings. A
  credential-store filename reference was generalized in this staged copy;
  no credential values were present in the report.
- `reports/APK_FINDINGS.md` — static protocol and implementation-boundary notes.
- `reports/ff_dump_README.md` — documentation for the passive capture tool.
- `resources/pyc/` — protocol-definition and message-mapping CPython 3.11
  bytecode resources that passed the sensitive-data screen.
- `resources/disassembly/message_ids.dis.txt` — static message-ID disassembly
  that passed the sensitive-data screen.

## Excluded from this publish set

- `accounts.json`, `token_cache.json`, `devices.json`, `users.json`, team and
  clan state, password data, tokens, device identifiers, and similar stores.
- Live logs and live-evidence reports, including ban-sweep and wave evidence.
- Operational notes containing live IP addresses, account IDs, room IDs, or
  other session-specific identifiers.
- Application bytecode and disassembly with credential-store references,
  network addresses, URLs, or password assignments.
- APK, XAPK, DEX, Chaquopy archives, and other executable/binary resources.

These are static analysis artifacts only. They do not establish live login,
account creation, matchmaking, guild-flow, or match behavior.
