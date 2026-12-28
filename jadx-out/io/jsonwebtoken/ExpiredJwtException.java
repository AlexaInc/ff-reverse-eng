package io.jsonwebtoken;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class ExpiredJwtException extends io.jsonwebtoken.ClaimJwtException {
    public ExpiredJwtException(io.jsonwebtoken.Header header, io.jsonwebtoken.Claims claims, java.lang.String str) {
        super(header, claims, str);
    }

    public ExpiredJwtException(io.jsonwebtoken.Header header, io.jsonwebtoken.Claims claims, java.lang.String str, java.lang.Throwable th) {
        super(header, claims, str, th);
    }
}
