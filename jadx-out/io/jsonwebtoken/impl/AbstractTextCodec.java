package io.jsonwebtoken.impl;

@java.lang.Deprecated
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractTextCodec implements io.jsonwebtoken.impl.TextCodec {
    protected static final java.nio.charset.Charset UTF8 = java.nio.charset.Charset.forName("UTF-8");
    protected static final java.nio.charset.Charset US_ASCII = java.nio.charset.Charset.forName("US-ASCII");

    @Override // io.jsonwebtoken.impl.TextCodec
    public java.lang.String decodeToString(java.lang.String str) {
        return new java.lang.String(decode(str), UTF8);
    }

    @Override // io.jsonwebtoken.impl.TextCodec
    public java.lang.String encode(java.lang.String str) {
        io.jsonwebtoken.lang.Assert.hasText(str, "String argument to encode cannot be null or empty.");
        return encode(str.getBytes(UTF8));
    }
}
