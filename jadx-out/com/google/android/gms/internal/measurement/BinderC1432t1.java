package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.t1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class BinderC1432t1 extends com.google.android.gms.internal.measurement.H0 {

    /* renamed from: g, reason: collision with root package name */
    private final r4.N f17973g;

    BinderC1432t1(r4.N n9) {
        this.f17973g = n9;
    }

    @Override // com.google.android.gms.internal.measurement.I0
    public final int b() {
        return java.lang.System.identityHashCode(this.f17973g);
    }

    @Override // com.google.android.gms.internal.measurement.I0
    public final void w1(java.lang.String str, java.lang.String str2, android.os.Bundle bundle, long j9) {
        this.f17973g.a(str, str2, bundle, j9);
    }
}
