package io.jsonwebtoken.io;

/* loaded from: /home/user/ff_apk/classes3.dex */
class Base64Support {
    protected final io.jsonwebtoken.io.Base64 base64;

    Base64Support(io.jsonwebtoken.io.Base64 base64) {
        io.jsonwebtoken.lang.Assert.notNull(base64, "Base64 argument cannot be null");
        this.base64 = base64;
    }
}
