package com.google.android.gms.measurement.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class Z5 {

    /* renamed from: a, reason: collision with root package name */
    private final long f19184a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.internal.measurement.U2 f19185b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f19186c;

    /* renamed from: d, reason: collision with root package name */
    private final java.util.Map f19187d;

    /* renamed from: e, reason: collision with root package name */
    private final r4.a0 f19188e;

    /* renamed from: f, reason: collision with root package name */
    private final long f19189f;

    /* renamed from: g, reason: collision with root package name */
    private final long f19190g;

    /* renamed from: h, reason: collision with root package name */
    private final int f19191h;

    /* synthetic */ Z5(long j9, com.google.android.gms.internal.measurement.U2 u22, java.lang.String str, java.util.Map map, r4.a0 a0Var, long j10, long j11, long j12, int i9, r4.n0 n0Var) {
        this.f19184a = j9;
        this.f19185b = u22;
        this.f19186c = str;
        this.f19187d = map;
        this.f19188e = a0Var;
        this.f19189f = j11;
        this.f19190g = j12;
        this.f19191h = i9;
    }

    public final int a() {
        return this.f19191h;
    }

    public final long b() {
        return this.f19190g;
    }

    public final long c() {
        return this.f19184a;
    }

    public final r4.a0 d() {
        return this.f19188e;
    }

    public final com.google.android.gms.measurement.internal.zzpa e() {
        android.os.Bundle bundle = new android.os.Bundle();
        for (java.util.Map.Entry entry : this.f19187d.entrySet()) {
            bundle.putString((java.lang.String) entry.getKey(), (java.lang.String) entry.getValue());
        }
        long j9 = this.f19184a;
        com.google.android.gms.internal.measurement.U2 u22 = this.f19185b;
        java.lang.String str = this.f19186c;
        r4.a0 a0Var = this.f19188e;
        return new com.google.android.gms.measurement.internal.zzpa(j9, u22.g(), str, bundle, a0Var.a(), this.f19189f, "");
    }

    public final com.google.android.gms.measurement.internal.J5 f() {
        return new com.google.android.gms.measurement.internal.J5(this.f19186c, this.f19187d, this.f19188e, null);
    }

    public final com.google.android.gms.internal.measurement.U2 g() {
        return this.f19185b;
    }

    public final java.lang.String h() {
        return this.f19186c;
    }
}
