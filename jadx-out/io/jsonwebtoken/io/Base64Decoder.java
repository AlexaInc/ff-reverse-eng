package io.jsonwebtoken.io;

/* loaded from: /home/user/ff_apk/classes3.dex */
class Base64Decoder extends io.jsonwebtoken.io.Base64Support implements io.jsonwebtoken.io.Decoder<java.lang.String, byte[]> {
    Base64Decoder() {
        super(io.jsonwebtoken.io.Base64.DEFAULT);
    }

    Base64Decoder(io.jsonwebtoken.io.Base64 base64) {
        super(base64);
    }

    @Override // io.jsonwebtoken.io.Decoder
    public byte[] decode(java.lang.String str) throws io.jsonwebtoken.io.DecodingException {
        io.jsonwebtoken.lang.Assert.notNull(str, "String argument cannot be null");
        return this.base64.decodeFast(str.toCharArray());
    }
}
