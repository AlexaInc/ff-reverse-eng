package a2;

import R1.B;
import S1.p;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.FF.voiceengine.FFVoiceConst;
import java.lang.ref.WeakReference;
import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import n2.C2200A;
import n2.C2207H;
import n2.C2231s;
import n2.C2235w;
import n2.W;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final f f3741a = new f();

    /* renamed from: b, reason: collision with root package name */
    private static final String f3742b;

    /* renamed from: c, reason: collision with root package name */
    private static final ScheduledExecutorService f3743c;

    /* renamed from: d, reason: collision with root package name */
    private static volatile ScheduledFuture f3744d;

    /* renamed from: e, reason: collision with root package name */
    private static final Object f3745e;

    /* renamed from: f, reason: collision with root package name */
    private static final AtomicInteger f3746f;

    /* renamed from: g, reason: collision with root package name */
    private static volatile m f3747g;

    /* renamed from: h, reason: collision with root package name */
    private static final AtomicBoolean f3748h;

    /* renamed from: i, reason: collision with root package name */
    private static String f3749i;

    /* renamed from: j, reason: collision with root package name */
    private static long f3750j;

    /* renamed from: k, reason: collision with root package name */
    private static int f3751k;

    /* renamed from: l, reason: collision with root package name */
    private static WeakReference f3752l;

    public static final class a implements Application.ActivityLifecycleCallbacks {
        a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            C2207H.f22397e.b(B.f2210e, f.f3742b, "onActivityCreated");
            g.a();
            f.p(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            C2207H.f22397e.b(B.f2210e, f.f3742b, "onActivityDestroyed");
            f.f3741a.r(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            C2207H.f22397e.b(B.f2210e, f.f3742b, "onActivityPaused");
            g.a();
            f.f3741a.s(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            C2207H.f22397e.b(B.f2210e, f.f3742b, "onActivityResumed");
            g.a();
            f.v(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(bundle, "outState");
            C2207H.f22397e.b(B.f2210e, f.f3742b, "onActivitySaveInstanceState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            f.f3751k++;
            C2207H.f22397e.b(B.f2210e, f.f3742b, "onActivityStarted");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            C2207H.f22397e.b(B.f2210e, f.f3742b, "onActivityStopped");
            p.f2439b.i();
            f.f3751k--;
        }
    }

    static {
        String canonicalName = f.class.getCanonicalName();
        if (canonicalName == null) {
            canonicalName = "com.facebook.appevents.internal.ActivityLifecycleTracker";
        }
        f3742b = canonicalName;
        f3743c = Executors.newSingleThreadScheduledExecutor();
        f3745e = new Object();
        f3746f = new AtomicInteger(0);
        f3748h = new AtomicBoolean(false);
    }

    private f() {
    }

    private final void k() {
        ScheduledFuture scheduledFuture;
        synchronized (f3745e) {
            try {
                if (f3744d != null && (scheduledFuture = f3744d) != null) {
                    scheduledFuture.cancel(false);
                }
                f3744d = null;
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final Activity l() {
        WeakReference weakReference = f3752l;
        if (weakReference == null || weakReference == null) {
            return null;
        }
        return (Activity) weakReference.get();
    }

    public static final UUID m() {
        m mVar;
        if (f3747g == null || (mVar = f3747g) == null) {
            return null;
        }
        return mVar.d();
    }

    private final int n() {
        C2235w f5 = C2200A.f(com.facebook.e.m());
        return f5 == null ? j.a() : f5.l();
    }

    public static final boolean o() {
        return f3751k == 0;
    }

    public static final void p(Activity activity) {
        f3743c.execute(new Runnable() { // from class: a2.d
            @Override // java.lang.Runnable
            public final void run() {
                f.q();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q() {
        if (f3747g == null) {
            f3747g = m.f3777g.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r(Activity activity) {
        V1.e.j(activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s(Activity activity) {
        AtomicInteger atomicInteger = f3746f;
        if (atomicInteger.decrementAndGet() < 0) {
            atomicInteger.set(0);
            Log.w(f3742b, "Unexpected activity pause without a matching activity resume. Logging data may be incorrect. Make sure you call activateApp from your Application's onCreate method");
        }
        k();
        final long currentTimeMillis = System.currentTimeMillis();
        final String t5 = W.t(activity);
        V1.e.k(activity);
        f3743c.execute(new Runnable() { // from class: a2.c
            @Override // java.lang.Runnable
            public final void run() {
                f.t(currentTimeMillis, t5);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(final long j5, final String str) {
        Intrinsics.checkNotNullParameter(str, "$activityName");
        if (f3747g == null) {
            f3747g = new m(Long.valueOf(j5), null, null, 4, null);
        }
        m mVar = f3747g;
        if (mVar != null) {
            mVar.k(Long.valueOf(j5));
        }
        if (f3746f.get() <= 0) {
            Runnable runnable = new Runnable() { // from class: a2.e
                @Override // java.lang.Runnable
                public final void run() {
                    f.u(j5, str);
                }
            };
            synchronized (f3745e) {
                f3744d = f3743c.schedule(runnable, f3741a.n(), TimeUnit.SECONDS);
                Unit unit = Unit.a;
            }
        }
        long j6 = f3750j;
        i.e(str, j6 > 0 ? (j5 - j6) / FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF : 0L);
        m mVar2 = f3747g;
        if (mVar2 != null) {
            mVar2.m();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(long j5, String str) {
        Intrinsics.checkNotNullParameter(str, "$activityName");
        if (f3747g == null) {
            f3747g = new m(Long.valueOf(j5), null, null, 4, null);
        }
        if (f3746f.get() <= 0) {
            n.e(str, f3747g, f3749i);
            m.f3777g.a();
            f3747g = null;
        }
        synchronized (f3745e) {
            f3744d = null;
            Unit unit = Unit.a;
        }
    }

    public static final void v(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        f3752l = new WeakReference(activity);
        f3746f.incrementAndGet();
        f3741a.k();
        final long currentTimeMillis = System.currentTimeMillis();
        f3750j = currentTimeMillis;
        final String t5 = W.t(activity);
        V1.e.l(activity);
        T1.b.d(activity);
        e2.e.h(activity);
        Y1.k.b();
        final Context applicationContext = activity.getApplicationContext();
        f3743c.execute(new Runnable() { // from class: a2.b
            @Override // java.lang.Runnable
            public final void run() {
                f.w(currentTimeMillis, t5, applicationContext);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(long j5, String str, Context context) {
        m mVar;
        Intrinsics.checkNotNullParameter(str, "$activityName");
        m mVar2 = f3747g;
        Long e5 = mVar2 != null ? mVar2.e() : null;
        if (f3747g == null) {
            f3747g = new m(Long.valueOf(j5), null, null, 4, null);
            String str2 = f3749i;
            Intrinsics.c(context);
            n.c(str, null, str2, context);
        } else if (e5 != null) {
            long longValue = j5 - e5.longValue();
            if (longValue > f3741a.n() * FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF) {
                n.e(str, f3747g, f3749i);
                String str3 = f3749i;
                Intrinsics.c(context);
                n.c(str, null, str3, context);
                f3747g = new m(Long.valueOf(j5), null, null, 4, null);
            } else if (longValue > 1000 && (mVar = f3747g) != null) {
                mVar.h();
            }
        }
        m mVar3 = f3747g;
        if (mVar3 != null) {
            mVar3.k(Long.valueOf(j5));
        }
        m mVar4 = f3747g;
        if (mVar4 != null) {
            mVar4.m();
        }
    }

    public static final void x(Application application, String str) {
        Intrinsics.checkNotNullParameter(application, "application");
        if (f3748h.compareAndSet(false, true)) {
            C2231s.a(C2231s.b.f22594f, new C2231s.a() { // from class: a2.a
                @Override // n2.C2231s.a
                public final void a(boolean z5) {
                    f.y(z5);
                }
            });
            f3749i = str;
            application.registerActivityLifecycleCallbacks(new a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(boolean z5) {
        if (z5) {
            V1.e.f();
        } else {
            V1.e.e();
        }
    }
}
