package io.jsonwebtoken.impl;

@java.lang.Deprecated
/* loaded from: /home/user/ff_apk/classes3.dex */
public interface TextCodec {

    @java.lang.Deprecated
    public static final io.jsonwebtoken.impl.TextCodec BASE64 = new io.jsonwebtoken.impl.Base64Codec();

    @java.lang.Deprecated
    public static final io.jsonwebtoken.impl.TextCodec BASE64URL = new io.jsonwebtoken.impl.Base64UrlCodec();

    byte[] decode(java.lang.String str);

    java.lang.String decodeToString(java.lang.String str);

    java.lang.String encode(java.lang.String str);

    java.lang.String encode(byte[] bArr);
}
