# Static APK findings used for the Windows/CS work

## Verified from the supplied APK

- The APK was inspected statically only; it was not installed or executed.
- The account nickname prefix recovered from the Python bytecode is `SP-BOY`.
  See `EXTRACTION_REPORT.md` in the workspace for the full bytecode locations.
- `message_ids.pyc` contains these protocol mappings:
  - `248` → `RUDP_USE_ACTIVE_SKILL`
  - `415` → `RUDP_CS_CURROUND_RESULT`
  - `1435` → `RUDP_S2C_SYNC_CS_TEAM_SPAWN_POINTS_INDEX`
  - `823` → `RUDP_USE_ACTIVE_SKILL_FAIL`
- The bytecode contains CS-related protocol names, but no explicit
  `CS_RANKED` or `CS_NORMAL` mode-profile catalogue was found in the scanned
  `app.pyc` or `br_engine.pyc`.

## Implementation boundary

The `CS_RANKED` (`game_mode=15`, `match_mode=6`) and `CS_NORMAL`
(`game_mode=15`, `match_mode=1`) profiles are maintained HAZU project
profiles. They are not claimed to be proven by the APK alone. The Windows
app and offline tests use the shared HAZU `match_modes.py` catalogue and the
existing CS state machine. No live CS match, account creation, login, or
guild-flow result is claimed.
