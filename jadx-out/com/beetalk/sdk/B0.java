package com.beetalk.sdk;

/* loaded from: /home/user/ff_apk/classes.dex */
public enum B0 {
    CREATED(1),
    OPENING(2),
    TOKEN_AVAILABLE(3),
    CLOSED(4),
    CLOSED_WITH_ERROR(5),
    INSPECTION_WITH_ERROR(6),
    CLOSED_WITH_BIND_FAIL(7);


    /* renamed from: a, reason: collision with root package name */
    private int f13113a;

    B0(int i9) {
        this.f13113a = i9;
    }

    public int b() {
        return this.f13113a;
    }

    public boolean c() {
        return this == CLOSED || this == CLOSED_WITH_ERROR || this == INSPECTION_WITH_ERROR || this == CLOSED_WITH_BIND_FAIL;
    }
}
