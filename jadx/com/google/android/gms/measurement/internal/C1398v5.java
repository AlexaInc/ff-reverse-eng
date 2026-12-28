package com.google.android.gms.measurement.internal;

import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.internal.measurement.HandlerC1079u0;

/* renamed from: com.google.android.gms.measurement.internal.v5, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1398v5 extends Z1 {

    /* renamed from: c, reason: collision with root package name */
    private Handler f16631c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f16632d;

    /* renamed from: e, reason: collision with root package name */
    protected final C1391u5 f16633e;

    /* renamed from: f, reason: collision with root package name */
    protected final C1384t5 f16634f;

    /* renamed from: g, reason: collision with root package name */
    protected final C1370r5 f16635g;

    C1398v5(X2 x22) {
        super(x22);
        this.f16632d = true;
        this.f16633e = new C1391u5(this);
        this.f16634f = new C1384t5(this);
        this.f16635g = new C1370r5(this);
    }

    static /* bridge */ /* synthetic */ void q(C1398v5 c1398v5, long j5) {
        c1398v5.h();
        c1398v5.u();
        X2 x22 = c1398v5.f16617a;
        x22.b().v().b("Activity paused, time", Long.valueOf(j5));
        c1398v5.f16635g.a(j5);
        if (x22.B().R()) {
            c1398v5.f16634f.b(j5);
        }
    }

    static /* bridge */ /* synthetic */ void r(C1398v5 c1398v5, long j5) {
        c1398v5.h();
        c1398v5.u();
        X2 x22 = c1398v5.f16617a;
        x22.b().v().b("Activity resumed, time", Long.valueOf(j5));
        if (x22.B().P(null, AbstractC1298h2.f16258b1)) {
            if (x22.B().R() || c1398v5.f16632d) {
                c1398v5.f16634f.c(j5);
            }
        } else if (x22.B().R() || x22.H().f15812u.b()) {
            c1398v5.f16634f.c(j5);
        }
        c1398v5.f16635g.b();
        C1391u5 c1391u5 = c1398v5.f16633e;
        C1398v5 c1398v52 = c1391u5.f16619a;
        c1398v52.h();
        if (c1398v52.f16617a.o()) {
            c1391u5.b(c1398v52.f16617a.d().a(), false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u() {
        h();
        if (this.f16631c == null) {
            this.f16631c = new HandlerC1079u0(Looper.getMainLooper());
        }
    }

    @Override // com.google.android.gms.measurement.internal.Z1
    protected final boolean n() {
        return false;
    }

    final void s(boolean z5) {
        h();
        this.f16632d = z5;
    }

    final boolean t() {
        h();
        return this.f16632d;
    }
}
