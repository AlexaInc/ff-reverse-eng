# OB56 native crypto validation

## Scope and inputs

Only the OB56 ARM64 image was used for the new native tests:

- ELF: `/home/user/ff_ob56/split_tmp/lib/arm64-v8a/libil2cpp.so`
  SHA-256 `53aea63448c2e7b35a7bbcf6987254e5179c592ccb02c323f713bc69007c63a7`
- Metadata: `/home/user/ff_ob56/full/meta/assets/bin/Data/Managed/Metadata/global-metadata.dat`
  SHA-256 `a7e0df475c8f0a589759bac55221127a7aeeab83f23a770960e47460a4170e6c`

The latest ARM64 pair remains identical with SHA-256
`bf70daa86a1c0224b6e0191918a7912829615858f31eb2c4fd644d020effbdff`.
No new latest-image or ARMv7 validation is claimed.

## Native/model results

The reusable bounded Unicorn runner is
`/home/user/ff-reverse-eng-work/unicorn_native.py`. It maps only requested ELF
pages and synthetic buffers; it does not load the Android library on the host.

| Test | Result |
|---|---|
| `XorHead` smoke vector | `XorHead(0x11223344,0x5566,0x7788) = 0x7788556611223344` |
| `XorStream` differential model | 190 cases, zero failures; output guards unchanged |
| `TeaDecryptECB` differential model | 40 randomized cases, zero failures |
| `TeaEncryptECB` differential model | 40 randomized cases, zero failures |
| `SipHash24` and `SipHash13` differential model | 76 cases, zero failures |
| `XorTag` differential model | 39 cases, zero failures |
| `LoadXorKey` and `XorSeed` differential model | 20 cases, zero failures |
| Complete `XorEncrypt`/`XorDecrypt` round trips | 15 lengths from 8 through 256, exact packet/model agreement, plaintext recovery, and corrupted-tag rejection; zero failures |
| Complete `TeaEncrypt`/`TeaDecrypt` round trips | 6 lengths (8, 16, 24, 32, 40, 64), zero failures, using the bounded array-copy stub described below |

The consolidated output is saved in
`/home/user/ff-reverse-eng-work/ob56-crypto-validation.log`.

Fixed SipHash vectors from the regression run:

- `SipHash24 = 0xacd2c40b8502cad8`
- `SipHash13 = 0xf17997ec4b4a6065`

These use `k0=0x0706050403020100`, `k1=0x0F0E0D0C0B0A0908`,
`head=0x0706050403020100`, and message bytes `08..3f`.

## Artifact-specific algorithm findings

- TEA uses `DELTA=0x9E3779B9`, `ROUNDS=16`, and `LOG_ROUNDS=4` in the native
  ECB paths. The `.cctor` constant pool also contains `SALT_LEN=2` and
  `ZERO_LEN=7`.
- `TeaDecryptECB` reads the input block at offset zero; its `inBufIndex`
  argument is not used for input positioning. `outBufIndex` is honored.
  `TeaEncryptECB` has the analogous input-position behavior.
- `TeaDecrypt` treats `pOutBufLen` as an in/out capacity/length value. The
  test initialized it to the synthetic output capacity before decryption.
- The native SipRound is not the standard SipHash round. It omits the usual
  `v0` rotation after the third addition and the usual `v2` rotation after
  the second addition. Its `v2` initialization constant is
  `0x6C7967656E657261`, not the standard `0x6C7967656E726173`.
  The Python model reproduces these native operations exactly.
- XOR packet layout is `LE32(nonce) || XORStream ciphertext || LE32(tag)`.
  The tag is the low 32 bits of `(SipHash13 >> 32) XOR SipHash13`.
- `LoadXorKey` label heads are `0x158454E43`, `0x258454E43`,
  `0x1584D4143`, and `0x2584D4143` for the enc/mac version 1/2 derivations.

## Metadata default decoding

`/home/user/ff-reverse-eng-work/decode_ob56_xor_defaults.py` reads the v31
12-byte field-default records and IL2CPP compressed integers. It decoded:

| Field | Value |
|---|---:|
| `XOR_NONCE_LEN` | `4` |
| `XOR_TAG_LEN` | `4` |
| `XOR_OVERHEAD` | `8` |
| `XOR_NONCE_S2C_BIT` | `0x80000000` |
| `XOR_STATE_FALLBACK` | `0x9E3779B97F4A7C15` |
| `XOR_STREAM_MUL` | `0x2545F4914F6CDD1D` |
| `XOR_ENC_LABEL` | `0x58454E43` |
| `XOR_MAC_LABEL` | `0x584D4143` |

`TestKey`, `SALT_LEN`, `ZERO_LEN`, `DELTA`, `ROUNDS`, and `LOG_ROUNDS` have
no field-default records in this metadata; their TEA values above come from
the native `.cctor` constant pool, not from a claimed metadata-default decode.

## Validation limits

- The tests use synthetic managed objects, arrays, class/field records, and
  raw `out` pointers. They do not validate the real IL2CPP registration arrays
  or the actual runtime class/vtable layout.
- The full TEA wrapper test stubs `0x9D61B08` as a bounds-checked managed
  array block copy. The stub is bounded and the native wrapper round trips
  pass, but the real runtime implementation was not executed.
- No candidate bot was changed. No final real-XAPK deliverable, device run,
  or upload was produced.

## Reproduce

From `/home/user`:

```sh
python3 ff-reverse-eng-work/unicorn_native.py
python3 ff-reverse-eng-work/test_ob56_xor_stream.py
python3 ff-reverse-eng-work/test_ob56_tea_ecb.py
python3 ff-reverse-eng-work/test_ob56_tea_encrypt_ecb.py
python3 ff-reverse-eng-work/test_ob56_siphash.py
python3 ff-reverse-eng-work/test_ob56_xortag.py
python3 ff-reverse-eng-work/test_ob56_xor_key.py
python3 ff-reverse-eng-work/test_ob56_xor_roundtrip.py
python3 ff-reverse-eng-work/test_ob56_tea_roundtrip.py
python3 ff-reverse-eng-work/decode_ob56_xor_defaults.py
```
