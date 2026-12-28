package io.jsonwebtoken.impl;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class DefaultHeader<T extends io.jsonwebtoken.Header<T>> extends io.jsonwebtoken.impl.JwtMap implements io.jsonwebtoken.Header<T> {
    public DefaultHeader() {
    }

    @Override // io.jsonwebtoken.Header
    public java.lang.String getCompressionAlgorithm() {
        java.lang.String string = getString(io.jsonwebtoken.Header.COMPRESSION_ALGORITHM);
        return !io.jsonwebtoken.lang.Strings.hasText(string) ? getString(io.jsonwebtoken.Header.DEPRECATED_COMPRESSION_ALGORITHM) : string;
    }

    @Override // io.jsonwebtoken.Header
    public java.lang.String getContentType() {
        return getString(io.jsonwebtoken.Header.CONTENT_TYPE);
    }

    @Override // io.jsonwebtoken.Header
    public java.lang.String getType() {
        return getString(io.jsonwebtoken.Header.TYPE);
    }

    @Override // io.jsonwebtoken.Header
    public T setCompressionAlgorithm(java.lang.String str) {
        setValue(io.jsonwebtoken.Header.COMPRESSION_ALGORITHM, str);
        return this;
    }

    @Override // io.jsonwebtoken.Header
    public T setContentType(java.lang.String str) {
        setValue(io.jsonwebtoken.Header.CONTENT_TYPE, str);
        return this;
    }

    @Override // io.jsonwebtoken.Header
    public T setType(java.lang.String str) {
        setValue(io.jsonwebtoken.Header.TYPE, str);
        return this;
    }

    public DefaultHeader(java.util.Map<java.lang.String, java.lang.Object> map) {
        super(map);
    }
}
