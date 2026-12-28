package androidx.core.app;

import android.app.Activity;
import android.app.Application;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class d {

    /* renamed from: a, reason: collision with root package name */
    protected static final Class f6118a;

    /* renamed from: b, reason: collision with root package name */
    protected static final Field f6119b;

    /* renamed from: c, reason: collision with root package name */
    protected static final Field f6120c;

    /* renamed from: d, reason: collision with root package name */
    protected static final Method f6121d;

    /* renamed from: e, reason: collision with root package name */
    protected static final Method f6122e;

    /* renamed from: f, reason: collision with root package name */
    protected static final Method f6123f;

    /* renamed from: g, reason: collision with root package name */
    private static final Handler f6124g = new Handler(Looper.getMainLooper());

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ C0093d f6125a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f6126b;

        a(C0093d c0093d, Object obj) {
            this.f6125a = c0093d;
            this.f6126b = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f6125a.f6131a = this.f6126b;
        }
    }

    class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Application f6127a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ C0093d f6128b;

        b(Application application, C0093d c0093d) {
            this.f6127a = application;
            this.f6128b = c0093d;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f6127a.unregisterActivityLifecycleCallbacks(this.f6128b);
        }
    }

    class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f6129a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f6130b;

        c(Object obj, Object obj2) {
            this.f6129a = obj;
            this.f6130b = obj2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Method method = d.f6121d;
                if (method != null) {
                    method.invoke(this.f6129a, this.f6130b, Boolean.FALSE, "AppCompat recreation");
                } else {
                    d.f6122e.invoke(this.f6129a, this.f6130b, Boolean.FALSE);
                }
            } catch (RuntimeException e5) {
                if (e5.getClass() == RuntimeException.class && e5.getMessage() != null && e5.getMessage().startsWith("Unable to stop")) {
                    throw e5;
                }
            } catch (Throwable th) {
                Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th);
            }
        }
    }

    /* renamed from: androidx.core.app.d$d, reason: collision with other inner class name */
    private static final class C0093d implements Application.ActivityLifecycleCallbacks {

        /* renamed from: a, reason: collision with root package name */
        Object f6131a;

        /* renamed from: b, reason: collision with root package name */
        private Activity f6132b;

        /* renamed from: c, reason: collision with root package name */
        private final int f6133c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f6134d = false;

        /* renamed from: e, reason: collision with root package name */
        private boolean f6135e = false;

        /* renamed from: f, reason: collision with root package name */
        private boolean f6136f = false;

        C0093d(Activity activity) {
            this.f6132b = activity;
            this.f6133c = activity.hashCode();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (this.f6132b == activity) {
                this.f6132b = null;
                this.f6135e = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (!this.f6135e || this.f6136f || this.f6134d || !d.h(this.f6131a, this.f6133c, activity)) {
                return;
            }
            this.f6136f = true;
            this.f6131a = null;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            if (this.f6132b == activity) {
                this.f6134d = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }
    }

    static {
        Class a5 = a();
        f6118a = a5;
        f6119b = b();
        f6120c = f();
        f6121d = d(a5);
        f6122e = c(a5);
        f6123f = e(a5);
    }

    private static Class a() {
        try {
            return Class.forName("android.app.ActivityThread");
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Field b() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mMainThread");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method c(Class cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method d(Class cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE, String.class);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method e(Class cls) {
        if (g() && cls != null) {
            try {
                Class<?> cls2 = Boolean.TYPE;
                Method declaredMethod = cls.getDeclaredMethod("requestRelaunchActivity", IBinder.class, List.class, List.class, Integer.TYPE, cls2, Configuration.class, Configuration.class, cls2, cls2);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    private static Field f() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mToken");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static boolean g() {
        int i5 = Build.VERSION.SDK_INT;
        return i5 == 26 || i5 == 27;
    }

    protected static boolean h(Object obj, int i5, Activity activity) {
        try {
            Object obj2 = f6120c.get(activity);
            if (obj2 == obj && activity.hashCode() == i5) {
                f6124g.postAtFrontOfQueue(new c(f6119b.get(activity), obj2));
                return true;
            }
            return false;
        } catch (Throwable th) {
            Log.e("ActivityRecreator", "Exception while fetching field values", th);
            return false;
        }
    }

    static boolean i(Activity activity) {
        Object obj;
        if (Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
            return true;
        }
        if (g() && f6123f == null) {
            return false;
        }
        if (f6122e == null && f6121d == null) {
            return false;
        }
        try {
            Object obj2 = f6120c.get(activity);
            if (obj2 == null || (obj = f6119b.get(activity)) == null) {
                return false;
            }
            Application application = activity.getApplication();
            C0093d c0093d = new C0093d(activity);
            application.registerActivityLifecycleCallbacks(c0093d);
            Handler handler = f6124g;
            handler.post(new a(c0093d, obj2));
            try {
                if (g()) {
                    Method method = f6123f;
                    Boolean bool = Boolean.FALSE;
                    method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                } else {
                    activity.recreate();
                }
                handler.post(new b(application, c0093d));
                return true;
            } catch (Throwable th) {
                f6124g.post(new b(application, c0093d));
                throw th;
            }
        } catch (Throwable unused) {
            return false;
        }
    }
}
