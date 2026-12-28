package com.google.android.gms.measurement.internal;

/* renamed from: com.google.android.gms.measurement.internal.w4, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class RunnableC1764w4 implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ android.os.Bundle f19731a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.measurement.internal.C1757v4 f19732b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.measurement.internal.C1757v4 f19733c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ long f19734d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.measurement.internal.C4 f19735e;

    RunnableC1764w4(com.google.android.gms.measurement.internal.C4 c42, android.os.Bundle bundle, com.google.android.gms.measurement.internal.C1757v4 c1757v4, com.google.android.gms.measurement.internal.C1757v4 c1757v42, long j9) {
        this.f19731a = bundle;
        this.f19732b = c1757v4;
        this.f19733c = c1757v42;
        this.f19734d = j9;
        this.f19735e = c42;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.gms.measurement.internal.C4.x(this.f19735e, this.f19731a, this.f19732b, this.f19733c, this.f19734d);
    }
}
