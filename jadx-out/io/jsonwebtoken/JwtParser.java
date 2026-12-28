package io.jsonwebtoken;

/* loaded from: /home/user/ff_apk/classes3.dex */
public interface JwtParser {
    public static final char SEPARATOR_CHAR = '.';

    @java.lang.Deprecated
    io.jsonwebtoken.JwtParser base64UrlDecodeWith(io.jsonwebtoken.io.Decoder<java.lang.String, byte[]> decoder);

    @java.lang.Deprecated
    io.jsonwebtoken.JwtParser deserializeJsonWith(io.jsonwebtoken.io.Deserializer<java.util.Map<java.lang.String, ?>> deserializer);

    boolean isSigned(java.lang.String str);

    io.jsonwebtoken.Jwt parse(java.lang.String str) throws io.jsonwebtoken.ExpiredJwtException, io.jsonwebtoken.MalformedJwtException, io.jsonwebtoken.security.SignatureException, java.lang.IllegalArgumentException;

    <T> T parse(java.lang.String str, io.jsonwebtoken.JwtHandler<T> jwtHandler) throws io.jsonwebtoken.ExpiredJwtException, io.jsonwebtoken.UnsupportedJwtException, io.jsonwebtoken.MalformedJwtException, io.jsonwebtoken.security.SignatureException, java.lang.IllegalArgumentException;

    io.jsonwebtoken.Jws<io.jsonwebtoken.Claims> parseClaimsJws(java.lang.String str) throws io.jsonwebtoken.ExpiredJwtException, io.jsonwebtoken.UnsupportedJwtException, io.jsonwebtoken.MalformedJwtException, io.jsonwebtoken.security.SignatureException, java.lang.IllegalArgumentException;

    io.jsonwebtoken.Jwt<io.jsonwebtoken.Header, io.jsonwebtoken.Claims> parseClaimsJwt(java.lang.String str) throws io.jsonwebtoken.ExpiredJwtException, io.jsonwebtoken.UnsupportedJwtException, io.jsonwebtoken.MalformedJwtException, io.jsonwebtoken.security.SignatureException, java.lang.IllegalArgumentException;

    io.jsonwebtoken.Jws<java.lang.String> parsePlaintextJws(java.lang.String str) throws io.jsonwebtoken.UnsupportedJwtException, io.jsonwebtoken.MalformedJwtException, io.jsonwebtoken.security.SignatureException, java.lang.IllegalArgumentException;

    io.jsonwebtoken.Jwt<io.jsonwebtoken.Header, java.lang.String> parsePlaintextJwt(java.lang.String str) throws io.jsonwebtoken.UnsupportedJwtException, io.jsonwebtoken.MalformedJwtException, io.jsonwebtoken.security.SignatureException, java.lang.IllegalArgumentException;

    @java.lang.Deprecated
    io.jsonwebtoken.JwtParser require(java.lang.String str, java.lang.Object obj);

    @java.lang.Deprecated
    io.jsonwebtoken.JwtParser requireAudience(java.lang.String str);

    @java.lang.Deprecated
    io.jsonwebtoken.JwtParser requireExpiration(java.util.Date date);

    @java.lang.Deprecated
    io.jsonwebtoken.JwtParser requireId(java.lang.String str);

    @java.lang.Deprecated
    io.jsonwebtoken.JwtParser requireIssuedAt(java.util.Date date);

    @java.lang.Deprecated
    io.jsonwebtoken.JwtParser requireIssuer(java.lang.String str);

    @java.lang.Deprecated
    io.jsonwebtoken.JwtParser requireNotBefore(java.util.Date date);

    @java.lang.Deprecated
    io.jsonwebtoken.JwtParser requireSubject(java.lang.String str);

    @java.lang.Deprecated
    io.jsonwebtoken.JwtParser setAllowedClockSkewSeconds(long j9);

    @java.lang.Deprecated
    io.jsonwebtoken.JwtParser setClock(io.jsonwebtoken.Clock clock);

    @java.lang.Deprecated
    io.jsonwebtoken.JwtParser setCompressionCodecResolver(io.jsonwebtoken.CompressionCodecResolver compressionCodecResolver);

    @java.lang.Deprecated
    io.jsonwebtoken.JwtParser setSigningKey(java.lang.String str);

    @java.lang.Deprecated
    io.jsonwebtoken.JwtParser setSigningKey(java.security.Key key);

    @java.lang.Deprecated
    io.jsonwebtoken.JwtParser setSigningKey(byte[] bArr);

    @java.lang.Deprecated
    io.jsonwebtoken.JwtParser setSigningKeyResolver(io.jsonwebtoken.SigningKeyResolver signingKeyResolver);
}
