package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzff {

    /* renamed from: j, reason: collision with root package name */
    private static volatile com.google.android.gms.internal.measurement.zzff f18045j;

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f18046a;

    /* renamed from: b, reason: collision with root package name */
    protected final com.google.android.gms.common.util.e f18047b;

    /* renamed from: c, reason: collision with root package name */
    protected final java.util.concurrent.ExecutorService f18048c;

    /* renamed from: d, reason: collision with root package name */
    private final q4.C3144a f18049d;

    /* renamed from: e, reason: collision with root package name */
    private final java.util.List f18050e;

    /* renamed from: f, reason: collision with root package name */
    private int f18051f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f18052g;

    /* renamed from: h, reason: collision with root package name */
    private final java.lang.String f18053h;

    /* renamed from: i, reason: collision with root package name */
    private volatile com.google.android.gms.internal.measurement.InterfaceC1471y0 f18054i;

    protected zzff(android.content.Context context, java.lang.String str, java.lang.String str2, java.lang.String str3, android.os.Bundle bundle) {
        if (str == null || !t(str2, str3)) {
            this.f18046a = "FA";
        } else {
            this.f18046a = str;
        }
        this.f18047b = com.google.android.gms.common.util.h.d();
        com.google.android.gms.internal.measurement.AbstractC1431t0.a();
        java.util.concurrent.ThreadPoolExecutor threadPoolExecutor = new java.util.concurrent.ThreadPoolExecutor(1, 1, 60L, java.util.concurrent.TimeUnit.SECONDS, new java.util.concurrent.LinkedBlockingQueue(), new com.google.android.gms.internal.measurement.ThreadFactoryC1348j1(this));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f18048c = java.util.concurrent.Executors.unconfigurableExecutorService(threadPoolExecutor);
        this.f18049d = new q4.C3144a(this);
        this.f18050e = new java.util.ArrayList();
        try {
            if (r4.b0.b(context, "google_app_id", r4.AbstractC3194v.a(context)) != null && !p()) {
                this.f18053h = null;
                this.f18052g = true;
                android.util.Log.w(this.f18046a, "Disabling data collection. Found google_app_id in strings.xml but Google Analytics for Firebase is missing. Remove this value or add Google Analytics for Firebase to resume data collection.");
                return;
            }
        } catch (java.lang.IllegalStateException unused) {
        }
        if (t(str2, str3)) {
            this.f18053h = str2;
        } else {
            this.f18053h = "fa";
            if (str2 == null || str3 == null) {
                if ((str3 == null) ^ (str2 == null)) {
                    android.util.Log.w(this.f18046a, "Specified origin or custom app id is null. Both parameters will be ignored.");
                }
            } else {
                android.util.Log.v(this.f18046a, "Deferring to Google Analytics for Firebase for event data collection. https://firebase.google.com/docs/analytics");
            }
        }
        s(new com.google.android.gms.internal.measurement.W0(this, str2, str3, context, bundle));
        android.app.Application application = (android.app.Application) context.getApplicationContext();
        if (application == null) {
            android.util.Log.w(this.f18046a, "Unable to register lifecycle notifications. Application null.");
        } else {
            application.registerActivityLifecycleCallbacks(new com.google.android.gms.internal.measurement.C1(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q(java.lang.Exception exc, boolean z9, boolean z10) {
        com.google.android.gms.internal.measurement.zzff zzffVar;
        java.lang.Exception exc2;
        this.f18052g |= z9;
        if (z9) {
            android.util.Log.w(this.f18046a, "Data collection startup failed. No data will be collected.", exc);
            return;
        }
        if (z10) {
            zzffVar = this;
            exc2 = exc;
            zzffVar.a(5, "Error with data collection. Data lost.", exc2, null, null);
        } else {
            zzffVar = this;
            exc2 = exc;
        }
        android.util.Log.w(zzffVar.f18046a, "Error with data collection. Data lost.", exc2);
    }

    private final void r(java.lang.String str, java.lang.String str2, android.os.Bundle bundle, boolean z9, boolean z10, java.lang.Long l9) {
        s(new com.google.android.gms.internal.measurement.C1416r1(this, l9, str, str2, bundle, z9, z10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s(com.google.android.gms.internal.measurement.AbstractRunnableC1424s1 abstractRunnableC1424s1) {
        this.f18048c.execute(abstractRunnableC1424s1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean t(java.lang.String str, java.lang.String str2) {
        return (str2 == null || str == null || p()) ? false : true;
    }

    public static com.google.android.gms.internal.measurement.zzff z(android.content.Context context, java.lang.String str, java.lang.String str2, java.lang.String str3, android.os.Bundle bundle) {
        z3.AbstractC3519k.l(context);
        if (f18045j == null) {
            synchronized (com.google.android.gms.internal.measurement.zzff.class) {
                try {
                    if (f18045j == null) {
                        f18045j = new com.google.android.gms.internal.measurement.zzff(context, str, str2, str3, bundle);
                    }
                } finally {
                }
            }
        }
        return f18045j;
    }

    public final java.lang.Long A() {
        com.google.android.gms.internal.measurement.BinderC1447v0 binderC1447v0 = new com.google.android.gms.internal.measurement.BinderC1447v0();
        s(new com.google.android.gms.internal.measurement.C1384n1(this, binderC1447v0));
        return binderC1447v0.k(120000L);
    }

    public final java.lang.String C() {
        com.google.android.gms.internal.measurement.BinderC1447v0 binderC1447v0 = new com.google.android.gms.internal.measurement.BinderC1447v0();
        s(new com.google.android.gms.internal.measurement.C1375m1(this, binderC1447v0));
        return binderC1447v0.M1(120000L);
    }

    public final java.lang.String D() {
        com.google.android.gms.internal.measurement.BinderC1447v0 binderC1447v0 = new com.google.android.gms.internal.measurement.BinderC1447v0();
        s(new com.google.android.gms.internal.measurement.C1303e1(this, binderC1447v0));
        return binderC1447v0.M1(50L);
    }

    public final java.lang.String E() {
        com.google.android.gms.internal.measurement.BinderC1447v0 binderC1447v0 = new com.google.android.gms.internal.measurement.BinderC1447v0();
        s(new com.google.android.gms.internal.measurement.C1330h1(this, binderC1447v0));
        return binderC1447v0.M1(500L);
    }

    public final java.lang.String F() {
        com.google.android.gms.internal.measurement.BinderC1447v0 binderC1447v0 = new com.google.android.gms.internal.measurement.BinderC1447v0();
        s(new com.google.android.gms.internal.measurement.C1321g1(this, binderC1447v0));
        return binderC1447v0.M1(500L);
    }

    public final java.lang.String G() {
        com.google.android.gms.internal.measurement.BinderC1447v0 binderC1447v0 = new com.google.android.gms.internal.measurement.BinderC1447v0();
        s(new com.google.android.gms.internal.measurement.C1294d1(this, binderC1447v0));
        return binderC1447v0.M1(500L);
    }

    public final java.util.List H(java.lang.String str, java.lang.String str2) {
        com.google.android.gms.internal.measurement.BinderC1447v0 binderC1447v0 = new com.google.android.gms.internal.measurement.BinderC1447v0();
        s(new com.google.android.gms.internal.measurement.Q0(this, str, str2, binderC1447v0));
        java.util.List list = (java.util.List) com.google.android.gms.internal.measurement.BinderC1447v0.N1(binderC1447v0.g(5000L), java.util.List.class);
        return list == null ? java.util.Collections.EMPTY_LIST : list;
    }

    public final java.util.Map I(java.lang.String str, java.lang.String str2, boolean z9) {
        com.google.android.gms.internal.measurement.BinderC1447v0 binderC1447v0 = new com.google.android.gms.internal.measurement.BinderC1447v0();
        s(new com.google.android.gms.internal.measurement.C1339i1(this, str, str2, z9, binderC1447v0));
        android.os.Bundle g9 = binderC1447v0.g(5000L);
        if (g9 == null || g9.size() == 0) {
            return java.util.Collections.EMPTY_MAP;
        }
        java.util.HashMap hashMap = new java.util.HashMap(g9.size());
        for (java.lang.String str3 : g9.keySet()) {
            java.lang.Object obj = g9.get(str3);
            if ((obj instanceof java.lang.Double) || (obj instanceof java.lang.Long) || (obj instanceof java.lang.String)) {
                hashMap.put(str3, obj);
            }
        }
        return hashMap;
    }

    public final void M(java.lang.String str) {
        s(new com.google.android.gms.internal.measurement.Y0(this, str));
    }

    public final void N(java.lang.String str, java.lang.String str2, android.os.Bundle bundle) {
        s(new com.google.android.gms.internal.measurement.P0(this, str, str2, bundle));
    }

    public final void O(java.lang.String str) {
        s(new com.google.android.gms.internal.measurement.Z0(this, str));
    }

    public final void P(java.lang.String str, android.os.Bundle bundle) {
        r(null, str, bundle, false, true, null);
    }

    public final void Q(java.lang.String str, java.lang.String str2, android.os.Bundle bundle) {
        r(str, str2, bundle, true, true, null);
    }

    public final void a(int i9, java.lang.String str, java.lang.Object obj, java.lang.Object obj2, java.lang.Object obj3) {
        s(new com.google.android.gms.internal.measurement.C1357k1(this, false, 5, str, obj, null, null));
    }

    public final void b(r4.N n9) {
        z3.AbstractC3519k.l(n9);
        java.util.List list = this.f18050e;
        synchronized (list) {
            for (int i9 = 0; i9 < list.size(); i9++) {
                try {
                    if (n9.equals(((android.util.Pair) list.get(i9)).first)) {
                        android.util.Log.w(this.f18046a, "OnEventListener already registered.");
                        return;
                    }
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
            com.google.android.gms.internal.measurement.BinderC1432t1 binderC1432t1 = new com.google.android.gms.internal.measurement.BinderC1432t1(n9);
            list.add(new android.util.Pair(n9, binderC1432t1));
            if (this.f18054i != null) {
                try {
                    this.f18054i.registerOnMeasurementEventListener(binderC1432t1);
                    return;
                } catch (android.os.BadParcelableException | android.os.NetworkOnMainThreadException | android.os.RemoteException | java.lang.IllegalArgumentException | java.lang.IllegalStateException | java.lang.NullPointerException | java.lang.SecurityException | java.lang.UnsupportedOperationException unused) {
                    android.util.Log.w(this.f18046a, "Failed to register event listener on calling thread. Trying again on the dynamite thread.");
                }
            }
            s(new com.google.android.gms.internal.measurement.C1409q1(this, binderC1432t1));
        }
    }

    public final void c() {
        s(new com.google.android.gms.internal.measurement.V0(this));
    }

    public final void d(java.lang.Runnable runnable) {
        s(new com.google.android.gms.internal.measurement.C1276b1(this, runnable));
    }

    public final void e(android.os.Bundle bundle) {
        s(new com.google.android.gms.internal.measurement.O0(this, bundle));
    }

    public final void f(android.os.Bundle bundle) {
        s(new com.google.android.gms.internal.measurement.U0(this, bundle));
    }

    public final void g(com.google.android.gms.internal.measurement.zzdj zzdjVar, java.lang.String str, java.lang.String str2) {
        s(new com.google.android.gms.internal.measurement.S0(this, zzdjVar, str, str2));
    }

    public final void h(boolean z9) {
        s(new com.google.android.gms.internal.measurement.C1393o1(this, z9));
    }

    public final void i(android.os.Bundle bundle) {
        s(new com.google.android.gms.internal.measurement.C1401p1(this, bundle));
    }

    public final void j(java.lang.Boolean bool) {
        s(new com.google.android.gms.internal.measurement.T0(this, bool));
    }

    public final void k(long j9) {
        s(new com.google.android.gms.internal.measurement.X0(this, j9));
    }

    public final void l(java.lang.String str) {
        s(new com.google.android.gms.internal.measurement.R0(this, str));
    }

    public final void m(java.lang.String str, java.lang.String str2, java.lang.Object obj, boolean z9) {
        s(new com.google.android.gms.internal.measurement.N0(this, str, str2, obj, z9));
    }

    protected final boolean p() {
        try {
            java.lang.Class.forName("com.google.firebase.analytics.FirebaseAnalytics", false, com.google.android.gms.internal.measurement.zzff.class.getClassLoader());
            return true;
        } catch (java.lang.ClassNotFoundException unused) {
            return false;
        }
    }

    public final int u(java.lang.String str) {
        com.google.android.gms.internal.measurement.BinderC1447v0 binderC1447v0 = new com.google.android.gms.internal.measurement.BinderC1447v0();
        s(new com.google.android.gms.internal.measurement.C1366l1(this, str, binderC1447v0));
        java.lang.Integer num = (java.lang.Integer) com.google.android.gms.internal.measurement.BinderC1447v0.N1(binderC1447v0.g(10000L), java.lang.Integer.class);
        if (num == null) {
            return 25;
        }
        return num.intValue();
    }

    public final long v() {
        com.google.android.gms.internal.measurement.BinderC1447v0 binderC1447v0 = new com.google.android.gms.internal.measurement.BinderC1447v0();
        s(new com.google.android.gms.internal.measurement.C1312f1(this, binderC1447v0));
        java.lang.Long k9 = binderC1447v0.k(500L);
        if (k9 != null) {
            return k9.longValue();
        }
        long nextLong = new java.util.Random(java.lang.System.nanoTime() ^ this.f18047b.a()).nextLong();
        int i9 = this.f18051f + 1;
        this.f18051f = i9;
        return nextLong + i9;
    }

    public final q4.C3144a w() {
        return this.f18049d;
    }

    protected final com.google.android.gms.internal.measurement.InterfaceC1471y0 y(android.content.Context context, boolean z9) {
        try {
            return com.google.android.gms.internal.measurement.AbstractBinderC1463x0.asInterface(com.google.android.gms.dynamite.DynamiteModule.d(context, com.google.android.gms.dynamite.DynamiteModule.f16285e, com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor.MODULE_ID).c("com.google.android.gms.measurement.internal.AppMeasurementDynamiteService"));
        } catch (com.google.android.gms.dynamite.DynamiteModule.a e9) {
            q(e9, true, false);
            return null;
        }
    }
}
