package io.jsonwebtoken;

/* loaded from: /home/user/ff_apk/classes3.dex */
public interface JwtBuilder extends io.jsonwebtoken.ClaimsMutator<io.jsonwebtoken.JwtBuilder> {
    io.jsonwebtoken.JwtBuilder addClaims(java.util.Map<java.lang.String, java.lang.Object> map);

    io.jsonwebtoken.JwtBuilder base64UrlEncodeWith(io.jsonwebtoken.io.Encoder<byte[], java.lang.String> encoder);

    io.jsonwebtoken.JwtBuilder claim(java.lang.String str, java.lang.Object obj);

    java.lang.String compact();

    io.jsonwebtoken.JwtBuilder compressWith(io.jsonwebtoken.CompressionCodec compressionCodec);

    io.jsonwebtoken.JwtBuilder serializeToJsonWith(io.jsonwebtoken.io.Serializer<java.util.Map<java.lang.String, ?>> serializer);

    @Override // io.jsonwebtoken.ClaimsMutator
    io.jsonwebtoken.JwtBuilder setAudience(java.lang.String str);

    io.jsonwebtoken.JwtBuilder setClaims(io.jsonwebtoken.Claims claims);

    io.jsonwebtoken.JwtBuilder setClaims(java.util.Map<java.lang.String, ?> map);

    @Override // io.jsonwebtoken.ClaimsMutator
    io.jsonwebtoken.JwtBuilder setExpiration(java.util.Date date);

    io.jsonwebtoken.JwtBuilder setHeader(io.jsonwebtoken.Header header);

    io.jsonwebtoken.JwtBuilder setHeader(java.util.Map<java.lang.String, java.lang.Object> map);

    io.jsonwebtoken.JwtBuilder setHeaderParam(java.lang.String str, java.lang.Object obj);

    io.jsonwebtoken.JwtBuilder setHeaderParams(java.util.Map<java.lang.String, java.lang.Object> map);

    @Override // io.jsonwebtoken.ClaimsMutator
    io.jsonwebtoken.JwtBuilder setId(java.lang.String str);

    @Override // io.jsonwebtoken.ClaimsMutator
    io.jsonwebtoken.JwtBuilder setIssuedAt(java.util.Date date);

    @Override // io.jsonwebtoken.ClaimsMutator
    io.jsonwebtoken.JwtBuilder setIssuer(java.lang.String str);

    @Override // io.jsonwebtoken.ClaimsMutator
    io.jsonwebtoken.JwtBuilder setNotBefore(java.util.Date date);

    io.jsonwebtoken.JwtBuilder setPayload(java.lang.String str);

    @Override // io.jsonwebtoken.ClaimsMutator
    io.jsonwebtoken.JwtBuilder setSubject(java.lang.String str);

    @java.lang.Deprecated
    io.jsonwebtoken.JwtBuilder signWith(io.jsonwebtoken.SignatureAlgorithm signatureAlgorithm, java.lang.String str) throws io.jsonwebtoken.security.InvalidKeyException;

    @java.lang.Deprecated
    io.jsonwebtoken.JwtBuilder signWith(io.jsonwebtoken.SignatureAlgorithm signatureAlgorithm, java.security.Key key) throws io.jsonwebtoken.security.InvalidKeyException;

    @java.lang.Deprecated
    io.jsonwebtoken.JwtBuilder signWith(io.jsonwebtoken.SignatureAlgorithm signatureAlgorithm, byte[] bArr) throws io.jsonwebtoken.security.InvalidKeyException;

    io.jsonwebtoken.JwtBuilder signWith(java.security.Key key) throws io.jsonwebtoken.security.InvalidKeyException;

    io.jsonwebtoken.JwtBuilder signWith(java.security.Key key, io.jsonwebtoken.SignatureAlgorithm signatureAlgorithm) throws io.jsonwebtoken.security.InvalidKeyException;
}
