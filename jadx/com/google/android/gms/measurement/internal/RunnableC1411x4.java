package com.google.android.gms.measurement.internal;

/* renamed from: com.google.android.gms.measurement.internal.x4, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class RunnableC1411x4 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ C1397v4 f16670a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ C1397v4 f16671b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ long f16672c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ boolean f16673d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ C4 f16674e;

    RunnableC1411x4(C4 c42, C1397v4 c1397v4, C1397v4 c1397v42, long j5, boolean z5) {
        this.f16670a = c1397v4;
        this.f16671b = c1397v42;
        this.f16672c = j5;
        this.f16673d = z5;
        this.f16674e = c42;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16674e.p(this.f16670a, this.f16671b, this.f16672c, this.f16673d, null);
    }
}
