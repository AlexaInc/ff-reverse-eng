package io.jsonwebtoken.io;

/* loaded from: /home/user/ff_apk/classes3.dex */
class Base64Encoder extends io.jsonwebtoken.io.Base64Support implements io.jsonwebtoken.io.Encoder<byte[], java.lang.String> {
    Base64Encoder() {
        super(io.jsonwebtoken.io.Base64.DEFAULT);
    }

    Base64Encoder(io.jsonwebtoken.io.Base64 base64) {
        super(base64);
    }

    @Override // io.jsonwebtoken.io.Encoder
    public java.lang.String encode(byte[] bArr) throws io.jsonwebtoken.io.EncodingException {
        io.jsonwebtoken.lang.Assert.notNull(bArr, "byte array argument cannot be null");
        return this.base64.encodeToString(bArr, false);
    }
}
