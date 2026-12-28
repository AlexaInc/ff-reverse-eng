package com.google.android.gms.measurement.internal;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import java.lang.reflect.InvocationTargetException;
import z3.AbstractC2546k;

/* renamed from: com.google.android.gms.measurement.internal.k, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1316k extends AbstractC1389u3 {

    /* renamed from: b, reason: collision with root package name */
    private Boolean f16374b;

    /* renamed from: c, reason: collision with root package name */
    private String f16375c;

    /* renamed from: d, reason: collision with root package name */
    private InterfaceC1309j f16376d;

    /* renamed from: e, reason: collision with root package name */
    private Boolean f16377e;

    C1316k(X2 x22) {
        super(x22);
        this.f16376d = new InterfaceC1309j() { // from class: com.google.android.gms.measurement.internal.i
            @Override // com.google.android.gms.measurement.internal.InterfaceC1309j
            public final String e(String str, String str2) {
                return null;
            }
        };
    }

    public static final long n() {
        return ((Long) AbstractC1298h2.f16265e.a(null)).longValue();
    }

    public static final int o() {
        return Math.max(0, ((Integer) AbstractC1298h2.f16280j.a(null)).intValue());
    }

    public static final long p() {
        return ((Integer) AbstractC1298h2.f16286l.a(null)).intValue();
    }

    public static final long q() {
        return ((Long) AbstractC1298h2.f16235R.a(null)).longValue();
    }

    public static final long r() {
        return ((Long) AbstractC1298h2.f16225M.a(null)).longValue();
    }

    private final String s(String str, String str2) {
        try {
            String str3 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, "");
            AbstractC2546k.l(str3);
            return str3;
        } catch (ClassNotFoundException e5) {
            this.f16617a.b().r().b("Could not find SystemProperties class", e5);
            return "";
        } catch (IllegalAccessException e6) {
            this.f16617a.b().r().b("Could not access SystemProperties.get()", e6);
            return "";
        } catch (NoSuchMethodException e7) {
            this.f16617a.b().r().b("Could not find SystemProperties.get() method", e7);
            return "";
        } catch (InvocationTargetException e8) {
            this.f16617a.b().r().b("SystemProperties.get() threw an exception", e8);
            return "";
        }
    }

    public final int A(String str, C1291g2 c1291g2, int i5, int i6) {
        return Math.max(Math.min(z(str, c1291g2), i6), i5);
    }

    public final long B() {
        this.f16617a.a();
        return 119002L;
    }

    public final long C(String str, C1291g2 c1291g2) {
        if (TextUtils.isEmpty(str)) {
            return ((Long) c1291g2.a(null)).longValue();
        }
        String e5 = this.f16376d.e(str, c1291g2.b());
        if (TextUtils.isEmpty(e5)) {
            return ((Long) c1291g2.a(null)).longValue();
        }
        try {
            return ((Long) c1291g2.a(Long.valueOf(Long.parseLong(e5)))).longValue();
        } catch (NumberFormatException unused) {
            return ((Long) c1291g2.a(null)).longValue();
        }
    }

    final Bundle D() {
        try {
            X2 x22 = this.f16617a;
            if (x22.c().getPackageManager() == null) {
                x22.b().r().a("Failed to load metadata: PackageManager is null");
                return null;
            }
            ApplicationInfo c5 = I3.e.a(x22.c()).c(x22.c().getPackageName(), 128);
            if (c5 != null) {
                return c5.metaData;
            }
            x22.b().r().a("Failed to load metadata: ApplicationInfo is null");
            return null;
        } catch (PackageManager.NameNotFoundException e5) {
            this.f16617a.b().r().b("Failed to load metadata: Package name not found", e5);
            return null;
        }
    }

    public final r4.H E(String str, boolean z5) {
        Object obj;
        AbstractC2546k.f(str);
        X2 x22 = this.f16617a;
        Bundle D5 = D();
        if (D5 == null) {
            x22.b().r().a("Failed to load metadata: Metadata bundle is null");
            obj = null;
        } else {
            obj = D5.get(str);
        }
        if (obj == null) {
            return r4.H.UNINITIALIZED;
        }
        if (Boolean.TRUE.equals(obj)) {
            return r4.H.GRANTED;
        }
        if (Boolean.FALSE.equals(obj)) {
            return r4.H.DENIED;
        }
        if (z5 && "eu_consent_policy".equals(obj)) {
            return r4.H.POLICY;
        }
        x22.b().w().b("Invalid manifest metadata for", str);
        return r4.H.UNINITIALIZED;
    }

    final Boolean F(String str) {
        AbstractC2546k.f(str);
        Bundle D5 = D();
        if (D5 == null) {
            this.f16617a.b().r().a("Failed to load metadata: Metadata bundle is null");
            return null;
        }
        if (D5.containsKey(str)) {
            return Boolean.valueOf(D5.getBoolean(str));
        }
        return null;
    }

    public final String G() {
        return s("debug.firebase.analytics.app", "");
    }

    public final String H() {
        return s("debug.deferred.deeplink", "");
    }

    final String I() {
        this.f16617a.a();
        return "FA";
    }

    public final String J(String str, C1291g2 c1291g2) {
        return TextUtils.isEmpty(str) ? (String) c1291g2.a(null) : (String) c1291g2.a(this.f16376d.e(str, c1291g2.b()));
    }

    public final String K() {
        return this.f16375c;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final java.util.List L(java.lang.String r4) {
        /*
            r3 = this;
            java.lang.String r4 = "analytics.safelisted_events"
            z3.AbstractC2546k.f(r4)
            android.os.Bundle r0 = r3.D()
            r1 = 0
            if (r0 != 0) goto L1d
            com.google.android.gms.measurement.internal.X2 r4 = r3.f16617a
            com.google.android.gms.measurement.internal.t2 r4 = r4.b()
            com.google.android.gms.measurement.internal.r2 r4 = r4.r()
            java.lang.String r0 = "Failed to load metadata: Metadata bundle is null"
            r4.a(r0)
        L1b:
            r4 = r1
            goto L2c
        L1d:
            boolean r2 = r0.containsKey(r4)
            if (r2 != 0) goto L24
            goto L1b
        L24:
            int r4 = r0.getInt(r4)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
        L2c:
            if (r4 == 0) goto L58
            com.google.android.gms.measurement.internal.X2 r0 = r3.f16617a     // Catch: android.content.res.Resources.NotFoundException -> L48
            android.content.Context r0 = r0.c()     // Catch: android.content.res.Resources.NotFoundException -> L48
            android.content.res.Resources r0 = r0.getResources()     // Catch: android.content.res.Resources.NotFoundException -> L48
            int r4 = r4.intValue()     // Catch: android.content.res.Resources.NotFoundException -> L48
            java.lang.String[] r4 = r0.getStringArray(r4)     // Catch: android.content.res.Resources.NotFoundException -> L48
            if (r4 != 0) goto L43
            return r1
        L43:
            java.util.List r4 = java.util.Arrays.asList(r4)     // Catch: android.content.res.Resources.NotFoundException -> L48
            return r4
        L48:
            r4 = move-exception
            com.google.android.gms.measurement.internal.X2 r0 = r3.f16617a
            com.google.android.gms.measurement.internal.t2 r0 = r0.b()
            com.google.android.gms.measurement.internal.r2 r0 = r0.r()
            java.lang.String r2 = "Failed to load string array from metadata: resource not found"
            r0.b(r2, r4)
        L58:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C1316k.L(java.lang.String):java.util.List");
    }

    final void M(InterfaceC1309j interfaceC1309j) {
        this.f16376d = interfaceC1309j;
    }

    public final void N(String str) {
        this.f16375c = str;
    }

    public final boolean O() {
        Boolean F5 = F("google_analytics_adid_collection_enabled");
        return F5 == null || F5.booleanValue();
    }

    public final boolean P(String str, C1291g2 c1291g2) {
        if (TextUtils.isEmpty(str)) {
            return ((Boolean) c1291g2.a(null)).booleanValue();
        }
        String e5 = this.f16376d.e(str, c1291g2.b());
        return TextUtils.isEmpty(e5) ? ((Boolean) c1291g2.a(null)).booleanValue() : ((Boolean) c1291g2.a(Boolean.valueOf("1".equals(e5)))).booleanValue();
    }

    public final boolean Q(String str) {
        return "1".equals(this.f16376d.e(str, "gaia_collection_enabled"));
    }

    public final boolean R() {
        Boolean F5 = F("google_analytics_automatic_screen_reporting_enabled");
        return F5 == null || F5.booleanValue();
    }

    public final boolean i() {
        this.f16617a.a();
        Boolean F5 = F("firebase_analytics_collection_deactivated");
        return F5 != null && F5.booleanValue();
    }

    public final boolean j(String str) {
        return "1".equals(this.f16376d.e(str, "measurement.event_sampling_enabled"));
    }

    final boolean k() {
        if (this.f16374b == null) {
            Boolean F5 = F("app_measurement_lite");
            this.f16374b = F5;
            if (F5 == null) {
                this.f16374b = Boolean.FALSE;
            }
        }
        return this.f16374b.booleanValue() || !this.f16617a.s();
    }

    public final boolean l() {
        if (this.f16377e == null) {
            synchronized (this) {
                try {
                    if (this.f16377e == null) {
                        X2 x22 = this.f16617a;
                        ApplicationInfo applicationInfo = x22.c().getApplicationInfo();
                        String a5 = com.google.android.gms.common.util.q.a();
                        if (applicationInfo != null) {
                            String str = applicationInfo.processName;
                            boolean z5 = false;
                            if (str != null && str.equals(a5)) {
                                z5 = true;
                            }
                            this.f16377e = Boolean.valueOf(z5);
                        }
                        if (this.f16377e == null) {
                            this.f16377e = Boolean.TRUE;
                            x22.b().r().a("My process not in the list of running processes");
                        }
                    }
                } finally {
                }
            }
        }
        return this.f16377e.booleanValue();
    }

    public final boolean m() {
        Boolean F5 = F("google_analytics_sgtm_upload_enabled");
        if (F5 == null) {
            return false;
        }
        return F5.booleanValue();
    }

    public final double t(String str, C1291g2 c1291g2) {
        if (TextUtils.isEmpty(str)) {
            return ((Double) c1291g2.a(null)).doubleValue();
        }
        String e5 = this.f16376d.e(str, c1291g2.b());
        if (TextUtils.isEmpty(e5)) {
            return ((Double) c1291g2.a(null)).doubleValue();
        }
        try {
            return ((Double) c1291g2.a(Double.valueOf(Double.parseDouble(e5)))).doubleValue();
        } catch (NumberFormatException unused) {
            return ((Double) c1291g2.a(null)).doubleValue();
        }
    }

    final int u(String str) {
        return A(str, AbstractC1298h2.f16245W, 500, 2000);
    }

    final int v(String str, boolean z5) {
        if (z5) {
            return A(str, AbstractC1298h2.f16275h0, 100, 500);
        }
        return 500;
    }

    final int w(String str, boolean z5) {
        return Math.max(v(str, z5), 256);
    }

    public final int x() {
        return this.f16617a.Q().g0(201500000, true) ? 100 : 25;
    }

    public final int y(String str) {
        return A(str, AbstractC1298h2.f16247X, 25, 100);
    }

    public final int z(String str, C1291g2 c1291g2) {
        if (TextUtils.isEmpty(str)) {
            return ((Integer) c1291g2.a(null)).intValue();
        }
        String e5 = this.f16376d.e(str, c1291g2.b());
        if (TextUtils.isEmpty(e5)) {
            return ((Integer) c1291g2.a(null)).intValue();
        }
        try {
            return ((Integer) c1291g2.a(Integer.valueOf(Integer.parseInt(e5)))).intValue();
        } catch (NumberFormatException unused) {
            return ((Integer) c1291g2.a(null)).intValue();
        }
    }
}
