package com.facebook;

import G7.G;
import R1.B;
import S1.p;
import a2.h;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.AsyncTask;
import android.util.Log;
import com.facebook.AccessToken;
import com.facebook.GraphRequest;
import com.facebook.Profile;
import java.io.File;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.collections.L;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import n2.C2200A;
import n2.C2206G;
import n2.C2210K;
import n2.C2213N;
import n2.C2215b;
import n2.C2216c;
import n2.C2231s;
import n2.W;
import n2.X;
import org.json.JSONException;
import org.json.JSONObject;
import p2.C2275g;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class e {

    /* renamed from: d, reason: collision with root package name */
    private static Executor f11115d;

    /* renamed from: e, reason: collision with root package name */
    private static volatile String f11116e;

    /* renamed from: f, reason: collision with root package name */
    private static volatile String f11117f;

    /* renamed from: g, reason: collision with root package name */
    private static volatile String f11118g;

    /* renamed from: h, reason: collision with root package name */
    private static volatile Boolean f11119h;

    /* renamed from: j, reason: collision with root package name */
    private static volatile boolean f11121j;

    /* renamed from: k, reason: collision with root package name */
    private static boolean f11122k;

    /* renamed from: l, reason: collision with root package name */
    private static C2206G f11123l;

    /* renamed from: m, reason: collision with root package name */
    private static Context f11124m;

    /* renamed from: q, reason: collision with root package name */
    public static boolean f11128q;

    /* renamed from: r, reason: collision with root package name */
    public static boolean f11129r;

    /* renamed from: s, reason: collision with root package name */
    public static boolean f11130s;

    /* renamed from: x, reason: collision with root package name */
    private static boolean f11135x;

    /* renamed from: a, reason: collision with root package name */
    public static final e f11112a = new e();

    /* renamed from: b, reason: collision with root package name */
    private static final String f11113b = e.class.getCanonicalName();

    /* renamed from: c, reason: collision with root package name */
    private static final HashSet f11114c = L.f(new B[]{B.f2211f});

    /* renamed from: i, reason: collision with root package name */
    private static AtomicLong f11120i = new AtomicLong(65536);

    /* renamed from: n, reason: collision with root package name */
    private static int f11125n = 64206;

    /* renamed from: o, reason: collision with root package name */
    private static final ReentrantLock f11126o = new ReentrantLock();

    /* renamed from: p, reason: collision with root package name */
    private static String f11127p = C2213N.a();

    /* renamed from: t, reason: collision with root package name */
    private static final AtomicBoolean f11131t = new AtomicBoolean(false);

    /* renamed from: u, reason: collision with root package name */
    private static volatile String f11132u = "instagram.com";

    /* renamed from: v, reason: collision with root package name */
    private static volatile String f11133v = "facebook.com";

    /* renamed from: w, reason: collision with root package name */
    private static a f11134w = new a() { // from class: R1.m
        @Override // com.facebook.e.a
        public final GraphRequest a(AccessToken accessToken, String str, JSONObject jSONObject, GraphRequest.b bVar) {
            GraphRequest C5;
            C5 = com.facebook.e.C(accessToken, str, jSONObject, bVar);
            return C5;
        }
    };

    public interface a {
        GraphRequest a(AccessToken accessToken, String str, JSONObject jSONObject, GraphRequest.b bVar);
    }

    public interface b {
        void a();
    }

    private e() {
    }

    public static final long A() {
        X.o();
        return f11120i.get();
    }

    public static final String B() {
        return "16.2.0";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GraphRequest C(AccessToken accessToken, String str, JSONObject jSONObject, GraphRequest.b bVar) {
        return GraphRequest.f11045n.A(accessToken, str, jSONObject, bVar);
    }

    public static final boolean D() {
        return f11121j;
    }

    public static final synchronized boolean E() {
        boolean z5;
        synchronized (e.class) {
            z5 = f11135x;
        }
        return z5;
    }

    public static final boolean F() {
        return f11131t.get();
    }

    public static final boolean G() {
        return f11122k;
    }

    public static final boolean H(B b5) {
        boolean z5;
        Intrinsics.checkNotNullParameter(b5, "behavior");
        HashSet hashSet = f11114c;
        synchronized (hashSet) {
            if (D()) {
                z5 = hashSet.contains(b5);
            }
        }
        return z5;
    }

    public static final void I(Context context) {
        if (context == null) {
            return;
        }
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            Intrinsics.c(applicationInfo);
            if (applicationInfo.metaData == null) {
                return;
            }
            if (f11116e == null) {
                Object obj = applicationInfo.metaData.get("com.facebook.sdk.ApplicationId");
                if (obj instanceof String) {
                    String str = (String) obj;
                    Locale locale = Locale.ROOT;
                    Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
                    String lowerCase = str.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                    if (StringsKt.J(lowerCase, "fb", false, 2, (Object) null)) {
                        String substring = str.substring(2);
                        Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String).substring(startIndex)");
                        f11116e = substring;
                    } else {
                        f11116e = str;
                    }
                } else if (obj instanceof Number) {
                    throw new R1.j("App Ids cannot be directly placed in the manifest.They must be prefixed by 'fb' or be placed in the string resource file.");
                }
            }
            if (f11117f == null) {
                f11117f = applicationInfo.metaData.getString("com.facebook.sdk.ApplicationName");
            }
            if (f11118g == null) {
                f11118g = applicationInfo.metaData.getString("com.facebook.sdk.ClientToken");
            }
            if (f11125n == 64206) {
                f11125n = applicationInfo.metaData.getInt("com.facebook.sdk.CallbackOffset", 64206);
            }
            if (f11119h == null) {
                f11119h = Boolean.valueOf(applicationInfo.metaData.getBoolean("com.facebook.sdk.CodelessDebugLogEnabled", false));
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    private final void J(Context context, String str) {
        try {
            C2215b e5 = C2215b.f22468f.e(context);
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.facebook.sdk.attributionTracking", 0);
            String str2 = str + "ping";
            long j5 = sharedPreferences.getLong(str2, 0L);
            try {
                JSONObject a5 = a2.h.a(h.a.f3756a, e5, p.f2439b.d(context), z(context), context);
                G g5 = G.a;
                String format = String.format("%s/activities", Arrays.copyOf(new Object[]{str}, 1));
                Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
                GraphRequest a6 = f11134w.a(null, format, a5, null);
                if (j5 == 0 && a6.k().b() == null) {
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    edit.putLong(str2, System.currentTimeMillis());
                    edit.apply();
                }
            } catch (JSONException e6) {
                throw new R1.j("An error occurred while publishing install.", e6);
            }
        } catch (Exception e7) {
            W.j0("Facebook-publish", e7);
        }
    }

    public static final void K(Context context, final String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "applicationId");
        final Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            return;
        }
        t().execute(new Runnable() { // from class: R1.u
            @Override // java.lang.Runnable
            public final void run() {
                com.facebook.e.L(applicationContext, str);
            }
        });
        if (C2231s.g(C2231s.b.f22579X) && c2.c.d()) {
            c2.c.g(str, "com.facebook.sdk.attributionTracking");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "$applicationContext");
        Intrinsics.checkNotNullParameter(str, "$applicationId");
        f11112a.J(context, str);
    }

    public static final synchronized void M(Context context) {
        synchronized (e.class) {
            Intrinsics.checkNotNullParameter(context, "applicationContext");
            N(context, null);
        }
    }

    public static final synchronized void N(Context context, final b bVar) {
        synchronized (e.class) {
            Intrinsics.checkNotNullParameter(context, "applicationContext");
            AtomicBoolean atomicBoolean = f11131t;
            if (atomicBoolean.get()) {
                if (bVar != null) {
                    bVar.a();
                }
                return;
            }
            X.g(context, false);
            X.i(context, false);
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            f11124m = applicationContext;
            p.f2439b.d(context);
            Context context2 = f11124m;
            Context context3 = null;
            if (context2 == null) {
                Intrinsics.q("applicationContext");
                context2 = null;
            }
            I(context2);
            String str = f11116e;
            if (str == null || str.length() == 0) {
                throw new R1.j("A valid Facebook app id must be set in the AndroidManifest.xml or set by calling FacebookSdk.setApplicationId before initializing the sdk.");
            }
            String str2 = f11118g;
            if (str2 == null || str2.length() == 0) {
                throw new R1.j("A valid Facebook app client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk.");
            }
            atomicBoolean.set(true);
            if (o()) {
                j();
            }
            Context context4 = f11124m;
            if (context4 == null) {
                Intrinsics.q("applicationContext");
                context4 = null;
            }
            if ((context4 instanceof Application) && m.d()) {
                Context context5 = f11124m;
                if (context5 == null) {
                    Intrinsics.q("applicationContext");
                    context5 = null;
                }
                a2.f.x((Application) context5, f11116e);
            }
            C2200A.g();
            C2210K.E();
            C2216c.a aVar = C2216c.f22508b;
            Context context6 = f11124m;
            if (context6 == null) {
                Intrinsics.q("applicationContext");
            } else {
                context3 = context6;
            }
            aVar.a(context3);
            f11123l = new C2206G(new Callable() { // from class: R1.n
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    File O5;
                    O5 = com.facebook.e.O();
                    return O5;
                }
            });
            C2231s.a(C2231s.b.f22580X0, new C2231s.a() { // from class: R1.o
                @Override // n2.C2231s.a
                public final void a(boolean z5) {
                    com.facebook.e.P(z5);
                }
            });
            C2231s.a(C2231s.b.f22592e, new C2231s.a() { // from class: R1.p
                @Override // n2.C2231s.a
                public final void a(boolean z5) {
                    com.facebook.e.Q(z5);
                }
            });
            C2231s.a(C2231s.b.f22601i1, new C2231s.a() { // from class: R1.q
                @Override // n2.C2231s.a
                public final void a(boolean z5) {
                    com.facebook.e.R(z5);
                }
            });
            C2231s.a(C2231s.b.f22603j1, new C2231s.a() { // from class: R1.r
                @Override // n2.C2231s.a
                public final void a(boolean z5) {
                    com.facebook.e.S(z5);
                }
            });
            C2231s.a(C2231s.b.f22605k1, new C2231s.a() { // from class: R1.s
                @Override // n2.C2231s.a
                public final void a(boolean z5) {
                    com.facebook.e.T(z5);
                }
            });
            t().execute(new FutureTask(new Callable(bVar) { // from class: R1.t
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Void U5;
                    U5 = com.facebook.e.U(null);
                    return U5;
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File O() {
        Context context = f11124m;
        if (context == null) {
            Intrinsics.q("applicationContext");
            context = null;
        }
        return context.getCacheDir();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(boolean z5) {
        if (z5) {
            C2275g.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q(boolean z5) {
        if (z5) {
            S1.B.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R(boolean z5) {
        if (z5) {
            f11128q = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S(boolean z5) {
        if (z5) {
            f11129r = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T(boolean z5) {
        if (z5) {
            f11130s = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void U(b bVar) {
        d.f11096f.e().j();
        j.f11176d.a().d();
        if (AccessToken.f10947l.g()) {
            Profile.b bVar2 = Profile.f11074h;
            if (bVar2.b() == null) {
                bVar2.a();
            }
        }
        if (bVar != null) {
            bVar.a();
        }
        p.a aVar = p.f2439b;
        aVar.g(l(), f11116e);
        m.k();
        Context applicationContext = l().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        aVar.h(applicationContext).c();
        return null;
    }

    public static final void V(boolean z5) {
        m.o(z5);
    }

    public static final void W(boolean z5) {
        m.p(z5);
        if (z5) {
            Context l5 = l();
            Intrinsics.d(l5, "null cannot be cast to non-null type android.app.Application");
            a2.f.x((Application) l5, m());
        }
    }

    public static final void X(Executor executor) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        ReentrantLock reentrantLock = f11126o;
        reentrantLock.lock();
        try {
            f11115d = executor;
            Unit unit = Unit.a;
        } finally {
            reentrantLock.unlock();
        }
    }

    public static final void Y(String str) {
        Intrinsics.checkNotNullParameter(str, "graphApiVersion");
        Log.w(f11113b, "WARNING: Calling setGraphApiVersion from non-DEBUG code.");
        if (W.d0(str) || Intrinsics.a(f11127p, str)) {
            return;
        }
        f11127p = str;
    }

    public static final void j() {
        f11135x = true;
    }

    public static final boolean k() {
        return m.b();
    }

    public static final Context l() {
        X.o();
        Context context = f11124m;
        if (context != null) {
            return context;
        }
        Intrinsics.q("applicationContext");
        return null;
    }

    public static final String m() {
        X.o();
        String str = f11116e;
        if (str != null) {
            return str;
        }
        throw new R1.j("A valid Facebook app id must be set in the AndroidManifest.xml or set by calling FacebookSdk.setApplicationId before initializing the sdk.");
    }

    public static final String n() {
        X.o();
        return f11117f;
    }

    public static final boolean o() {
        return m.c();
    }

    public static final boolean p() {
        return m.d();
    }

    public static final int q() {
        X.o();
        return f11125n;
    }

    public static final String r() {
        X.o();
        String str = f11118g;
        if (str != null) {
            return str;
        }
        throw new R1.j("A valid Facebook client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk. Visit https://developers.facebook.com/docs/android/getting-started#add-app_id for more information.");
    }

    public static final boolean s() {
        return m.e();
    }

    public static final Executor t() {
        ReentrantLock reentrantLock = f11126o;
        reentrantLock.lock();
        try {
            if (f11115d == null) {
                f11115d = AsyncTask.THREAD_POOL_EXECUTOR;
            }
            Unit unit = Unit.a;
            reentrantLock.unlock();
            Executor executor = f11115d;
            if (executor != null) {
                return executor;
            }
            throw new IllegalStateException("Required value was null.");
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public static final String u() {
        return f11133v;
    }

    public static final String v() {
        return "fb.gg";
    }

    public static final String w() {
        String str = f11113b;
        G g5 = G.a;
        String format = String.format("getGraphApiVersion: %s", Arrays.copyOf(new Object[]{f11127p}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
        W.k0(str, format);
        return f11127p;
    }

    public static final String x() {
        AccessToken e5 = AccessToken.f10947l.e();
        return W.E(e5 != null ? e5.r() : null);
    }

    public static final String y() {
        return f11132u;
    }

    public static final boolean z(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        X.o();
        return context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getBoolean("limitEventUsage", false);
    }
}
