package io.jsonwebtoken.impl;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class DefaultClock implements io.jsonwebtoken.Clock {
    public static final io.jsonwebtoken.Clock INSTANCE = new io.jsonwebtoken.impl.DefaultClock();

    @Override // io.jsonwebtoken.Clock
    public java.util.Date now() {
        return new java.util.Date();
    }
}
