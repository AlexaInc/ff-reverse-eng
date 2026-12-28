package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class T1 implements Z1 {

    /* renamed from: a, reason: collision with root package name */
    private final Z1[] f15410a;

    T1(Z1... z1Arr) {
        this.f15410a = z1Arr;
    }

    @Override // com.google.android.gms.internal.play_billing.Z1
    public final Y1 a(Class cls) {
        for (int i5 = 0; i5 < 2; i5++) {
            Z1 z12 = this.f15410a[i5];
            if (z12.b(cls)) {
                return z12.a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // com.google.android.gms.internal.play_billing.Z1
    public final boolean b(Class cls) {
        for (int i5 = 0; i5 < 2; i5++) {
            if (this.f15410a[i5].b(cls)) {
                return true;
            }
        }
        return false;
    }
}
