package com.google.android.gms.measurement.internal;

/* renamed from: com.google.android.gms.measurement.internal.w0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1760w0 extends com.google.android.gms.measurement.internal.AbstractC1775y1 {

    /* renamed from: b, reason: collision with root package name */
    private final java.util.Map f19722b;

    /* renamed from: c, reason: collision with root package name */
    private final java.util.Map f19723c;

    /* renamed from: d, reason: collision with root package name */
    private long f19724d;

    public C1760w0(com.google.android.gms.measurement.internal.X2 x22) {
        super(x22);
        this.f19723c = new y.C3465a();
        this.f19722b = new y.C3465a();
    }

    static /* synthetic */ void i(com.google.android.gms.measurement.internal.C1760w0 c1760w0, java.lang.String str, long j9) {
        c1760w0.h();
        z3.AbstractC3519k.f(str);
        java.util.Map map = c1760w0.f19723c;
        if (map.isEmpty()) {
            c1760w0.f19724d = j9;
        }
        java.lang.Integer num = (java.lang.Integer) map.get(str);
        if (num != null) {
            map.put(str, java.lang.Integer.valueOf(num.intValue() + 1));
        } else if (map.size() >= 100) {
            c1760w0.f19700a.b().w().a("Too many ads visible");
        } else {
            map.put(str, 1);
            c1760w0.f19722b.put(str, java.lang.Long.valueOf(j9));
        }
    }

    static /* synthetic */ void j(com.google.android.gms.measurement.internal.C1760w0 c1760w0, java.lang.String str, long j9) {
        c1760w0.h();
        z3.AbstractC3519k.f(str);
        java.util.Map map = c1760w0.f19723c;
        java.lang.Integer num = (java.lang.Integer) map.get(str);
        if (num == null) {
            c1760w0.f19700a.b().r().b("Call to endAdUnitExposure for unknown ad unit id", str);
            return;
        }
        com.google.android.gms.measurement.internal.C1757v4 t9 = c1760w0.f19700a.N().t(false);
        int intValue = num.intValue() - 1;
        if (intValue != 0) {
            map.put(str, java.lang.Integer.valueOf(intValue));
            return;
        }
        map.remove(str);
        java.util.Map map2 = c1760w0.f19722b;
        java.lang.Long l9 = (java.lang.Long) map2.get(str);
        if (l9 == null) {
            c1760w0.f19700a.b().r().a("First ad unit exposure time was never set");
        } else {
            long longValue = j9 - l9.longValue();
            map2.remove(str);
            c1760w0.p(str, longValue, t9);
        }
        if (map.isEmpty()) {
            long j10 = c1760w0.f19724d;
            if (j10 == 0) {
                c1760w0.f19700a.b().r().a("First ad exposure time was never set");
            } else {
                c1760w0.o(j9 - j10, t9);
                c1760w0.f19724d = 0L;
            }
        }
    }

    private final void o(long j9, com.google.android.gms.measurement.internal.C1757v4 c1757v4) {
        if (c1757v4 == null) {
            this.f19700a.b().v().a("Not logging ad exposure. No active activity");
            return;
        }
        if (j9 < 1000) {
            this.f19700a.b().v().b("Not logging ad exposure. Less than 1000 ms. exposure", java.lang.Long.valueOf(j9));
            return;
        }
        android.os.Bundle bundle = new android.os.Bundle();
        bundle.putLong("_xt", j9);
        com.google.android.gms.measurement.internal.f6.B(c1757v4, bundle, true);
        this.f19700a.K().F("am", "_xa", bundle);
    }

    private final void p(java.lang.String str, long j9, com.google.android.gms.measurement.internal.C1757v4 c1757v4) {
        if (c1757v4 == null) {
            this.f19700a.b().v().a("Not logging ad unit exposure. No active activity");
            return;
        }
        if (j9 < 1000) {
            this.f19700a.b().v().b("Not logging ad unit exposure. Less than 1000 ms. exposure", java.lang.Long.valueOf(j9));
            return;
        }
        android.os.Bundle bundle = new android.os.Bundle();
        bundle.putString("_ai", str);
        bundle.putLong("_xt", j9);
        com.google.android.gms.measurement.internal.f6.B(c1757v4, bundle, true);
        this.f19700a.K().F("am", "_xu", bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q(long j9) {
        java.util.Map map = this.f19722b;
        java.util.Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            map.put((java.lang.String) it.next(), java.lang.Long.valueOf(j9));
        }
        if (map.isEmpty()) {
            return;
        }
        this.f19724d = j9;
    }

    public final void l(java.lang.String str, long j9) {
        if (str == null || str.length() == 0) {
            this.f19700a.b().r().a("Ad unit id must be a non-empty string");
        } else {
            this.f19700a.f().A(new com.google.android.gms.measurement.internal.RunnableC1606a(this, str, j9));
        }
    }

    public final void m(java.lang.String str, long j9) {
        if (str == null || str.length() == 0) {
            this.f19700a.b().r().a("Ad unit id must be a non-empty string");
        } else {
            this.f19700a.f().A(new com.google.android.gms.measurement.internal.RunnableC1759w(this, str, j9));
        }
    }

    public final void n(long j9) {
        com.google.android.gms.measurement.internal.C1757v4 t9 = this.f19700a.N().t(false);
        java.util.Map map = this.f19722b;
        for (java.lang.String str : map.keySet()) {
            p(str, j9 - ((java.lang.Long) map.get(str)).longValue(), t9);
        }
        if (!map.isEmpty()) {
            o(j9 - this.f19724d, t9);
        }
        q(j9);
    }
}
