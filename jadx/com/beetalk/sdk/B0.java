package com.beetalk.sdk;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public enum B0 {
    CREATED(1),
    OPENING(2),
    TOKEN_AVAILABLE(3),
    CLOSED(4),
    CLOSED_WITH_ERROR(5),
    INSPECTION_WITH_ERROR(6),
    CLOSED_WITH_BIND_FAIL(7);


    /* renamed from: a, reason: collision with root package name */
    private int f10030a;

    B0(int i5) {
        this.f10030a = i5;
    }

    public int b() {
        return this.f10030a;
    }

    public boolean c() {
        return this == CLOSED || this == CLOSED_WITH_ERROR || this == INSPECTION_WITH_ERROR || this == CLOSED_WITH_BIND_FAIL;
    }
}
