package com.google.android.gms.measurement.internal;

/* renamed from: com.google.android.gms.measurement.internal.l5, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class RunnableC1329l5 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ W5 f16422a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ Runnable f16423b;

    RunnableC1329l5(C1336m5 c1336m5, W5 w5, Runnable runnable) {
        this.f16422a = w5;
        this.f16423b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        W5 w5 = this.f16422a;
        w5.q();
        w5.p(this.f16423b);
        w5.s0();
    }
}
