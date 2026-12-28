package io.jsonwebtoken.io;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class Encoders {
    public static final io.jsonwebtoken.io.Encoder<byte[], java.lang.String> BASE64 = new io.jsonwebtoken.io.ExceptionPropagatingEncoder(new io.jsonwebtoken.io.Base64Encoder());
    public static final io.jsonwebtoken.io.Encoder<byte[], java.lang.String> BASE64URL = new io.jsonwebtoken.io.ExceptionPropagatingEncoder(new io.jsonwebtoken.io.Base64UrlEncoder());

    private Encoders() {
    }
}
