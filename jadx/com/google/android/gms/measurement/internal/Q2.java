package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.C0933d0;
import com.google.android.gms.internal.measurement.C0953f2;
import com.google.android.gms.internal.measurement.C0962g2;
import com.google.android.gms.internal.measurement.C0980i2;
import com.google.android.gms.internal.measurement.C0983i5;
import com.google.android.gms.internal.measurement.C0989j2;
import com.google.android.gms.internal.measurement.C1007l2;
import com.google.android.gms.internal.measurement.C1016m2;
import com.google.android.gms.internal.measurement.C1053q5;
import com.google.android.gms.internal.measurement.C1074t3;
import com.google.android.gms.internal.measurement.C1081u2;
import com.google.android.gms.internal.measurement.C1090v3;
import com.google.android.gms.internal.measurement.H7;
import com.google.android.gms.internal.measurement.I7;
import com.google.android.gms.internal.measurement.InterfaceC1003k7;
import com.google.android.gms.measurement.internal.Q2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.Callable;
import y.C2504a;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class Q2 extends I5 implements InterfaceC1309j {

    /* renamed from: d, reason: collision with root package name */
    private final Map f15893d;

    /* renamed from: e, reason: collision with root package name */
    final Map f15894e;

    /* renamed from: f, reason: collision with root package name */
    final Map f15895f;

    /* renamed from: g, reason: collision with root package name */
    final Map f15896g;

    /* renamed from: h, reason: collision with root package name */
    private final Map f15897h;

    /* renamed from: i, reason: collision with root package name */
    private final Map f15898i;

    /* renamed from: j, reason: collision with root package name */
    final y.h f15899j;

    /* renamed from: k, reason: collision with root package name */
    final InterfaceC1003k7 f15900k;

    /* renamed from: l, reason: collision with root package name */
    private final Map f15901l;

    /* renamed from: m, reason: collision with root package name */
    private final Map f15902m;

    /* renamed from: n, reason: collision with root package name */
    private final Map f15903n;

    Q2(W5 w5) {
        super(w5);
        this.f15893d = new C2504a();
        this.f15894e = new C2504a();
        this.f15895f = new C2504a();
        this.f15896g = new C2504a();
        this.f15897h = new C2504a();
        this.f15901l = new C2504a();
        this.f15902m = new C2504a();
        this.f15903n = new C2504a();
        this.f15898i = new C2504a();
        this.f15899j = new N2(this, 20);
        this.f15900k = new O2(this);
    }

    static /* bridge */ /* synthetic */ C0933d0 A(Q2 q22, String str) {
        q22.i();
        AbstractC2546k.f(str);
        C1337n C02 = q22.f15773b.E0().C0(str);
        if (C02 == null) {
            return null;
        }
        q22.f16617a.b().v().b("Populate EES config from database on cache miss. appId", str);
        q22.v(str, q22.s(str, C02.f16437a));
        return (C0933d0) q22.f15899j.h().get(str);
    }

    private final C1016m2 s(String str, byte[] bArr) {
        if (bArr == null) {
            return C1016m2.M();
        }
        try {
            C1016m2 c1016m2 = (C1016m2) ((C1007l2) b6.M(C1016m2.K(), bArr)).t();
            this.f16617a.b().v().c("Parsed config. version, gmp_app_id", c1016m2.a0() ? Long.valueOf(c1016m2.H()) : null, c1016m2.Y() ? c1016m2.O() : null);
            return c1016m2;
        } catch (C0983i5 e5) {
            this.f16617a.b().w().c("Unable to merge remote config. appId", C1381t2.z(str), e5);
            return C1016m2.M();
        } catch (RuntimeException e6) {
            this.f16617a.b().w().c("Unable to merge remote config. appId", C1381t2.z(str), e6);
            return C1016m2.M();
        }
    }

    private final void t(String str, C1007l2 c1007l2) {
        HashSet hashSet = new HashSet();
        C2504a c2504a = new C2504a();
        C2504a c2504a2 = new C2504a();
        C2504a c2504a3 = new C2504a();
        Iterator it = c1007l2.H().iterator();
        while (it.hasNext()) {
            hashSet.add(((C0980i2) it.next()).G());
        }
        for (int i5 = 0; i5 < c1007l2.x(); i5++) {
            C0989j2 c0989j2 = (C0989j2) c1007l2.y(i5).l();
            if (c0989j2.A().isEmpty()) {
                this.f16617a.b().w().a("EventConfig contained null event name");
            } else {
                String A5 = c0989j2.A();
                String b5 = r4.J.b(c0989j2.A());
                if (!TextUtils.isEmpty(b5)) {
                    c0989j2.y(b5);
                    c1007l2.D(i5, c0989j2);
                }
                if (c0989j2.F() && c0989j2.B()) {
                    c2504a.put(A5, Boolean.TRUE);
                }
                if (c0989j2.G() && c0989j2.D()) {
                    c2504a2.put(c0989j2.A(), Boolean.TRUE);
                }
                if (c0989j2.H()) {
                    if (c0989j2.x() < 2 || c0989j2.x() > 65535) {
                        this.f16617a.b().w().c("Invalid sampling rate. Event name, sample rate", c0989j2.A(), Integer.valueOf(c0989j2.x()));
                    } else {
                        c2504a3.put(c0989j2.A(), Integer.valueOf(c0989j2.x()));
                    }
                }
            }
        }
        this.f15894e.put(str, hashSet);
        this.f15895f.put(str, c2504a);
        this.f15896g.put(str, c2504a2);
        this.f15898i.put(str, c2504a3);
    }

    private final void u(String str) {
        i();
        h();
        AbstractC2546k.f(str);
        Map map = this.f15897h;
        if (map.get(str) == null) {
            C1337n C02 = this.f15773b.E0().C0(str);
            if (C02 != null) {
                C1007l2 c1007l2 = (C1007l2) s(str, C02.f16437a).l();
                t(str, c1007l2);
                this.f15893d.put(str, w((C1016m2) c1007l2.t()));
                map.put(str, (C1016m2) c1007l2.t());
                v(str, (C1016m2) c1007l2.t());
                this.f15901l.put(str, c1007l2.F());
                this.f15902m.put(str, C02.f16438b);
                this.f15903n.put(str, C02.f16439c);
                return;
            }
            this.f15893d.put(str, null);
            this.f15895f.put(str, null);
            this.f15894e.put(str, null);
            this.f15896g.put(str, null);
            map.put(str, null);
            this.f15901l.put(str, null);
            this.f15902m.put(str, null);
            this.f15903n.put(str, null);
            this.f15898i.put(str, null);
        }
    }

    private final void v(final String str, C1016m2 c1016m2) {
        if (c1016m2.F() == 0) {
            this.f15899j.e(str);
            return;
        }
        X2 x22 = this.f16617a;
        x22.b().v().b("EES programs found", Integer.valueOf(c1016m2.F()));
        C1090v3 c1090v3 = (C1090v3) c1016m2.S().get(0);
        try {
            C0933d0 c0933d0 = new C0933d0();
            c0933d0.d("internal.remoteConfig", new Callable() { // from class: com.google.android.gms.measurement.internal.K2
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return new C1053q5("internal.remoteConfig", new P2(Q2.this, str));
                }
            });
            c0933d0.d("internal.appMetadata", new Callable() { // from class: r4.t
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    final Q2 q22 = Q2.this;
                    final String str2 = str;
                    return new I7("internal.appMetadata", new Callable() { // from class: com.google.android.gms.measurement.internal.M2
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            Q2 q23 = Q2.this;
                            C1371s E02 = q23.f15773b.E0();
                            String str3 = str2;
                            C1347o2 A02 = E02.A0(str3);
                            HashMap hashMap = new HashMap();
                            hashMap.put("platform", "android");
                            hashMap.put("package_name", str3);
                            q23.f16617a.B().B();
                            hashMap.put("gmp_version", 119002L);
                            if (A02 != null) {
                                String f5 = A02.f();
                                if (f5 != null) {
                                    hashMap.put("app_version", f5);
                                }
                                hashMap.put("app_version_int", Long.valueOf(A02.s0()));
                                hashMap.put("dynamite_version", Long.valueOf(A02.C0()));
                            }
                            return hashMap;
                        }
                    });
                }
            });
            c0933d0.d("internal.logger", new Callable() { // from class: com.google.android.gms.measurement.internal.L2
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return new H7(Q2.this.f15900k);
                }
            });
            c0933d0.c(c1090v3);
            this.f15899j.d(str, c0933d0);
            x22.b().v().c("EES program loaded for appId, activities", str, Integer.valueOf(c1090v3.F().F()));
            Iterator it = c1090v3.F().I().iterator();
            while (it.hasNext()) {
                x22.b().v().b("EES program activity", ((C1074t3) it.next()).G());
            }
        } catch (com.google.android.gms.internal.measurement.D0 unused) {
            this.f16617a.b().r().b("Failed to load EES program. appId", str);
        }
    }

    private static final Map w(C1016m2 c1016m2) {
        C2504a c2504a = new C2504a();
        if (c1016m2 != null) {
            for (C1081u2 c1081u2 : c1016m2.T()) {
                c2504a.put(c1081u2.G(), c1081u2.H());
            }
        }
        return c2504a;
    }

    private static final r4.I x(int i5) {
        int i6 = i5 - 1;
        if (i6 == 1) {
            return r4.I.AD_STORAGE;
        }
        if (i6 == 2) {
            return r4.I.ANALYTICS_STORAGE;
        }
        if (i6 == 3) {
            return r4.I.AD_USER_DATA;
        }
        if (i6 != 4) {
            return null;
        }
        return r4.I.AD_PERSONALIZATION;
    }

    static /* bridge */ /* synthetic */ C0933d0 z(Q2 q22, String str) {
        q22.i();
        AbstractC2546k.f(str);
        if (!q22.N(str)) {
            return null;
        }
        Map map = q22.f15897h;
        if (!map.containsKey(str) || map.get(str) == null) {
            q22.u(str);
        } else {
            q22.v(str, (C1016m2) map.get(str));
        }
        return (C0933d0) q22.f15899j.h().get(str);
    }

    final r4.H B(String str, r4.I i5) {
        h();
        u(str);
        C0962g2 D5 = D(str);
        if (D5 == null) {
            return r4.H.UNINITIALIZED;
        }
        for (com.google.android.gms.internal.measurement.W1 w12 : D5.K()) {
            if (x(w12.H()) == i5) {
                int G5 = w12.G() - 1;
                return G5 != 1 ? G5 != 2 ? r4.H.UNINITIALIZED : r4.H.DENIED : r4.H.GRANTED;
            }
        }
        return r4.H.UNINITIALIZED;
    }

    final r4.I C(String str, r4.I i5) {
        h();
        u(str);
        C0962g2 D5 = D(str);
        if (D5 == null) {
            return null;
        }
        for (com.google.android.gms.internal.measurement.Z1 z12 : D5.J()) {
            if (i5 == x(z12.H())) {
                return x(z12.G());
            }
        }
        return null;
    }

    final C0962g2 D(String str) {
        h();
        u(str);
        C1016m2 E5 = E(str);
        if (E5 == null || !E5.X()) {
            return null;
        }
        return E5.I();
    }

    protected final C1016m2 E(String str) {
        i();
        h();
        AbstractC2546k.f(str);
        u(str);
        return (C1016m2) this.f15897h.get(str);
    }

    protected final String F(String str) {
        h();
        return (String) this.f15903n.get(str);
    }

    protected final String G(String str) {
        h();
        return (String) this.f15902m.get(str);
    }

    final String H(String str) {
        h();
        u(str);
        return (String) this.f15901l.get(str);
    }

    final Set J(String str) {
        h();
        u(str);
        return (Set) this.f15894e.get(str);
    }

    final SortedSet K(String str) {
        h();
        u(str);
        TreeSet treeSet = new TreeSet();
        C0962g2 D5 = D(str);
        if (D5 != null) {
            Iterator it = D5.H().iterator();
            while (it.hasNext()) {
                treeSet.add(((C0953f2) it.next()).G());
            }
        }
        return treeSet;
    }

    protected final void L(String str) {
        h();
        this.f15902m.put(str, null);
    }

    final void M(String str) {
        h();
        this.f15897h.remove(str);
    }

    public final boolean N(String str) {
        C1016m2 c1016m2;
        return (TextUtils.isEmpty(str) || (c1016m2 = (C1016m2) this.f15897h.get(str)) == null || c1016m2.F() == 0) ? false : true;
    }

    final boolean O(String str) {
        return "1".equals(e(str, "measurement.upload.blacklist_internal"));
    }

    final boolean P(String str, r4.I i5) {
        h();
        u(str);
        C0962g2 D5 = D(str);
        if (D5 == null) {
            return false;
        }
        Iterator it = D5.I().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            com.google.android.gms.internal.measurement.W1 w12 = (com.google.android.gms.internal.measurement.W1) it.next();
            if (i5 == x(w12.H())) {
                if (w12.G() == 2) {
                    return true;
                }
            }
        }
        return false;
    }

    final boolean Q(String str) {
        h();
        u(str);
        C0962g2 D5 = D(str);
        return D5 == null || !D5.M() || D5.L();
    }

    final boolean R(String str, String str2) {
        Boolean bool;
        h();
        u(str);
        if ("ecommerce_purchase".equals(str2) || "purchase".equals(str2) || "refund".equals(str2)) {
            return true;
        }
        Map map = (Map) this.f15896g.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    final boolean S(String str, String str2) {
        Boolean bool;
        h();
        u(str);
        if (O(str) && f6.h0(str2)) {
            return true;
        }
        if (T(str) && f6.i0(str2)) {
            return true;
        }
        Map map = (Map) this.f15895f.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    final boolean T(String str) {
        return "1".equals(e(str, "measurement.upload.blacklist_public"));
    }

    protected final boolean U(String str, byte[] bArr, String str2, String str3) {
        i();
        h();
        AbstractC2546k.f(str);
        C1007l2 c1007l2 = (C1007l2) s(str, bArr).l();
        t(str, c1007l2);
        v(str, (C1016m2) c1007l2.t());
        this.f15897h.put(str, (C1016m2) c1007l2.t());
        this.f15901l.put(str, c1007l2.F());
        this.f15902m.put(str, str2);
        this.f15903n.put(str, str3);
        this.f15893d.put(str, w((C1016m2) c1007l2.t()));
        this.f15773b.E0().D(str, new ArrayList(c1007l2.G()));
        try {
            c1007l2.A();
            bArr = ((C1016m2) c1007l2.t()).g();
        } catch (RuntimeException e5) {
            this.f16617a.b().w().c("Unable to serialize reduced-size config. Storing full config instead. appId", C1381t2.z(str), e5);
        }
        C1371s E02 = this.f15773b.E0();
        AbstractC2546k.f(str);
        E02.h();
        E02.i();
        ContentValues contentValues = new ContentValues();
        contentValues.put("remote_config", bArr);
        contentValues.put("config_last_modified_time", str2);
        contentValues.put("e_tag", str3);
        try {
            if (E02.y0().update("apps", contentValues, "app_id = ?", new String[]{str}) == 0) {
                E02.f16617a.b().r().b("Failed to update remote config (got 0). appId", C1381t2.z(str));
            }
        } catch (SQLiteException e6) {
            E02.f16617a.b().r().c("Error storing remote config. appId", C1381t2.z(str), e6);
        }
        if (this.f16617a.B().P(null, AbstractC1298h2.f16297o1)) {
            c1007l2.B();
        }
        this.f15897h.put(str, (C1016m2) c1007l2.t());
        return true;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC1309j
    public final String e(String str, String str2) {
        h();
        u(str);
        Map map = (Map) this.f15893d.get(str);
        if (map != null) {
            return (String) map.get(str2);
        }
        return null;
    }

    @Override // com.google.android.gms.measurement.internal.I5
    protected final boolean l() {
        return false;
    }

    final boolean m(String str) {
        h();
        u(str);
        Map map = this.f15894e;
        return map.get(str) != null && ((Set) map.get(str)).contains("app_instance_id");
    }

    final boolean n(String str) {
        h();
        u(str);
        Map map = this.f15894e;
        if (map.get(str) != null) {
            return ((Set) map.get(str)).contains("device_model") || ((Set) map.get(str)).contains("device_info");
        }
        return false;
    }

    final boolean o(String str) {
        h();
        u(str);
        Map map = this.f15894e;
        return map.get(str) != null && ((Set) map.get(str)).contains("enhanced_user_id");
    }

    final boolean p(String str) {
        h();
        u(str);
        Map map = this.f15894e;
        return map.get(str) != null && ((Set) map.get(str)).contains("google_signals");
    }

    final boolean q(String str) {
        h();
        u(str);
        Map map = this.f15894e;
        if (map.get(str) != null) {
            return ((Set) map.get(str)).contains("os_version") || ((Set) map.get(str)).contains("device_info");
        }
        return false;
    }

    final boolean r(String str) {
        h();
        u(str);
        Map map = this.f15894e;
        return map.get(str) != null && ((Set) map.get(str)).contains("user_id");
    }

    final int y(String str, String str2) {
        Integer num;
        h();
        u(str);
        Map map = (Map) this.f15898i.get(str);
        if (map == null || (num = (Integer) map.get(str2)) == null) {
            return 1;
        }
        return num.intValue();
    }
}
