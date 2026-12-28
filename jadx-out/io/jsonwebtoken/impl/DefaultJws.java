package io.jsonwebtoken.impl;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class DefaultJws<B> implements io.jsonwebtoken.Jws<B> {
    private final B body;
    private final io.jsonwebtoken.JwsHeader header;
    private final java.lang.String signature;

    public DefaultJws(io.jsonwebtoken.JwsHeader jwsHeader, B b9, java.lang.String str) {
        this.header = jwsHeader;
        this.body = b9;
        this.signature = str;
    }

    @Override // io.jsonwebtoken.Jwt
    public B getBody() {
        return this.body;
    }

    @Override // io.jsonwebtoken.Jws
    public java.lang.String getSignature() {
        return this.signature;
    }

    public java.lang.String toString() {
        return "header=" + this.header + ",body=" + this.body + ",signature=" + this.signature;
    }

    @Override // io.jsonwebtoken.Jwt
    public io.jsonwebtoken.JwsHeader getHeader() {
        return this.header;
    }
}
