package com.google.android.gms.measurement.internal;

import android.os.Handler;

/* renamed from: com.google.android.gms.measurement.internal.r5, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1370r5 {

    /* renamed from: a, reason: collision with root package name */
    private RunnableC1364q5 f16572a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ C1398v5 f16573b;

    C1370r5(C1398v5 c1398v5) {
        this.f16573b = c1398v5;
    }

    final void a(long j5) {
        Handler handler;
        C1398v5 c1398v5 = this.f16573b;
        this.f16572a = new RunnableC1364q5(this, c1398v5.f16617a.d().a(), j5);
        handler = c1398v5.f16631c;
        handler.postDelayed(this.f16572a, 2000L);
    }

    final void b() {
        Handler handler;
        C1398v5 c1398v5 = this.f16573b;
        c1398v5.h();
        RunnableC1364q5 runnableC1364q5 = this.f16572a;
        if (runnableC1364q5 != null) {
            handler = c1398v5.f16631c;
            handler.removeCallbacks(runnableC1364q5);
        }
        X2 x22 = c1398v5.f16617a;
        x22.H().f15812u.a(false);
        c1398v5.s(false);
        if (x22.B().P(null, AbstractC1298h2.f16255a1)) {
            X2 x23 = c1398v5.f16617a;
            if (x23.K().d0()) {
                x22.b().v().a("Retrying trigger URI registration in foreground");
                x23.K().I();
            }
        }
    }
}
