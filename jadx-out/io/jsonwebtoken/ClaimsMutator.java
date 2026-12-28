package io.jsonwebtoken;

/* loaded from: /home/user/ff_apk/classes3.dex */
public interface ClaimsMutator<T extends io.jsonwebtoken.ClaimsMutator> {
    T setAudience(java.lang.String str);

    T setExpiration(java.util.Date date);

    T setId(java.lang.String str);

    T setIssuedAt(java.util.Date date);

    T setIssuer(java.lang.String str);

    T setNotBefore(java.util.Date date);

    T setSubject(java.lang.String str);
}
