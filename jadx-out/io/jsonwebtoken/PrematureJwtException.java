package io.jsonwebtoken;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class PrematureJwtException extends io.jsonwebtoken.ClaimJwtException {
    public PrematureJwtException(io.jsonwebtoken.Header header, io.jsonwebtoken.Claims claims, java.lang.String str) {
        super(header, claims, str);
    }

    public PrematureJwtException(io.jsonwebtoken.Header header, io.jsonwebtoken.Claims claims, java.lang.String str, java.lang.Throwable th) {
        super(header, claims, str, th);
    }
}
