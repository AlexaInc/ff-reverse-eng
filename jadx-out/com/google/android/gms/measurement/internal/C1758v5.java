package com.google.android.gms.measurement.internal;

/* renamed from: com.google.android.gms.measurement.internal.v5, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1758v5 extends com.google.android.gms.measurement.internal.Z1 {

    /* renamed from: c, reason: collision with root package name */
    private android.os.Handler f19714c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f19715d;

    /* renamed from: e, reason: collision with root package name */
    protected final com.google.android.gms.measurement.internal.C1751u5 f19716e;

    /* renamed from: f, reason: collision with root package name */
    protected final com.google.android.gms.measurement.internal.C1744t5 f19717f;

    /* renamed from: g, reason: collision with root package name */
    protected final com.google.android.gms.measurement.internal.C1730r5 f19718g;

    C1758v5(com.google.android.gms.measurement.internal.X2 x22) {
        super(x22);
        this.f19715d = true;
        this.f19716e = new com.google.android.gms.measurement.internal.C1751u5(this);
        this.f19717f = new com.google.android.gms.measurement.internal.C1744t5(this);
        this.f19718g = new com.google.android.gms.measurement.internal.C1730r5(this);
    }

    static /* bridge */ /* synthetic */ void q(com.google.android.gms.measurement.internal.C1758v5 c1758v5, long j9) {
        c1758v5.h();
        c1758v5.u();
        com.google.android.gms.measurement.internal.X2 x22 = c1758v5.f19700a;
        x22.b().v().b("Activity paused, time", java.lang.Long.valueOf(j9));
        c1758v5.f19718g.a(j9);
        if (x22.B().R()) {
            c1758v5.f19717f.b(j9);
        }
    }

    static /* bridge */ /* synthetic */ void r(com.google.android.gms.measurement.internal.C1758v5 c1758v5, long j9) {
        c1758v5.h();
        c1758v5.u();
        com.google.android.gms.measurement.internal.X2 x22 = c1758v5.f19700a;
        x22.b().v().b("Activity resumed, time", java.lang.Long.valueOf(j9));
        if (x22.B().P(null, com.google.android.gms.measurement.internal.AbstractC1658h2.f19341b1)) {
            if (x22.B().R() || c1758v5.f19715d) {
                c1758v5.f19717f.c(j9);
            }
        } else if (x22.B().R() || x22.H().f18895u.b()) {
            c1758v5.f19717f.c(j9);
        }
        c1758v5.f19718g.b();
        com.google.android.gms.measurement.internal.C1751u5 c1751u5 = c1758v5.f19716e;
        com.google.android.gms.measurement.internal.C1758v5 c1758v52 = c1751u5.f19702a;
        c1758v52.h();
        if (c1758v52.f19700a.o()) {
            c1751u5.b(c1758v52.f19700a.d().a(), false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u() {
        h();
        if (this.f19714c == null) {
            this.f19714c = new com.google.android.gms.internal.measurement.HandlerC1439u0(android.os.Looper.getMainLooper());
        }
    }

    @Override // com.google.android.gms.measurement.internal.Z1
    protected final boolean n() {
        return false;
    }

    final void s(boolean z9) {
        h();
        this.f19715d = z9;
    }

    final boolean t() {
        h();
        return this.f19715d;
    }
}
