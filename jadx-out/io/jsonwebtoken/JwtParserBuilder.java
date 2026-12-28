package io.jsonwebtoken;

/* loaded from: /home/user/ff_apk/classes3.dex */
public interface JwtParserBuilder {
    io.jsonwebtoken.JwtParserBuilder base64UrlDecodeWith(io.jsonwebtoken.io.Decoder<java.lang.String, byte[]> decoder);

    io.jsonwebtoken.JwtParser build();

    io.jsonwebtoken.JwtParserBuilder deserializeJsonWith(io.jsonwebtoken.io.Deserializer<java.util.Map<java.lang.String, ?>> deserializer);

    io.jsonwebtoken.JwtParserBuilder require(java.lang.String str, java.lang.Object obj);

    io.jsonwebtoken.JwtParserBuilder requireAudience(java.lang.String str);

    io.jsonwebtoken.JwtParserBuilder requireExpiration(java.util.Date date);

    io.jsonwebtoken.JwtParserBuilder requireId(java.lang.String str);

    io.jsonwebtoken.JwtParserBuilder requireIssuedAt(java.util.Date date);

    io.jsonwebtoken.JwtParserBuilder requireIssuer(java.lang.String str);

    io.jsonwebtoken.JwtParserBuilder requireNotBefore(java.util.Date date);

    io.jsonwebtoken.JwtParserBuilder requireSubject(java.lang.String str);

    io.jsonwebtoken.JwtParserBuilder setAllowedClockSkewSeconds(long j9);

    io.jsonwebtoken.JwtParserBuilder setClock(io.jsonwebtoken.Clock clock);

    io.jsonwebtoken.JwtParserBuilder setCompressionCodecResolver(io.jsonwebtoken.CompressionCodecResolver compressionCodecResolver);

    io.jsonwebtoken.JwtParserBuilder setSigningKey(java.lang.String str);

    io.jsonwebtoken.JwtParserBuilder setSigningKey(java.security.Key key);

    io.jsonwebtoken.JwtParserBuilder setSigningKey(byte[] bArr);

    io.jsonwebtoken.JwtParserBuilder setSigningKeyResolver(io.jsonwebtoken.SigningKeyResolver signingKeyResolver);
}
