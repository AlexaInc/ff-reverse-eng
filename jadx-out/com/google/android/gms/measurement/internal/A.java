package com.google.android.gms.measurement.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
final class A {

    /* renamed from: a, reason: collision with root package name */
    final java.lang.String f18785a;

    /* renamed from: b, reason: collision with root package name */
    final java.lang.String f18786b;

    /* renamed from: c, reason: collision with root package name */
    final long f18787c;

    /* renamed from: d, reason: collision with root package name */
    final long f18788d;

    /* renamed from: e, reason: collision with root package name */
    final long f18789e;

    /* renamed from: f, reason: collision with root package name */
    final long f18790f;

    /* renamed from: g, reason: collision with root package name */
    final long f18791g;

    /* renamed from: h, reason: collision with root package name */
    final java.lang.Long f18792h;

    /* renamed from: i, reason: collision with root package name */
    final java.lang.Long f18793i;

    /* renamed from: j, reason: collision with root package name */
    final java.lang.Long f18794j;

    /* renamed from: k, reason: collision with root package name */
    final java.lang.Boolean f18795k;

    A(java.lang.String str, java.lang.String str2, long j9, long j10, long j11, long j12, long j13, java.lang.Long l9, java.lang.Long l10, java.lang.Long l11, java.lang.Boolean bool) {
        z3.AbstractC3519k.f(str);
        z3.AbstractC3519k.f(str2);
        z3.AbstractC3519k.a(j9 >= 0);
        z3.AbstractC3519k.a(j10 >= 0);
        z3.AbstractC3519k.a(j11 >= 0);
        z3.AbstractC3519k.a(j13 >= 0);
        this.f18785a = str;
        this.f18786b = str2;
        this.f18787c = j9;
        this.f18788d = j10;
        this.f18789e = j11;
        this.f18790f = j12;
        this.f18791g = j13;
        this.f18792h = l9;
        this.f18793i = l10;
        this.f18794j = l11;
        this.f18795k = bool;
    }

    final com.google.android.gms.measurement.internal.A a(java.lang.Long l9, java.lang.Long l10, java.lang.Boolean bool) {
        return new com.google.android.gms.measurement.internal.A(this.f18785a, this.f18786b, this.f18787c, this.f18788d, this.f18789e, this.f18790f, this.f18791g, this.f18792h, l9, l10, bool);
    }

    final com.google.android.gms.measurement.internal.A b(long j9, long j10) {
        return new com.google.android.gms.measurement.internal.A(this.f18785a, this.f18786b, this.f18787c, this.f18788d, this.f18789e, this.f18790f, j9, java.lang.Long.valueOf(j10), this.f18793i, this.f18794j, this.f18795k);
    }

    final com.google.android.gms.measurement.internal.A c(long j9) {
        return new com.google.android.gms.measurement.internal.A(this.f18785a, this.f18786b, this.f18787c, this.f18788d, this.f18789e, j9, this.f18791g, this.f18792h, this.f18793i, this.f18794j, this.f18795k);
    }
}
