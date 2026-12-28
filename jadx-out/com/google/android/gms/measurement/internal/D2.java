package com.google.android.gms.measurement.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class D2 {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f18843a;

    /* renamed from: b, reason: collision with root package name */
    private final long f18844b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f18845c;

    /* renamed from: d, reason: collision with root package name */
    private long f18846d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.measurement.internal.G2 f18847e;

    public D2(com.google.android.gms.measurement.internal.G2 g22, java.lang.String str, long j9) {
        this.f18847e = g22;
        z3.AbstractC3519k.f(str);
        this.f18843a = str;
        this.f18844b = j9;
    }

    public final long a() {
        if (!this.f18845c) {
            this.f18845c = true;
            com.google.android.gms.measurement.internal.G2 g22 = this.f18847e;
            this.f18846d = g22.p().getLong(this.f18843a, this.f18844b);
        }
        return this.f18846d;
    }

    public final void b(long j9) {
        android.content.SharedPreferences.Editor edit = this.f18847e.p().edit();
        edit.putLong(this.f18843a, j9);
        edit.apply();
        this.f18846d = j9;
    }
}
