package io.jsonwebtoken.impl;

/* loaded from: /home/user/ff_apk/classes3.dex */
class ImmutableJwtParser implements io.jsonwebtoken.JwtParser {
    private final io.jsonwebtoken.JwtParser jwtParser;

    ImmutableJwtParser(io.jsonwebtoken.JwtParser jwtParser) {
        this.jwtParser = jwtParser;
    }

    private java.lang.IllegalStateException doNotMutate() {
        return new java.lang.IllegalStateException("Cannot mutate a JwtParser created from JwtParserBuilder.build(), the mutable methods in JwtParser will be removed before version 1.0");
    }

    @Override // io.jsonwebtoken.JwtParser
    public io.jsonwebtoken.JwtParser base64UrlDecodeWith(io.jsonwebtoken.io.Decoder<java.lang.String, byte[]> decoder) {
        throw doNotMutate();
    }

    @Override // io.jsonwebtoken.JwtParser
    public io.jsonwebtoken.JwtParser deserializeJsonWith(io.jsonwebtoken.io.Deserializer<java.util.Map<java.lang.String, ?>> deserializer) {
        throw doNotMutate();
    }

    @Override // io.jsonwebtoken.JwtParser
    public boolean isSigned(java.lang.String str) {
        return this.jwtParser.isSigned(str);
    }

    @Override // io.jsonwebtoken.JwtParser
    public io.jsonwebtoken.Jwt parse(java.lang.String str) throws io.jsonwebtoken.ExpiredJwtException, io.jsonwebtoken.MalformedJwtException, io.jsonwebtoken.security.SignatureException, java.lang.IllegalArgumentException {
        return this.jwtParser.parse(str);
    }

    @Override // io.jsonwebtoken.JwtParser
    public io.jsonwebtoken.Jws<io.jsonwebtoken.Claims> parseClaimsJws(java.lang.String str) throws io.jsonwebtoken.ExpiredJwtException, io.jsonwebtoken.UnsupportedJwtException, io.jsonwebtoken.MalformedJwtException, io.jsonwebtoken.security.SignatureException, java.lang.IllegalArgumentException {
        return this.jwtParser.parseClaimsJws(str);
    }

    @Override // io.jsonwebtoken.JwtParser
    public io.jsonwebtoken.Jwt<io.jsonwebtoken.Header, io.jsonwebtoken.Claims> parseClaimsJwt(java.lang.String str) throws io.jsonwebtoken.ExpiredJwtException, io.jsonwebtoken.UnsupportedJwtException, io.jsonwebtoken.MalformedJwtException, io.jsonwebtoken.security.SignatureException, java.lang.IllegalArgumentException {
        return this.jwtParser.parseClaimsJwt(str);
    }

    @Override // io.jsonwebtoken.JwtParser
    public io.jsonwebtoken.Jws<java.lang.String> parsePlaintextJws(java.lang.String str) throws io.jsonwebtoken.UnsupportedJwtException, io.jsonwebtoken.MalformedJwtException, io.jsonwebtoken.security.SignatureException, java.lang.IllegalArgumentException {
        return this.jwtParser.parsePlaintextJws(str);
    }

    @Override // io.jsonwebtoken.JwtParser
    public io.jsonwebtoken.Jwt<io.jsonwebtoken.Header, java.lang.String> parsePlaintextJwt(java.lang.String str) throws io.jsonwebtoken.UnsupportedJwtException, io.jsonwebtoken.MalformedJwtException, io.jsonwebtoken.security.SignatureException, java.lang.IllegalArgumentException {
        return this.jwtParser.parsePlaintextJwt(str);
    }

    @Override // io.jsonwebtoken.JwtParser
    public io.jsonwebtoken.JwtParser require(java.lang.String str, java.lang.Object obj) {
        throw doNotMutate();
    }

    @Override // io.jsonwebtoken.JwtParser
    public io.jsonwebtoken.JwtParser requireAudience(java.lang.String str) {
        throw doNotMutate();
    }

    @Override // io.jsonwebtoken.JwtParser
    public io.jsonwebtoken.JwtParser requireExpiration(java.util.Date date) {
        throw doNotMutate();
    }

    @Override // io.jsonwebtoken.JwtParser
    public io.jsonwebtoken.JwtParser requireId(java.lang.String str) {
        throw doNotMutate();
    }

    @Override // io.jsonwebtoken.JwtParser
    public io.jsonwebtoken.JwtParser requireIssuedAt(java.util.Date date) {
        throw doNotMutate();
    }

    @Override // io.jsonwebtoken.JwtParser
    public io.jsonwebtoken.JwtParser requireIssuer(java.lang.String str) {
        throw doNotMutate();
    }

    @Override // io.jsonwebtoken.JwtParser
    public io.jsonwebtoken.JwtParser requireNotBefore(java.util.Date date) {
        throw doNotMutate();
    }

    @Override // io.jsonwebtoken.JwtParser
    public io.jsonwebtoken.JwtParser requireSubject(java.lang.String str) {
        throw doNotMutate();
    }

    @Override // io.jsonwebtoken.JwtParser
    public io.jsonwebtoken.JwtParser setAllowedClockSkewSeconds(long j9) {
        throw doNotMutate();
    }

    @Override // io.jsonwebtoken.JwtParser
    public io.jsonwebtoken.JwtParser setClock(io.jsonwebtoken.Clock clock) {
        throw doNotMutate();
    }

    @Override // io.jsonwebtoken.JwtParser
    public io.jsonwebtoken.JwtParser setCompressionCodecResolver(io.jsonwebtoken.CompressionCodecResolver compressionCodecResolver) {
        throw doNotMutate();
    }

    @Override // io.jsonwebtoken.JwtParser
    public io.jsonwebtoken.JwtParser setSigningKey(byte[] bArr) {
        throw doNotMutate();
    }

    @Override // io.jsonwebtoken.JwtParser
    public io.jsonwebtoken.JwtParser setSigningKeyResolver(io.jsonwebtoken.SigningKeyResolver signingKeyResolver) {
        throw doNotMutate();
    }

    @Override // io.jsonwebtoken.JwtParser
    public <T> T parse(java.lang.String str, io.jsonwebtoken.JwtHandler<T> jwtHandler) throws io.jsonwebtoken.ExpiredJwtException, io.jsonwebtoken.UnsupportedJwtException, io.jsonwebtoken.MalformedJwtException, io.jsonwebtoken.security.SignatureException, java.lang.IllegalArgumentException {
        return (T) this.jwtParser.parse(str, jwtHandler);
    }

    @Override // io.jsonwebtoken.JwtParser
    public io.jsonwebtoken.JwtParser setSigningKey(java.lang.String str) {
        throw doNotMutate();
    }

    @Override // io.jsonwebtoken.JwtParser
    public io.jsonwebtoken.JwtParser setSigningKey(java.security.Key key) {
        throw doNotMutate();
    }
}
