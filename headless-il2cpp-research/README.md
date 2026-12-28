# Headless IL2CPP Network Architecture Research

**Status: research scaffold + architecture feasibility report (v1).
No working headless game client is claimed. None exists until every required
component is independently demonstrated (see `docs/ARCHITECTURE_FEASIBILITY_REPORT.md`
§10 checklist).**

A separate, independent research repository investigating whether a
lightweight, **headless** architecture (graphics rendering excluded) can be
built *around* the original Free Fire APK/XAPK and its original IL2CPP
implementation — for the purpose of understanding which components of the
original client are genuinely independent of graphics rendering.

This repository is completely separate from the automation-bot repository and
does not modify it.

## Scope and hard rules

- The original APK/XAPK and `libil2cpp.so` / `global-metadata.dat` are
  **reference-only artifacts, preserved unmodified** and **never committed
  here** (hashes are recorded in the feasibility report; reproduction tool in
  `tools/`).
- **No patching, recompiling, injection, or modification** of the original
  IL2CPP binary. No alteration of original client behavior. No fabrication of
  client identity.
- **No connection to Garena production servers** from anything in this
  repository. All network tests run against **local test servers only**.
- **This architecture is NOT ban-proof.** Disabling graphics does not make an
  application safe from server-side enforcement. The existing
  `Protection Bypass` evidence is investigated *separately* (report §9) and
  no account creation, repeated logins, restriction bypass, or ban-risking
  experiments are performed here.
- Credentials stay out of source, logs, and commits. The GitHub token is
  never printed or committed.

## Language choice: Python

Chosen because the findings already rest on Python tooling: the metadata
parser (`metadata_re.py`), the Il2CppDumper consumption scripts, and the
reference implementation are all Python; `asyncio` covers transport research
without third-party dependencies; tests run with the stdlib `unittest`
(no external test runner required).

## Layout

```
docs/ARCHITECTURE_FEASIBILITY_REPORT.md   # FIRST DELIVERABLE — feasibility study
docs/diagrams/architecture.svg            # component diagram
src/hlre/                                 # research implementation (Python)
  metadata.py       # IL2CPP global-metadata header + string-heap parser
  graphics_scan.py  # graphics-vs-network identifier classification (static)
  framing.py        # length-prefixed frame + JSON event codec (offline)
  session.py        # session state machine (offline, fixture-driven)
  transport.py      # asyncio TCP frame transport (local servers only)
tests/              # reproducible suite (static / offline / local-network)
fixtures/           # real header slice + synthetic sanitized fixtures
tools/              # artifact hash + string-heap scan reproduction
```

## Running the tests

```bash
python3 -m unittest discover -s tests -v
```

Tests are labeled by kind:

| Kind | What it proves | Needs real artifacts? |
|---|---|---|
| static | metadata header interpretation, identifier classification | header fixture committed; full-file scans auto-skip if the artifact path is absent |
| offline | codec round-trips, session-state transitions | no (fixtures only) |
| local-network | TCP transport reliability | no (local test server) |
| measurement | CPU/RSS of **this harness** without rendering | no (local) |

No test in this repository contacts any external host.

## Reproducing artifact hashes

```bash
python3 tools/hash_artifacts.py   # reads the reference artifacts from their
                                  # documented workspace paths, prints the table
```

See `docs/ARCHITECTURE_FEASIBILITY_REPORT.md` §3 for the recorded
version, build, and hashes of the preserved original artifacts.
