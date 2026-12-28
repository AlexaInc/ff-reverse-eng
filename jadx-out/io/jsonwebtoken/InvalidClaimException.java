package io.jsonwebtoken;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class InvalidClaimException extends io.jsonwebtoken.ClaimJwtException {
    private java.lang.String claimName;
    private java.lang.Object claimValue;

    protected InvalidClaimException(io.jsonwebtoken.Header header, io.jsonwebtoken.Claims claims, java.lang.String str) {
        super(header, claims, str);
    }

    public java.lang.String getClaimName() {
        return this.claimName;
    }

    public java.lang.Object getClaimValue() {
        return this.claimValue;
    }

    public void setClaimName(java.lang.String str) {
        this.claimName = str;
    }

    public void setClaimValue(java.lang.Object obj) {
        this.claimValue = obj;
    }

    protected InvalidClaimException(io.jsonwebtoken.Header header, io.jsonwebtoken.Claims claims, java.lang.String str, java.lang.Throwable th) {
        super(header, claims, str, th);
    }
}
