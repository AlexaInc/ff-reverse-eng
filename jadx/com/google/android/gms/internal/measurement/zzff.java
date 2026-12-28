package com.google.android.gms.internal.measurement;

import android.app.Application;
import android.content.Context;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.NetworkOnMainThreadException;
import android.os.RemoteException;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import q4.C2301a;
import r4.AbstractC2346v;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzff {

    /* renamed from: j, reason: collision with root package name */
    private static volatile zzff f14962j;

    /* renamed from: a, reason: collision with root package name */
    private final String f14963a;

    /* renamed from: b, reason: collision with root package name */
    protected final com.google.android.gms.common.util.e f14964b;

    /* renamed from: c, reason: collision with root package name */
    protected final ExecutorService f14965c;

    /* renamed from: d, reason: collision with root package name */
    private final C2301a f14966d;

    /* renamed from: e, reason: collision with root package name */
    private final List f14967e;

    /* renamed from: f, reason: collision with root package name */
    private int f14968f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f14969g;

    /* renamed from: h, reason: collision with root package name */
    private final String f14970h;

    /* renamed from: i, reason: collision with root package name */
    private volatile InterfaceC1111y0 f14971i;

    protected zzff(Context context, String str, String str2, String str3, Bundle bundle) {
        if (str == null || !t(str2, str3)) {
            this.f14963a = "FA";
        } else {
            this.f14963a = str;
        }
        this.f14964b = com.google.android.gms.common.util.h.d();
        AbstractC1071t0.a();
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC0988j1(this));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f14965c = Executors.unconfigurableExecutorService(threadPoolExecutor);
        this.f14966d = new C2301a(this);
        this.f14967e = new ArrayList();
        try {
            if (r4.b0.b(context, "google_app_id", AbstractC2346v.a(context)) != null && !p()) {
                this.f14970h = null;
                this.f14969g = true;
                Log.w(this.f14963a, "Disabling data collection. Found google_app_id in strings.xml but Google Analytics for Firebase is missing. Remove this value or add Google Analytics for Firebase to resume data collection.");
                return;
            }
        } catch (IllegalStateException unused) {
        }
        if (t(str2, str3)) {
            this.f14970h = str2;
        } else {
            this.f14970h = "fa";
            if (str2 == null || str3 == null) {
                if ((str3 == null) ^ (str2 == null)) {
                    Log.w(this.f14963a, "Specified origin or custom app id is null. Both parameters will be ignored.");
                }
            } else {
                Log.v(this.f14963a, "Deferring to Google Analytics for Firebase for event data collection. https://firebase.google.com/docs/analytics");
            }
        }
        s(new W0(this, str2, str3, context, bundle));
        Application application = (Application) context.getApplicationContext();
        if (application == null) {
            Log.w(this.f14963a, "Unable to register lifecycle notifications. Application null.");
        } else {
            application.registerActivityLifecycleCallbacks(new C1(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q(Exception exc, boolean z5, boolean z6) {
        zzff zzffVar;
        Exception exc2;
        this.f14969g |= z5;
        if (z5) {
            Log.w(this.f14963a, "Data collection startup failed. No data will be collected.", exc);
            return;
        }
        if (z6) {
            zzffVar = this;
            exc2 = exc;
            zzffVar.a(5, "Error with data collection. Data lost.", exc2, null, null);
        } else {
            zzffVar = this;
            exc2 = exc;
        }
        Log.w(zzffVar.f14963a, "Error with data collection. Data lost.", exc2);
    }

    private final void r(String str, String str2, Bundle bundle, boolean z5, boolean z6, Long l5) {
        s(new C1056r1(this, l5, str, str2, bundle, z5, z6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s(AbstractRunnableC1064s1 abstractRunnableC1064s1) {
        this.f14965c.execute(abstractRunnableC1064s1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean t(String str, String str2) {
        return (str2 == null || str == null || p()) ? false : true;
    }

    public static zzff z(Context context, String str, String str2, String str3, Bundle bundle) {
        AbstractC2546k.l(context);
        if (f14962j == null) {
            synchronized (zzff.class) {
                try {
                    if (f14962j == null) {
                        f14962j = new zzff(context, str, str2, str3, bundle);
                    }
                } finally {
                }
            }
        }
        return f14962j;
    }

    public final Long A() {
        BinderC1087v0 binderC1087v0 = new BinderC1087v0();
        s(new C1024n1(this, binderC1087v0));
        return binderC1087v0.k(120000L);
    }

    public final String C() {
        BinderC1087v0 binderC1087v0 = new BinderC1087v0();
        s(new C1015m1(this, binderC1087v0));
        return binderC1087v0.M1(120000L);
    }

    public final String D() {
        BinderC1087v0 binderC1087v0 = new BinderC1087v0();
        s(new C0943e1(this, binderC1087v0));
        return binderC1087v0.M1(50L);
    }

    public final String E() {
        BinderC1087v0 binderC1087v0 = new BinderC1087v0();
        s(new C0970h1(this, binderC1087v0));
        return binderC1087v0.M1(500L);
    }

    public final String F() {
        BinderC1087v0 binderC1087v0 = new BinderC1087v0();
        s(new C0961g1(this, binderC1087v0));
        return binderC1087v0.M1(500L);
    }

    public final String G() {
        BinderC1087v0 binderC1087v0 = new BinderC1087v0();
        s(new C0934d1(this, binderC1087v0));
        return binderC1087v0.M1(500L);
    }

    public final List H(String str, String str2) {
        BinderC1087v0 binderC1087v0 = new BinderC1087v0();
        s(new Q0(this, str, str2, binderC1087v0));
        List list = (List) BinderC1087v0.N1(binderC1087v0.g(5000L), List.class);
        return list == null ? Collections.EMPTY_LIST : list;
    }

    public final Map I(String str, String str2, boolean z5) {
        BinderC1087v0 binderC1087v0 = new BinderC1087v0();
        s(new C0979i1(this, str, str2, z5, binderC1087v0));
        Bundle g5 = binderC1087v0.g(5000L);
        if (g5 == null || g5.size() == 0) {
            return Collections.EMPTY_MAP;
        }
        HashMap hashMap = new HashMap(g5.size());
        for (String str3 : g5.keySet()) {
            Object obj = g5.get(str3);
            if ((obj instanceof Double) || (obj instanceof Long) || (obj instanceof String)) {
                hashMap.put(str3, obj);
            }
        }
        return hashMap;
    }

    public final void M(String str) {
        s(new Y0(this, str));
    }

    public final void N(String str, String str2, Bundle bundle) {
        s(new P0(this, str, str2, bundle));
    }

    public final void O(String str) {
        s(new Z0(this, str));
    }

    public final void P(String str, Bundle bundle) {
        r(null, str, bundle, false, true, null);
    }

    public final void Q(String str, String str2, Bundle bundle) {
        r(str, str2, bundle, true, true, null);
    }

    public final void a(int i5, String str, Object obj, Object obj2, Object obj3) {
        s(new C0997k1(this, false, 5, str, obj, null, null));
    }

    public final void b(r4.N n5) {
        AbstractC2546k.l(n5);
        List list = this.f14967e;
        synchronized (list) {
            for (int i5 = 0; i5 < list.size(); i5++) {
                try {
                    if (n5.equals(((Pair) list.get(i5)).first)) {
                        Log.w(this.f14963a, "OnEventListener already registered.");
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            BinderC1072t1 binderC1072t1 = new BinderC1072t1(n5);
            list.add(new Pair(n5, binderC1072t1));
            if (this.f14971i != null) {
                try {
                    this.f14971i.registerOnMeasurementEventListener(binderC1072t1);
                    return;
                } catch (BadParcelableException | NetworkOnMainThreadException | RemoteException | IllegalArgumentException | IllegalStateException | NullPointerException | SecurityException | UnsupportedOperationException unused) {
                    Log.w(this.f14963a, "Failed to register event listener on calling thread. Trying again on the dynamite thread.");
                }
            }
            s(new C1049q1(this, binderC1072t1));
        }
    }

    public final void c() {
        s(new V0(this));
    }

    public final void d(Runnable runnable) {
        s(new C0916b1(this, runnable));
    }

    public final void e(Bundle bundle) {
        s(new O0(this, bundle));
    }

    public final void f(Bundle bundle) {
        s(new U0(this, bundle));
    }

    public final void g(zzdj zzdjVar, String str, String str2) {
        s(new S0(this, zzdjVar, str, str2));
    }

    public final void h(boolean z5) {
        s(new C1033o1(this, z5));
    }

    public final void i(Bundle bundle) {
        s(new C1041p1(this, bundle));
    }

    public final void j(Boolean bool) {
        s(new T0(this, bool));
    }

    public final void k(long j5) {
        s(new X0(this, j5));
    }

    public final void l(String str) {
        s(new R0(this, str));
    }

    public final void m(String str, String str2, Object obj, boolean z5) {
        s(new N0(this, str, str2, obj, z5));
    }

    protected final boolean p() {
        try {
            Class.forName("com.google.firebase.analytics.FirebaseAnalytics", false, zzff.class.getClassLoader());
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public final int u(String str) {
        BinderC1087v0 binderC1087v0 = new BinderC1087v0();
        s(new C1006l1(this, str, binderC1087v0));
        Integer num = (Integer) BinderC1087v0.N1(binderC1087v0.g(10000L), Integer.class);
        if (num == null) {
            return 25;
        }
        return num.intValue();
    }

    public final long v() {
        BinderC1087v0 binderC1087v0 = new BinderC1087v0();
        s(new C0952f1(this, binderC1087v0));
        Long k5 = binderC1087v0.k(500L);
        if (k5 != null) {
            return k5.longValue();
        }
        long nextLong = new Random(System.nanoTime() ^ this.f14964b.a()).nextLong();
        int i5 = this.f14968f + 1;
        this.f14968f = i5;
        return nextLong + i5;
    }

    public final C2301a w() {
        return this.f14966d;
    }

    protected final InterfaceC1111y0 y(Context context, boolean z5) {
        try {
            return AbstractBinderC1103x0.asInterface(DynamiteModule.d(context, DynamiteModule.f13202e, ModuleDescriptor.MODULE_ID).c("com.google.android.gms.measurement.internal.AppMeasurementDynamiteService"));
        } catch (DynamiteModule.a e5) {
            q(e5, true, false);
            return null;
        }
    }
}
