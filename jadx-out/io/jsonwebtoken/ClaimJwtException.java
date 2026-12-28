package io.jsonwebtoken;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class ClaimJwtException extends io.jsonwebtoken.JwtException {
    public static final java.lang.String INCORRECT_EXPECTED_CLAIM_MESSAGE_TEMPLATE = "Expected %s claim to be: %s, but was: %s.";
    public static final java.lang.String MISSING_EXPECTED_CLAIM_MESSAGE_TEMPLATE = "Expected %s claim to be: %s, but was not present in the JWT claims.";
    private final io.jsonwebtoken.Claims claims;
    private final io.jsonwebtoken.Header header;

    protected ClaimJwtException(io.jsonwebtoken.Header header, io.jsonwebtoken.Claims claims, java.lang.String str) {
        super(str);
        this.header = header;
        this.claims = claims;
    }

    public io.jsonwebtoken.Claims getClaims() {
        return this.claims;
    }

    public io.jsonwebtoken.Header getHeader() {
        return this.header;
    }

    protected ClaimJwtException(io.jsonwebtoken.Header header, io.jsonwebtoken.Claims claims, java.lang.String str, java.lang.Throwable th) {
        super(str, th);
        this.header = header;
        this.claims = claims;
    }
}
