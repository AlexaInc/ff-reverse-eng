package io.jsonwebtoken.impl;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class FixedClock implements io.jsonwebtoken.Clock {
    private final java.util.Date now;

    public FixedClock() {
        this(new java.util.Date());
    }

    @Override // io.jsonwebtoken.Clock
    public java.util.Date now() {
        return this.now;
    }

    public FixedClock(java.util.Date date) {
        this.now = date;
    }
}
