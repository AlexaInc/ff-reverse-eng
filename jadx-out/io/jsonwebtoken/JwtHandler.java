package io.jsonwebtoken;

/* loaded from: /home/user/ff_apk/classes3.dex */
public interface JwtHandler<T> {
    T onClaimsJws(io.jsonwebtoken.Jws<io.jsonwebtoken.Claims> jws);

    T onClaimsJwt(io.jsonwebtoken.Jwt<io.jsonwebtoken.Header, io.jsonwebtoken.Claims> jwt);

    T onPlaintextJws(io.jsonwebtoken.Jws<java.lang.String> jws);

    T onPlaintextJwt(io.jsonwebtoken.Jwt<io.jsonwebtoken.Header, java.lang.String> jwt);
}
