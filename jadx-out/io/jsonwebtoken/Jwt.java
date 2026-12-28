package io.jsonwebtoken;

/* loaded from: /home/user/ff_apk/classes3.dex */
public interface Jwt<H extends io.jsonwebtoken.Header, B> {
    B getBody();

    H getHeader();
}
