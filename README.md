# Native UDP and crypto-signature candidates

Source: `libil2cpp.so.c` (391,001,054 bytes; SHA-256
`e9139b272b24dae566f0b4a959d6adbe8d1b8b3b45e499f1ed4890ca5d9acff7`).

## Findings

- 4 functions have direct UDP/socket signatures (`sendto`, `recvfrom`, or UDP constants).
- 86 additional functions contain general socket/network API calls. These are **not necessarily UDP** and include generic networking/resolver code.
- 11 functions contain crypto/hash signatures. The reviewed signatures are MD5/SHA-1-style initialization constants and golden-ratio hash mixing. **No explicit AES, TEA, XTEA, encrypt, or decrypt routine was confirmed by this scan.**
- 0 candidates were omitted because of sensitive-content validation.

## Files

- `direct_udp_functions.c`: direct UDP/socket call candidates.
- `network_api_candidates.c`: additional generic network API candidates, not necessarily UDP.
- `crypto_signature_candidates.c`: hash/crypto signature candidates, not confirmed encryption.
- `candidate_index.md` and `candidate_index.json`: metadata for every candidate, including omitted items.

## Safety and accuracy

All string literals in the C extracts are replaced with `"<redacted-string>"`.
Candidates containing account/auth/token/secret/key-related content or possible embedded
endpoints were omitted. No hardcoded key or IV values are intentionally published.
The input is Ghidra-style decompiler output with `FUN_` addresses and known recovery
errors; these extracts are research references, not verified standalone or compilable
implementations. In particular, a hash constant is not proof of encryption, and a socket
wrapper is not proof of a game-specific XAPK UDP protocol.
