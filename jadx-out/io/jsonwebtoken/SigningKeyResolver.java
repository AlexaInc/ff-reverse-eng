package io.jsonwebtoken;

/* loaded from: /home/user/ff_apk/classes3.dex */
public interface SigningKeyResolver {
    java.security.Key resolveSigningKey(io.jsonwebtoken.JwsHeader jwsHeader, io.jsonwebtoken.Claims claims);

    java.security.Key resolveSigningKey(io.jsonwebtoken.JwsHeader jwsHeader, java.lang.String str);
}
