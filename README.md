# UDP send/encrypt helper functions

Pure function extracts for the OB56 reverse-engineering archive. No live
endpoints, tokens, keys, account IDs, or match/team/account automation are
included.

## Files

- `udp_encrypt_helpers_app.py` — extracted from `ff_research/autoshow_app.py`.
  Requires `pycryptodome` (`Crypto.Cipher.AES`, `Crypto.Util.Padding.pad`).
  Included: `optimize_udp_socket`, `aes_encrypt`, `tea_enc`, `tea_dec`,
  `tea_cbc_encrypt`, `tea_cbc_decrypt`, plus the generic `_DELTA`/`_ROUNDS`
  TEA constants.
- `udp_encrypt_helpers_homor.py` — extracted from `ff_research/autoshow_homor.py`.
  Standard library only. Included: `_tea_enc_block`, `_tea_dec_block`,
  `_tea_cbc_encrypt`, `_tea_cbc_decrypt`, `tea_encode`, `tea_decode`,
  `_build_rudp_frame`, and their generic helpers `_key_words`, `_oicq_pad`,
  `_oicq_unpad`, `_crc7_table`, `_crc7_buf`, `_CRC7`.

Each function carries a comment with its original source file and line number.
Code is extracted verbatim; no values were rewritten.

## Deliberately excluded

- `encrypt_aes` in `autoshow_app.py`: it depends on hardcoded `AES_KEY`/`AES_IV`
  values, which are not published. Use the parameterized `aes_encrypt(payload,
  key, iv)` instead.
- `_send_udp` in `autoshow_app.py`: operational match-movement/account logic
  (player state, account ID, room code), outside the requested pure-helper scope.
- All skill, match, team, login, proxy and dashboard automation in both source
  scripts.

## Verification

- Both files pass `py_compile`.
- Round-trip tests passed for AES-CBC (`aes_encrypt`), TEA block
  (`tea_enc`/`tea_dec`, `_tea_enc_block`/`_tea_dec_block`) and TEA-CBC
  (`tea_cbc_encrypt`/`tea_cbc_decrypt`, `_tea_cbc_encrypt`/`_tea_cbc_decrypt`)
  with test keys.
- Note: the `tea_encode`/`tea_decode` wrappers were extracted verbatim; in
  testing, `tea_decode(tea_encode(...))` returned `None` because of the source
  file's OICQ padding checks. The underlying `_tea_cbc_encrypt`/`_tea_cbc_decrypt`
  pair round-trips correctly.
