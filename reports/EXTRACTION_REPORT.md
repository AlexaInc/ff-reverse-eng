# SP BOY VIP 5.2 — static extraction report

## Scope and safety

- Inspected `/home/user/SP_BOY_VIP_5.2_actual.apk` statically only. The APK was not installed or executed.
- APK SHA-256: `f7dd47df6e4ba98389f4175e9f4cbd4196f674807ed61c0a1843d3c291ee1db9`.
- The original APK and reference source trees were left unchanged.
- No account login, registration, match, guild action, or proxy request was made during this inspection.
- Embedded credential-store values were not copied into the report or dashboard. The dashboard preview does not read account, user, token, device, or password stores.

## Extracted artifacts

- Chaquopy archive: `/home/user/spboy_static/assets/chaquopy/app.imy`
- Unpacked bytecode: `/home/user/spboy_static/app_imy/`
- Static xdis disassembly: `/home/user/spboy_static/disassembly/`
  - `guest_generator.dis.txt`
  - `app.dis.txt`
  - `br_engine.dis.txt`
  - `android_entry.dis.txt`
  - `main.dis.txt`
- The archive contains CPython 3.11 `.pyc` files. This is bytecode extraction/disassembly, not a claim of complete source-level decompilation.
- Server entry point defaults to port `20000`; the dashboard route is `/dashboard`.

## Verified account-prefix finding

The actual APK bytecode uses **`SP-BOY`**, not the `JXE` label seen in some nearby reference source trees. Relevant static locations include:

| Bytecode module / function | Original line | Evidence |
|---|---:|---|
| `guest_generator.Config` | 72–74 | `BRAND`, `PASSWORD_PREFIX`, and `NICK_PREFIX` constants are `SP-BOY` |
| `generate_random_name` | 324–328 | default/fallback prefix is `SP-BOY` |
| `GarenaClient.major_register` | 612–618 | default/fallback registration tag is `SP-BOY` |
| `AccountGenerator.create_one` | 807 | default prefix argument is `SP-BOY` |
| `AccountGenerator.generate_batch` | 1083 | default prefix argument is `SP-BOY` |
| `app.create_four_accounts` | 2196 | default creation argument is `SP-BOY` |
| `app.api_create_team` | 2565 | dashboard create call passes `SP-BOY` |
| `app.api_start_guild` | 2796 | guild creation call passes `SP-BOY` |

No clear `hazu` string was found in the APK bytecode during this static scan.

## Change applied to the maintained HAZU project

The original APK remains reference-only. The requested lowercase **`hazu`** nickname default was applied to:

- `/home/user/hazu-glory-bot/guest_generator.py`
- `/home/user/hazu-glory-bot/app.py`
- `/home/user/hazu-glory-bot/live_sg_create.py`

Password generation settings were not repurposed as nickname settings. The old generator CLI password print was removed. No live creation script was run.

## Dashboard preview

- Server: `/home/user/hazu-glory-bot/dashboard_preview.py`
- Page: `/home/user/hazu-glory-bot/templates/dashboard_preview.html`
- Offline regression checks: `/home/user/hazu-glory-bot/tests/test_nick_prefix.py`
- The preview is read-only, has POST disabled, loads no account data, and starts no bot workers. The full interactive HAZU panel remains stopped.

The earlier four-account guild-flow acceptance and the create-error-17 diagnostic remain unresolved; this static inspection does not establish either result.
