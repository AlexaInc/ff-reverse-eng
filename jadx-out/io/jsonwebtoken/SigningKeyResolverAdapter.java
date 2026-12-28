package io.jsonwebtoken;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class SigningKeyResolverAdapter implements io.jsonwebtoken.SigningKeyResolver {
    @Override // io.jsonwebtoken.SigningKeyResolver
    public java.security.Key resolveSigningKey(io.jsonwebtoken.JwsHeader jwsHeader, io.jsonwebtoken.Claims claims) {
        io.jsonwebtoken.SignatureAlgorithm forName = io.jsonwebtoken.SignatureAlgorithm.forName(jwsHeader.getAlgorithm());
        io.jsonwebtoken.lang.Assert.isTrue(forName.isHmac(), "The default resolveSigningKey(JwsHeader, Claims) implementation cannot be used for asymmetric key algorithms (RSA, Elliptic Curve).  Override the resolveSigningKey(JwsHeader, Claims) method instead and return a Key instance appropriate for the " + forName.name() + " algorithm.");
        return new javax.crypto.spec.SecretKeySpec(resolveSigningKeyBytes(jwsHeader, claims), forName.getJcaName());
    }

    public byte[] resolveSigningKeyBytes(io.jsonwebtoken.JwsHeader jwsHeader, io.jsonwebtoken.Claims claims) {
        throw new io.jsonwebtoken.UnsupportedJwtException("The specified SigningKeyResolver implementation does not support Claims JWS signing key resolution.  Consider overriding either the resolveSigningKey(JwsHeader, Claims) method or, for HMAC algorithms, the resolveSigningKeyBytes(JwsHeader, Claims) method.");
    }

    public byte[] resolveSigningKeyBytes(io.jsonwebtoken.JwsHeader jwsHeader, java.lang.String str) {
        throw new io.jsonwebtoken.UnsupportedJwtException("The specified SigningKeyResolver implementation does not support plaintext JWS signing key resolution.  Consider overriding either the resolveSigningKey(JwsHeader, String) method or, for HMAC algorithms, the resolveSigningKeyBytes(JwsHeader, String) method.");
    }

    @Override // io.jsonwebtoken.SigningKeyResolver
    public java.security.Key resolveSigningKey(io.jsonwebtoken.JwsHeader jwsHeader, java.lang.String str) {
        io.jsonwebtoken.SignatureAlgorithm forName = io.jsonwebtoken.SignatureAlgorithm.forName(jwsHeader.getAlgorithm());
        io.jsonwebtoken.lang.Assert.isTrue(forName.isHmac(), "The default resolveSigningKey(JwsHeader, String) implementation cannot be used for asymmetric key algorithms (RSA, Elliptic Curve).  Override the resolveSigningKey(JwsHeader, String) method instead and return a Key instance appropriate for the " + forName.name() + " algorithm.");
        return new javax.crypto.spec.SecretKeySpec(resolveSigningKeyBytes(jwsHeader, str), forName.getJcaName());
    }
}
