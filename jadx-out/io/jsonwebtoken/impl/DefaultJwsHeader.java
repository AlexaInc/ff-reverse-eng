package io.jsonwebtoken.impl;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class DefaultJwsHeader extends io.jsonwebtoken.impl.DefaultHeader implements io.jsonwebtoken.JwsHeader {
    public DefaultJwsHeader() {
    }

    @Override // io.jsonwebtoken.JwsHeader
    public java.lang.String getAlgorithm() {
        return getString(io.jsonwebtoken.JwsHeader.ALGORITHM);
    }

    @Override // io.jsonwebtoken.JwsHeader
    public java.lang.String getKeyId() {
        return getString(io.jsonwebtoken.JwsHeader.KEY_ID);
    }

    @Override // io.jsonwebtoken.JwsHeader
    public io.jsonwebtoken.JwsHeader setAlgorithm(java.lang.String str) {
        setValue(io.jsonwebtoken.JwsHeader.ALGORITHM, str);
        return this;
    }

    @Override // io.jsonwebtoken.JwsHeader
    public io.jsonwebtoken.JwsHeader setKeyId(java.lang.String str) {
        setValue(io.jsonwebtoken.JwsHeader.KEY_ID, str);
        return this;
    }

    public DefaultJwsHeader(java.util.Map<java.lang.String, java.lang.Object> map) {
        super(map);
    }
}
