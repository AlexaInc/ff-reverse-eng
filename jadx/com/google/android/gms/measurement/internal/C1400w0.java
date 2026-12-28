package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.Iterator;
import java.util.Map;
import y.C2504a;
import z3.AbstractC2546k;

/* renamed from: com.google.android.gms.measurement.internal.w0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1400w0 extends AbstractC1415y1 {

    /* renamed from: b, reason: collision with root package name */
    private final Map f16639b;

    /* renamed from: c, reason: collision with root package name */
    private final Map f16640c;

    /* renamed from: d, reason: collision with root package name */
    private long f16641d;

    public C1400w0(X2 x22) {
        super(x22);
        this.f16640c = new C2504a();
        this.f16639b = new C2504a();
    }

    static /* synthetic */ void i(C1400w0 c1400w0, String str, long j5) {
        c1400w0.h();
        AbstractC2546k.f(str);
        Map map = c1400w0.f16640c;
        if (map.isEmpty()) {
            c1400w0.f16641d = j5;
        }
        Integer num = (Integer) map.get(str);
        if (num != null) {
            map.put(str, Integer.valueOf(num.intValue() + 1));
        } else if (map.size() >= 100) {
            c1400w0.f16617a.b().w().a("Too many ads visible");
        } else {
            map.put(str, 1);
            c1400w0.f16639b.put(str, Long.valueOf(j5));
        }
    }

    static /* synthetic */ void j(C1400w0 c1400w0, String str, long j5) {
        c1400w0.h();
        AbstractC2546k.f(str);
        Map map = c1400w0.f16640c;
        Integer num = (Integer) map.get(str);
        if (num == null) {
            c1400w0.f16617a.b().r().b("Call to endAdUnitExposure for unknown ad unit id", str);
            return;
        }
        C1397v4 t5 = c1400w0.f16617a.N().t(false);
        int intValue = num.intValue() - 1;
        if (intValue != 0) {
            map.put(str, Integer.valueOf(intValue));
            return;
        }
        map.remove(str);
        Map map2 = c1400w0.f16639b;
        Long l5 = (Long) map2.get(str);
        if (l5 == null) {
            c1400w0.f16617a.b().r().a("First ad unit exposure time was never set");
        } else {
            long longValue = j5 - l5.longValue();
            map2.remove(str);
            c1400w0.p(str, longValue, t5);
        }
        if (map.isEmpty()) {
            long j6 = c1400w0.f16641d;
            if (j6 == 0) {
                c1400w0.f16617a.b().r().a("First ad exposure time was never set");
            } else {
                c1400w0.o(j5 - j6, t5);
                c1400w0.f16641d = 0L;
            }
        }
    }

    private final void o(long j5, C1397v4 c1397v4) {
        if (c1397v4 == null) {
            this.f16617a.b().v().a("Not logging ad exposure. No active activity");
            return;
        }
        if (j5 < 1000) {
            this.f16617a.b().v().b("Not logging ad exposure. Less than 1000 ms. exposure", Long.valueOf(j5));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("_xt", j5);
        f6.B(c1397v4, bundle, true);
        this.f16617a.K().F("am", "_xa", bundle);
    }

    private final void p(String str, long j5, C1397v4 c1397v4) {
        if (c1397v4 == null) {
            this.f16617a.b().v().a("Not logging ad unit exposure. No active activity");
            return;
        }
        if (j5 < 1000) {
            this.f16617a.b().v().b("Not logging ad unit exposure. Less than 1000 ms. exposure", Long.valueOf(j5));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("_ai", str);
        bundle.putLong("_xt", j5);
        f6.B(c1397v4, bundle, true);
        this.f16617a.K().F("am", "_xu", bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q(long j5) {
        Map map = this.f16639b;
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            map.put((String) it.next(), Long.valueOf(j5));
        }
        if (map.isEmpty()) {
            return;
        }
        this.f16641d = j5;
    }

    public final void l(String str, long j5) {
        if (str == null || str.length() == 0) {
            this.f16617a.b().r().a("Ad unit id must be a non-empty string");
        } else {
            this.f16617a.f().A(new RunnableC1246a(this, str, j5));
        }
    }

    public final void m(String str, long j5) {
        if (str == null || str.length() == 0) {
            this.f16617a.b().r().a("Ad unit id must be a non-empty string");
        } else {
            this.f16617a.f().A(new RunnableC1399w(this, str, j5));
        }
    }

    public final void n(long j5) {
        C1397v4 t5 = this.f16617a.N().t(false);
        Map map = this.f16639b;
        for (String str : map.keySet()) {
            p(str, j5 - ((Long) map.get(str)).longValue(), t5);
        }
        if (!map.isEmpty()) {
            o(j5 - this.f16641d, t5);
        }
        q(j5);
    }
}
