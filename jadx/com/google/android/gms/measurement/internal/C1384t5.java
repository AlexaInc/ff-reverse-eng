package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* renamed from: com.google.android.gms.measurement.internal.t5, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1384t5 {

    /* renamed from: a, reason: collision with root package name */
    protected long f16607a;

    /* renamed from: b, reason: collision with root package name */
    protected long f16608b;

    /* renamed from: c, reason: collision with root package name */
    private final AbstractC1392v f16609c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ C1398v5 f16610d;

    public C1384t5(C1398v5 c1398v5) {
        this.f16610d = c1398v5;
        this.f16609c = new C1377s5(this, c1398v5.f16617a);
        long c5 = c1398v5.f16617a.d().c();
        this.f16607a = c5;
        this.f16608b = c5;
    }

    final void a() {
        this.f16609c.b();
        X2 x22 = this.f16610d.f16617a;
        long c5 = x22.B().P(null, AbstractC1298h2.f16261c1) ? x22.d().c() : 0L;
        this.f16607a = c5;
        this.f16608b = c5;
    }

    final void b(long j5) {
        this.f16609c.b();
    }

    final void c(long j5) {
        this.f16610d.h();
        this.f16609c.b();
        this.f16607a = j5;
        this.f16608b = j5;
    }

    public final boolean d(boolean z5, boolean z6, long j5) {
        C1398v5 c1398v5 = this.f16610d;
        c1398v5.h();
        c1398v5.i();
        if (c1398v5.f16617a.o()) {
            X2 x22 = c1398v5.f16617a;
            x22.H().f15809r.b(x22.d().a());
        }
        long j6 = j5 - this.f16607a;
        if (!z5 && j6 < 1000) {
            c1398v5.f16617a.b().v().b("Screen exposed for less than 1000 ms. Event not sent. time", Long.valueOf(j6));
            return false;
        }
        if (!z6) {
            j6 = j5 - this.f16608b;
            this.f16608b = j5;
        }
        X2 x23 = c1398v5.f16617a;
        x23.b().v().b("Recording user engagement, ms", Long.valueOf(j6));
        Bundle bundle = new Bundle();
        bundle.putLong("_et", j6);
        boolean z7 = !x23.B().R();
        X2 x24 = c1398v5.f16617a;
        f6.B(x24.N().t(z7), bundle, true);
        if (!z6) {
            x24.K().F("auto", "_e", bundle);
        }
        this.f16607a = j5;
        AbstractC1392v abstractC1392v = this.f16609c;
        abstractC1392v.b();
        abstractC1392v.d(((Long) AbstractC1298h2.f16302q0.a(null)).longValue());
        return true;
    }
}
