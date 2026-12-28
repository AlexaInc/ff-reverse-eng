package io.jsonwebtoken.impl;

@java.lang.Deprecated
/* loaded from: /home/user/ff_apk/classes3.dex */
public class AndroidBase64Codec extends io.jsonwebtoken.impl.AbstractTextCodec {
    @Override // io.jsonwebtoken.impl.TextCodec
    public byte[] decode(java.lang.String str) {
        return io.jsonwebtoken.io.Decoders.BASE64.decode(str);
    }

    @Override // io.jsonwebtoken.impl.TextCodec
    public java.lang.String encode(byte[] bArr) {
        return io.jsonwebtoken.io.Encoders.BASE64.encode(bArr);
    }
}
