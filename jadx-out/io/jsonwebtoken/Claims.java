package io.jsonwebtoken;

/* loaded from: /home/user/ff_apk/classes3.dex */
public interface Claims extends java.util.Map<java.lang.String, java.lang.Object>, io.jsonwebtoken.ClaimsMutator<io.jsonwebtoken.Claims> {
    public static final java.lang.String AUDIENCE = "aud";
    public static final java.lang.String EXPIRATION = "exp";
    public static final java.lang.String ID = "jti";
    public static final java.lang.String ISSUED_AT = "iat";
    public static final java.lang.String ISSUER = "iss";
    public static final java.lang.String NOT_BEFORE = "nbf";
    public static final java.lang.String SUBJECT = "sub";

    <T> T get(java.lang.String str, java.lang.Class<T> cls);

    java.lang.String getAudience();

    java.util.Date getExpiration();

    java.lang.String getId();

    java.util.Date getIssuedAt();

    java.lang.String getIssuer();

    java.util.Date getNotBefore();

    java.lang.String getSubject();

    @Override // io.jsonwebtoken.ClaimsMutator
    io.jsonwebtoken.Claims setAudience(java.lang.String str);

    @Override // io.jsonwebtoken.ClaimsMutator
    io.jsonwebtoken.Claims setExpiration(java.util.Date date);

    @Override // io.jsonwebtoken.ClaimsMutator
    io.jsonwebtoken.Claims setId(java.lang.String str);

    @Override // io.jsonwebtoken.ClaimsMutator
    io.jsonwebtoken.Claims setIssuedAt(java.util.Date date);

    @Override // io.jsonwebtoken.ClaimsMutator
    io.jsonwebtoken.Claims setIssuer(java.lang.String str);

    @Override // io.jsonwebtoken.ClaimsMutator
    io.jsonwebtoken.Claims setNotBefore(java.util.Date date);

    @Override // io.jsonwebtoken.ClaimsMutator
    io.jsonwebtoken.Claims setSubject(java.lang.String str);
}
