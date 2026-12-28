package io.jsonwebtoken;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class JwtHandlerAdapter<T> implements io.jsonwebtoken.JwtHandler<T> {
    @Override // io.jsonwebtoken.JwtHandler
    public T onClaimsJws(io.jsonwebtoken.Jws<io.jsonwebtoken.Claims> jws) {
        throw new io.jsonwebtoken.UnsupportedJwtException("Signed Claims JWSs are not supported.");
    }

    @Override // io.jsonwebtoken.JwtHandler
    public T onClaimsJwt(io.jsonwebtoken.Jwt<io.jsonwebtoken.Header, io.jsonwebtoken.Claims> jwt) {
        throw new io.jsonwebtoken.UnsupportedJwtException("Unsigned Claims JWTs are not supported.");
    }

    @Override // io.jsonwebtoken.JwtHandler
    public T onPlaintextJws(io.jsonwebtoken.Jws<java.lang.String> jws) {
        throw new io.jsonwebtoken.UnsupportedJwtException("Signed plaintext JWSs are not supported.");
    }

    @Override // io.jsonwebtoken.JwtHandler
    public T onPlaintextJwt(io.jsonwebtoken.Jwt<io.jsonwebtoken.Header, java.lang.String> jwt) {
        throw new io.jsonwebtoken.UnsupportedJwtException("Unsigned plaintext JWTs are not supported.");
    }
}
