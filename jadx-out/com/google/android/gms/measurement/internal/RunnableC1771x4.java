package com.google.android.gms.measurement.internal;

/* renamed from: com.google.android.gms.measurement.internal.x4, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class RunnableC1771x4 implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.measurement.internal.C1757v4 f19753a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.measurement.internal.C1757v4 f19754b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ long f19755c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ boolean f19756d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.measurement.internal.C4 f19757e;

    RunnableC1771x4(com.google.android.gms.measurement.internal.C4 c42, com.google.android.gms.measurement.internal.C1757v4 c1757v4, com.google.android.gms.measurement.internal.C1757v4 c1757v42, long j9, boolean z9) {
        this.f19753a = c1757v4;
        this.f19754b = c1757v42;
        this.f19755c = j9;
        this.f19756d = z9;
        this.f19757e = c42;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f19757e.p(this.f19753a, this.f19754b, this.f19755c, this.f19756d, null);
    }
}
