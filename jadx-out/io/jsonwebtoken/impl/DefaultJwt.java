package io.jsonwebtoken.impl;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class DefaultJwt<B> implements io.jsonwebtoken.Jwt<io.jsonwebtoken.Header, B> {
    private final B body;
    private final io.jsonwebtoken.Header header;

    public DefaultJwt(io.jsonwebtoken.Header header, B b9) {
        this.header = header;
        this.body = b9;
    }

    @Override // io.jsonwebtoken.Jwt
    public B getBody() {
        return this.body;
    }

    @Override // io.jsonwebtoken.Jwt
    public io.jsonwebtoken.Header getHeader() {
        return this.header;
    }

    public java.lang.String toString() {
        return "header=" + this.header + ",body=" + this.body;
    }
}
