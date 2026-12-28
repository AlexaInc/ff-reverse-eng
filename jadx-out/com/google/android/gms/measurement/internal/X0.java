package com.google.android.gms.measurement.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
final class X0 {

    /* renamed from: a, reason: collision with root package name */
    private final r4.H f19113a;

    X0(r4.H h9) {
        this.f19113a = h9;
    }

    static com.google.android.gms.measurement.internal.X0 a(java.lang.String str) {
        return new com.google.android.gms.measurement.internal.X0((android.text.TextUtils.isEmpty(str) || str.length() > 1) ? r4.H.UNINITIALIZED : com.google.android.gms.measurement.internal.C1777y3.g(str.charAt(0)));
    }

    final r4.H b() {
        return this.f19113a;
    }

    final java.lang.String c() {
        return java.lang.String.valueOf(com.google.android.gms.measurement.internal.C1777y3.a(this.f19113a));
    }
}
