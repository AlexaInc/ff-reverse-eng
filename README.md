# libil2cpp.so.c — decompiled C (split for GitHub)

## Provenance — UNCONFIRMED

This is a Ghidra-style decompiled C rendering of an `libil2cpp.so`, stored locally as
`libil2cpp.so.c` (391,001,054 bytes). **It has not been verified as coming from the OB56
build.** Analysis showed its 213,895 function addresses do not align exactly with any
local `libil2cpp.so`; its function-spacing pattern matches both the OB56 arm64 and the
1.132.1 arm64 libraries at ~99%, and it contains gaps present in neither. Treat the
source build as undetermined.

## Why it is split

GitHub rejects individual files larger than 100 MB. The original is 391,001,054 bytes,
so it is stored here as five raw byte-range parts, each below that limit.

## Reassemble the exact original

```bash
cat libil2cpp.so.c.part* > libil2cpp.so.c
sha256sum libil2cpp.so.c
```

Expected SHA-256 of the reassembled file:

```
e9139b272b24dae566f0b4a959d6adbe8d1b8b3b45e499f1ed4890ca5d9acff7
```

The parts are byte ranges, **not** standalone C files; concatenate them in numeric order.

## Parts

| File | Bytes | SHA-256 |
|---|---:|---|
| `libil2cpp.so.c.part000` | 80,000,000 | `1e337baa3eb1aea1ceff8fc255f3cc6c53cbd78c738cc388278e20f9ef01f902` |
| `libil2cpp.so.c.part001` | 80,000,000 | `f738e5e809f21d34a41eb53960a48e53d69d2a917a60a402be11ca39680429c7` |
| `libil2cpp.so.c.part002` | 80,000,000 | `a2689405ad4aed2e4f06097c8f1c20181040cd0ecbaa8c5cd08753a32ec27931` |
| `libil2cpp.so.c.part003` | 80,000,000 | `44e2e4060e68d0ad845253cb6243e728b25793e1b25ffdae63a365e53785d349` |
| `libil2cpp.so.c.part004` | 71,001,054 | `4c393df338185e2674692ca127d23e977e4a1c39fc2d329740cbfd4f57066907` |

Original: 391,001,054 bytes, SHA-256 `e9139b272b24dae566f0b4a959d6adbe8d1b8b3b45e499f1ed4890ca5d9acff7`.
Reassembly of these parts was verified to reproduce that exact hash before upload.
