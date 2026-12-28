package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public enum U2 implements H1 {
    BROADCAST_ACTION_UNSPECIFIED(0),
    PURCHASES_UPDATED_ACTION(1),
    LOCAL_PURCHASES_UPDATED_ACTION(2),
    ALTERNATIVE_BILLING_ACTION(3);


    /* renamed from: a, reason: collision with root package name */
    private final int f15422a;

    U2(int i5) {
        this.f15422a = i5;
    }

    public final int a() {
        return this.f15422a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f15422a);
    }
}
