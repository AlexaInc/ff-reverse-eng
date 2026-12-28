package com.facebook;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class e {

    /* renamed from: d, reason: collision with root package name */
    private static java.util.concurrent.Executor f14198d;

    /* renamed from: e, reason: collision with root package name */
    private static volatile java.lang.String f14199e;

    /* renamed from: f, reason: collision with root package name */
    private static volatile java.lang.String f14200f;

    /* renamed from: g, reason: collision with root package name */
    private static volatile java.lang.String f14201g;

    /* renamed from: h, reason: collision with root package name */
    private static volatile java.lang.Boolean f14202h;

    /* renamed from: j, reason: collision with root package name */
    private static volatile boolean f14204j;

    /* renamed from: k, reason: collision with root package name */
    private static boolean f14205k;

    /* renamed from: l, reason: collision with root package name */
    private static n2.C2980G f14206l;

    /* renamed from: m, reason: collision with root package name */
    private static android.content.Context f14207m;

    /* renamed from: q, reason: collision with root package name */
    public static boolean f14211q;

    /* renamed from: r, reason: collision with root package name */
    public static boolean f14212r;

    /* renamed from: s, reason: collision with root package name */
    public static boolean f14213s;

    /* renamed from: x, reason: collision with root package name */
    private static boolean f14218x;

    /* renamed from: a, reason: collision with root package name */
    public static final com.facebook.e f14195a = new com.facebook.e();

    /* renamed from: b, reason: collision with root package name */
    private static final java.lang.String f14196b = com.facebook.e.class.getCanonicalName();

    /* renamed from: c, reason: collision with root package name */
    private static final java.util.HashSet f14197c = kotlin.collections.L.f(R1.B.f3735f);

    /* renamed from: i, reason: collision with root package name */
    private static java.util.concurrent.atomic.AtomicLong f14203i = new java.util.concurrent.atomic.AtomicLong(65536);

    /* renamed from: n, reason: collision with root package name */
    private static int f14208n = 64206;

    /* renamed from: o, reason: collision with root package name */
    private static final java.util.concurrent.locks.ReentrantLock f14209o = new java.util.concurrent.locks.ReentrantLock();

    /* renamed from: p, reason: collision with root package name */
    private static java.lang.String f14210p = n2.C2987N.a();

    /* renamed from: t, reason: collision with root package name */
    private static final java.util.concurrent.atomic.AtomicBoolean f14214t = new java.util.concurrent.atomic.AtomicBoolean(false);

    /* renamed from: u, reason: collision with root package name */
    private static volatile java.lang.String f14215u = "instagram.com";

    /* renamed from: v, reason: collision with root package name */
    private static volatile java.lang.String f14216v = "facebook.com";

    /* renamed from: w, reason: collision with root package name */
    private static com.facebook.e.a f14217w = new com.facebook.e.a() { // from class: R1.m
        @Override // com.facebook.e.a
        public final com.facebook.GraphRequest a(com.facebook.AccessToken accessToken, java.lang.String str, org.json.JSONObject jSONObject, com.facebook.GraphRequest.b bVar) {
            com.facebook.GraphRequest C9;
            C9 = com.facebook.e.C(accessToken, str, jSONObject, bVar);
            return C9;
        }
    };

    public interface a {
        com.facebook.GraphRequest a(com.facebook.AccessToken accessToken, java.lang.String str, org.json.JSONObject jSONObject, com.facebook.GraphRequest.b bVar);
    }

    public interface b {
        void a();
    }

    private e() {
    }

    public static final long A() {
        n2.X.o();
        return f14203i.get();
    }

    public static final java.lang.String B() {
        return "16.2.0";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.facebook.GraphRequest C(com.facebook.AccessToken accessToken, java.lang.String str, org.json.JSONObject jSONObject, com.facebook.GraphRequest.b bVar) {
        return com.facebook.GraphRequest.f14128n.A(accessToken, str, jSONObject, bVar);
    }

    public static final boolean D() {
        return f14204j;
    }

    public static final synchronized boolean E() {
        boolean z9;
        synchronized (com.facebook.e.class) {
            z9 = f14218x;
        }
        return z9;
    }

    public static final boolean F() {
        return f14214t.get();
    }

    public static final boolean G() {
        return f14205k;
    }

    public static final boolean H(R1.B behavior) {
        boolean z9;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(behavior, "behavior");
        java.util.HashSet hashSet = f14197c;
        synchronized (hashSet) {
            if (D()) {
                z9 = hashSet.contains(behavior);
            }
        }
        return z9;
    }

    public static final void I(android.content.Context context) {
        if (context == null) {
            return;
        }
        try {
            android.content.pm.ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            kotlin.jvm.internal.Intrinsics.c(applicationInfo);
            if (applicationInfo.metaData == null) {
                return;
            }
            if (f14199e == null) {
                java.lang.Object obj = applicationInfo.metaData.get("com.facebook.sdk.ApplicationId");
                if (obj instanceof java.lang.String) {
                    java.lang.String str = (java.lang.String) obj;
                    java.util.Locale ROOT = java.util.Locale.ROOT;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                    java.lang.String lowerCase = str.toLowerCase(ROOT);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                    if (kotlin.text.StringsKt.J(lowerCase, "fb", false, 2, null)) {
                        java.lang.String substring = str.substring(2);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String).substring(startIndex)");
                        f14199e = substring;
                    } else {
                        f14199e = str;
                    }
                } else if (obj instanceof java.lang.Number) {
                    throw new R1.j("App Ids cannot be directly placed in the manifest.They must be prefixed by 'fb' or be placed in the string resource file.");
                }
            }
            if (f14200f == null) {
                f14200f = applicationInfo.metaData.getString("com.facebook.sdk.ApplicationName");
            }
            if (f14201g == null) {
                f14201g = applicationInfo.metaData.getString("com.facebook.sdk.ClientToken");
            }
            if (f14208n == 64206) {
                f14208n = applicationInfo.metaData.getInt("com.facebook.sdk.CallbackOffset", 64206);
            }
            if (f14202h == null) {
                f14202h = java.lang.Boolean.valueOf(applicationInfo.metaData.getBoolean("com.facebook.sdk.CodelessDebugLogEnabled", false));
            }
        } catch (android.content.pm.PackageManager.NameNotFoundException unused) {
        }
    }

    private final void J(android.content.Context context, java.lang.String str) {
        try {
            n2.C2989b e9 = n2.C2989b.f29476f.e(context);
            android.content.SharedPreferences sharedPreferences = context.getSharedPreferences("com.facebook.sdk.attributionTracking", 0);
            java.lang.String str2 = str + "ping";
            long j9 = sharedPreferences.getLong(str2, 0L);
            try {
                org.json.JSONObject a9 = a2.h.a(a2.h.a.f6555a, e9, S1.p.f4112b.d(context), z(context), context);
                G7.G g9 = G7.G.f1234a;
                java.lang.String format = java.lang.String.format("%s/activities", java.util.Arrays.copyOf(new java.lang.Object[]{str}, 1));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
                com.facebook.GraphRequest a10 = f14217w.a(null, format, a9, null);
                if (j9 == 0 && a10.k().b() == null) {
                    android.content.SharedPreferences.Editor edit = sharedPreferences.edit();
                    edit.putLong(str2, java.lang.System.currentTimeMillis());
                    edit.apply();
                }
            } catch (org.json.JSONException e10) {
                throw new R1.j("An error occurred while publishing install.", e10);
            }
        } catch (java.lang.Exception e11) {
            n2.W.j0("Facebook-publish", e11);
        }
    }

    public static final void K(android.content.Context context, final java.lang.String applicationId) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        final android.content.Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            return;
        }
        t().execute(new java.lang.Runnable() { // from class: R1.u
            @Override // java.lang.Runnable
            public final void run() {
                com.facebook.e.L(applicationContext, applicationId);
            }
        });
        if (n2.C3005s.g(n2.C3005s.b.f29587X) && c2.c.d()) {
            c2.c.g(applicationId, "com.facebook.sdk.attributionTracking");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L(android.content.Context applicationContext, java.lang.String applicationId) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(applicationContext, "$applicationContext");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(applicationId, "$applicationId");
        f14195a.J(applicationContext, applicationId);
    }

    public static final synchronized void M(android.content.Context applicationContext) {
        synchronized (com.facebook.e.class) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
            N(applicationContext, null);
        }
    }

    public static final synchronized void N(android.content.Context applicationContext, final com.facebook.e.b bVar) {
        synchronized (com.facebook.e.class) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
            java.util.concurrent.atomic.AtomicBoolean atomicBoolean = f14214t;
            if (atomicBoolean.get()) {
                if (bVar != null) {
                    bVar.a();
                }
                return;
            }
            n2.X.g(applicationContext, false);
            n2.X.i(applicationContext, false);
            android.content.Context applicationContext2 = applicationContext.getApplicationContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
            f14207m = applicationContext2;
            S1.p.f4112b.d(applicationContext);
            android.content.Context context = f14207m;
            android.content.Context context2 = null;
            if (context == null) {
                kotlin.jvm.internal.Intrinsics.q("applicationContext");
                context = null;
            }
            I(context);
            java.lang.String str = f14199e;
            if (str == null || str.length() == 0) {
                throw new R1.j("A valid Facebook app id must be set in the AndroidManifest.xml or set by calling FacebookSdk.setApplicationId before initializing the sdk.");
            }
            java.lang.String str2 = f14201g;
            if (str2 == null || str2.length() == 0) {
                throw new R1.j("A valid Facebook app client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk.");
            }
            atomicBoolean.set(true);
            if (o()) {
                j();
            }
            android.content.Context context3 = f14207m;
            if (context3 == null) {
                kotlin.jvm.internal.Intrinsics.q("applicationContext");
                context3 = null;
            }
            if ((context3 instanceof android.app.Application) && com.facebook.m.d()) {
                android.content.Context context4 = f14207m;
                if (context4 == null) {
                    kotlin.jvm.internal.Intrinsics.q("applicationContext");
                    context4 = null;
                }
                a2.f.x((android.app.Application) context4, f14199e);
            }
            n2.C2974A.g();
            n2.C2984K.E();
            n2.C2990c.a aVar = n2.C2990c.f29516b;
            android.content.Context context5 = f14207m;
            if (context5 == null) {
                kotlin.jvm.internal.Intrinsics.q("applicationContext");
            } else {
                context2 = context5;
            }
            aVar.a(context2);
            f14206l = new n2.C2980G(new java.util.concurrent.Callable() { // from class: R1.n
                @Override // java.util.concurrent.Callable
                public final java.lang.Object call() {
                    java.io.File O9;
                    O9 = com.facebook.e.O();
                    return O9;
                }
            });
            n2.C3005s.a(n2.C3005s.b.f29588X0, new n2.C3005s.a() { // from class: R1.o
                @Override // n2.C3005s.a
                public final void a(boolean z9) {
                    com.facebook.e.P(z9);
                }
            });
            n2.C3005s.a(n2.C3005s.b.f29600e, new n2.C3005s.a() { // from class: R1.p
                @Override // n2.C3005s.a
                public final void a(boolean z9) {
                    com.facebook.e.Q(z9);
                }
            });
            n2.C3005s.a(n2.C3005s.b.f29609i1, new n2.C3005s.a() { // from class: R1.q
                @Override // n2.C3005s.a
                public final void a(boolean z9) {
                    com.facebook.e.R(z9);
                }
            });
            n2.C3005s.a(n2.C3005s.b.f29611j1, new n2.C3005s.a() { // from class: R1.r
                @Override // n2.C3005s.a
                public final void a(boolean z9) {
                    com.facebook.e.S(z9);
                }
            });
            n2.C3005s.a(n2.C3005s.b.f29613k1, new n2.C3005s.a() { // from class: R1.s
                @Override // n2.C3005s.a
                public final void a(boolean z9) {
                    com.facebook.e.T(z9);
                }
            });
            t().execute(new java.util.concurrent.FutureTask(new java.util.concurrent.Callable(bVar) { // from class: R1.t
                @Override // java.util.concurrent.Callable
                public final java.lang.Object call() {
                    java.lang.Void U8;
                    U8 = com.facebook.e.U(null);
                    return U8;
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.io.File O() {
        android.content.Context context = f14207m;
        if (context == null) {
            kotlin.jvm.internal.Intrinsics.q("applicationContext");
            context = null;
        }
        return context.getCacheDir();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(boolean z9) {
        if (z9) {
            p2.C3109g.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q(boolean z9) {
        if (z9) {
            S1.B.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R(boolean z9) {
        if (z9) {
            f14211q = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S(boolean z9) {
        if (z9) {
            f14212r = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T(boolean z9) {
        if (z9) {
            f14213s = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Void U(com.facebook.e.b bVar) {
        com.facebook.d.f14179f.e().j();
        com.facebook.j.f14259d.a().d();
        if (com.facebook.AccessToken.f14030l.g()) {
            com.facebook.Profile.b bVar2 = com.facebook.Profile.f14157h;
            if (bVar2.b() == null) {
                bVar2.a();
            }
        }
        if (bVar != null) {
            bVar.a();
        }
        S1.p.a aVar = S1.p.f4112b;
        aVar.g(l(), f14199e);
        com.facebook.m.k();
        android.content.Context applicationContext = l().getApplicationContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        aVar.h(applicationContext).c();
        return null;
    }

    public static final void V(boolean z9) {
        com.facebook.m.o(z9);
    }

    public static final void W(boolean z9) {
        com.facebook.m.p(z9);
        if (z9) {
            android.content.Context l9 = l();
            kotlin.jvm.internal.Intrinsics.d(l9, "null cannot be cast to non-null type android.app.Application");
            a2.f.x((android.app.Application) l9, m());
        }
    }

    public static final void X(java.util.concurrent.Executor executor) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(executor, "executor");
        java.util.concurrent.locks.ReentrantLock reentrantLock = f14209o;
        reentrantLock.lock();
        try {
            f14198d = executor;
            kotlin.Unit unit = kotlin.Unit.f27331a;
        } finally {
            reentrantLock.unlock();
        }
    }

    public static final void Y(java.lang.String graphApiVersion) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(graphApiVersion, "graphApiVersion");
        android.util.Log.w(f14196b, "WARNING: Calling setGraphApiVersion from non-DEBUG code.");
        if (n2.W.d0(graphApiVersion) || kotlin.jvm.internal.Intrinsics.a(f14210p, graphApiVersion)) {
            return;
        }
        f14210p = graphApiVersion;
    }

    public static final void j() {
        f14218x = true;
    }

    public static final boolean k() {
        return com.facebook.m.b();
    }

    public static final android.content.Context l() {
        n2.X.o();
        android.content.Context context = f14207m;
        if (context != null) {
            return context;
        }
        kotlin.jvm.internal.Intrinsics.q("applicationContext");
        return null;
    }

    public static final java.lang.String m() {
        n2.X.o();
        java.lang.String str = f14199e;
        if (str != null) {
            return str;
        }
        throw new R1.j("A valid Facebook app id must be set in the AndroidManifest.xml or set by calling FacebookSdk.setApplicationId before initializing the sdk.");
    }

    public static final java.lang.String n() {
        n2.X.o();
        return f14200f;
    }

    public static final boolean o() {
        return com.facebook.m.c();
    }

    public static final boolean p() {
        return com.facebook.m.d();
    }

    public static final int q() {
        n2.X.o();
        return f14208n;
    }

    public static final java.lang.String r() {
        n2.X.o();
        java.lang.String str = f14201g;
        if (str != null) {
            return str;
        }
        throw new R1.j("A valid Facebook client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk. Visit https://developers.facebook.com/docs/android/getting-started#add-app_id for more information.");
    }

    public static final boolean s() {
        return com.facebook.m.e();
    }

    public static final java.util.concurrent.Executor t() {
        java.util.concurrent.locks.ReentrantLock reentrantLock = f14209o;
        reentrantLock.lock();
        try {
            if (f14198d == null) {
                f14198d = android.os.AsyncTask.THREAD_POOL_EXECUTOR;
            }
            kotlin.Unit unit = kotlin.Unit.f27331a;
            reentrantLock.unlock();
            java.util.concurrent.Executor executor = f14198d;
            if (executor != null) {
                return executor;
            }
            throw new java.lang.IllegalStateException("Required value was null.");
        } catch (java.lang.Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public static final java.lang.String u() {
        return f14216v;
    }

    public static final java.lang.String v() {
        return "fb.gg";
    }

    public static final java.lang.String w() {
        java.lang.String str = f14196b;
        G7.G g9 = G7.G.f1234a;
        java.lang.String format = java.lang.String.format("getGraphApiVersion: %s", java.util.Arrays.copyOf(new java.lang.Object[]{f14210p}, 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
        n2.W.k0(str, format);
        return f14210p;
    }

    public static final java.lang.String x() {
        com.facebook.AccessToken e9 = com.facebook.AccessToken.f14030l.e();
        return n2.W.E(e9 != null ? e9.r() : null);
    }

    public static final java.lang.String y() {
        return f14215u;
    }

    public static final boolean z(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        n2.X.o();
        return context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getBoolean("limitEventUsage", false);
    }
}
