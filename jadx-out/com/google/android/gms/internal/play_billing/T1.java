package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_apk/classes.dex */
final class T1 implements com.google.android.gms.internal.play_billing.Z1 {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.internal.play_billing.Z1[] f18493a;

    T1(com.google.android.gms.internal.play_billing.Z1... z1Arr) {
        this.f18493a = z1Arr;
    }

    @Override // com.google.android.gms.internal.play_billing.Z1
    public final com.google.android.gms.internal.play_billing.Y1 a(java.lang.Class cls) {
        for (int i9 = 0; i9 < 2; i9++) {
            com.google.android.gms.internal.play_billing.Z1 z12 = this.f18493a[i9];
            if (z12.b(cls)) {
                return z12.a(cls);
            }
        }
        throw new java.lang.UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // com.google.android.gms.internal.play_billing.Z1
    public final boolean b(java.lang.Class cls) {
        for (int i9 = 0; i9 < 2; i9++) {
            if (this.f18493a[i9].b(cls)) {
                return true;
            }
        }
        return false;
    }
}
