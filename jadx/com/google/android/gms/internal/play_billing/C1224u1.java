package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.u1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1224u1 {

    /* renamed from: a, reason: collision with root package name */
    private final Object f15581a;

    /* renamed from: b, reason: collision with root package name */
    private final int f15582b;

    C1224u1(Object obj, int i5) {
        this.f15581a = obj;
        this.f15582b = i5;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1224u1)) {
            return false;
        }
        C1224u1 c1224u1 = (C1224u1) obj;
        return this.f15581a == c1224u1.f15581a && this.f15582b == c1224u1.f15582b;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.f15581a) * 65535) + this.f15582b;
    }
}
