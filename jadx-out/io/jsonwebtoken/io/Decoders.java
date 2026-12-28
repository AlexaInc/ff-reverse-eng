package io.jsonwebtoken.io;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class Decoders {
    public static final io.jsonwebtoken.io.Decoder<java.lang.String, byte[]> BASE64 = new io.jsonwebtoken.io.ExceptionPropagatingDecoder(new io.jsonwebtoken.io.Base64Decoder());
    public static final io.jsonwebtoken.io.Decoder<java.lang.String, byte[]> BASE64URL = new io.jsonwebtoken.io.ExceptionPropagatingDecoder(new io.jsonwebtoken.io.Base64UrlDecoder());

    private Decoders() {
    }
}
