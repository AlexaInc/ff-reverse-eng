package com.google.android.gms.measurement.internal;

/* renamed from: com.google.android.gms.measurement.internal.z4, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class RunnableC1425z4 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ long f16699a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ C4 f16700b;

    RunnableC1425z4(C4 c42, long j5) {
        this.f16699a = j5;
        this.f16700b = c42;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4 c42 = this.f16700b;
        c42.f16617a.A().n(this.f16699a);
        c42.f15749e = null;
    }
}
