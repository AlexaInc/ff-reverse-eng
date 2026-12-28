package com.google.android.gms.measurement.internal;

/* renamed from: com.google.android.gms.measurement.internal.q5, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class RunnableC1364q5 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final long f16555a;

    /* renamed from: b, reason: collision with root package name */
    final long f16556b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ C1370r5 f16557c;

    RunnableC1364q5(C1370r5 c1370r5, long j5, long j6) {
        this.f16557c = c1370r5;
        this.f16555a = j5;
        this.f16556b = j6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16557c.f16573b.f16617a.f().A(new Runnable() { // from class: com.google.android.gms.measurement.internal.p5
            @Override // java.lang.Runnable
            public final void run() {
                RunnableC1364q5 runnableC1364q5 = RunnableC1364q5.this;
                C1398v5 c1398v5 = runnableC1364q5.f16557c.f16573b;
                long j5 = runnableC1364q5.f16555a;
                long j6 = runnableC1364q5.f16556b;
                c1398v5.h();
                X2 x22 = c1398v5.f16617a;
                x22.b().q().a("Application going to the background");
                x22.H().f15812u.a(true);
                c1398v5.s(true);
                if (!x22.B().R()) {
                    C1384t5 c1384t5 = c1398v5.f16634f;
                    c1384t5.d(false, false, j6);
                    c1384t5.b(j6);
                }
                x22.b().u().b("Application backgrounded at: timestamp_millis", Long.valueOf(j5));
                X2 x23 = c1398v5.f16617a;
                C1342n4 K5 = x23.K();
                K5.h();
                X2 x24 = K5.f16617a;
                K5.i();
                C1301h5 O5 = x24.O();
                O5.h();
                O5.i();
                if (!O5.Q() || O5.f16617a.Q().y0() >= 242600) {
                    x24.O().l0();
                }
                if (x22.B().P(null, AbstractC1298h2.f16240T0)) {
                    long C5 = x22.Q().c0(x22.c().getPackageName(), x22.B().K()) ? 1000L : x22.B().C(x22.c().getPackageName(), AbstractC1298h2.f16209E);
                    x22.b().v().b("[sgtm] Scheduling batch upload with minimum latency in millis", Long.valueOf(C5));
                    x23.M().q(C5);
                }
            }
        });
    }
}
