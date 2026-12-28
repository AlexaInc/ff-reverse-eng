package com.google.android.gms.measurement.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class B2 {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f18807a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f18808b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f18809c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f18810d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.measurement.internal.G2 f18811e;

    public B2(com.google.android.gms.measurement.internal.G2 g22, java.lang.String str, boolean z9) {
        this.f18811e = g22;
        z3.AbstractC3519k.f(str);
        this.f18807a = str;
        this.f18808b = z9;
    }

    public final void a(boolean z9) {
        android.content.SharedPreferences.Editor edit = this.f18811e.p().edit();
        edit.putBoolean(this.f18807a, z9);
        edit.apply();
        this.f18810d = z9;
    }

    public final boolean b() {
        if (!this.f18809c) {
            this.f18809c = true;
            com.google.android.gms.measurement.internal.G2 g22 = this.f18811e;
            this.f18810d = g22.p().getBoolean(this.f18807a, this.f18808b);
        }
        return this.f18810d;
    }
}
