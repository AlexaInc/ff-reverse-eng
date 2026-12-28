# Decompiled-artifact screening

- Both Jadx trees were scanned; generic SDK password/token handling flags were
  reviewed. No credential stores, JWTs, device IDs, or live-log markers were
  found in the Java trees.
- `VodkaConst.java` contained direct hardcoded key values; those values are
  redacted in the staged copies. Its plaintext signaling endpoint is retained.
- Disassembly/bytecode files with credential-store references or hardcoded
  password/key assignments were excluded.
- The research architecture report was excluded because it summarizes live
  operational observations. Offline source, tests, tools, diagram, and
  synthetic/structural fixtures are included.
- Il2CppDumper game metadata/native binaries and capture keys/logs are excluded.
- Compiled Il2CppDumper/Mono.Cecil tool binaries, `dumper.zip`, game `.pyc`
  bytecode and the `ff_dump` capture/injection source are included at the
  repository owner's direction.
