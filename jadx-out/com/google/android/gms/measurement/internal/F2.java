package com.google.android.gms.measurement.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class F2 {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f18867a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f18868b;

    /* renamed from: c, reason: collision with root package name */
    private java.lang.String f18869c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.measurement.internal.G2 f18870d;

    public F2(com.google.android.gms.measurement.internal.G2 g22, java.lang.String str, java.lang.String str2) {
        this.f18870d = g22;
        z3.AbstractC3519k.f(str);
        this.f18867a = str;
    }

    public final java.lang.String a() {
        if (!this.f18868b) {
            this.f18868b = true;
            com.google.android.gms.measurement.internal.G2 g22 = this.f18870d;
            this.f18869c = g22.p().getString(this.f18867a, null);
        }
        return this.f18869c;
    }

    public final void b(java.lang.String str) {
        android.content.SharedPreferences.Editor edit = this.f18870d.p().edit();
        edit.putString(this.f18867a, str);
        edit.apply();
        this.f18869c = str;
    }
}
