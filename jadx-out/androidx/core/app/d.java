package androidx.core.app;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class d {

    /* renamed from: a, reason: collision with root package name */
    protected static final java.lang.Class f9084a;

    /* renamed from: b, reason: collision with root package name */
    protected static final java.lang.reflect.Field f9085b;

    /* renamed from: c, reason: collision with root package name */
    protected static final java.lang.reflect.Field f9086c;

    /* renamed from: d, reason: collision with root package name */
    protected static final java.lang.reflect.Method f9087d;

    /* renamed from: e, reason: collision with root package name */
    protected static final java.lang.reflect.Method f9088e;

    /* renamed from: f, reason: collision with root package name */
    protected static final java.lang.reflect.Method f9089f;

    /* renamed from: g, reason: collision with root package name */
    private static final android.os.Handler f9090g = new android.os.Handler(android.os.Looper.getMainLooper());

    class a implements java.lang.Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.core.app.d.C0157d f9091a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ java.lang.Object f9092b;

        a(androidx.core.app.d.C0157d c0157d, java.lang.Object obj) {
            this.f9091a = c0157d;
            this.f9092b = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f9091a.f9097a = this.f9092b;
        }
    }

    class b implements java.lang.Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ android.app.Application f9093a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.core.app.d.C0157d f9094b;

        b(android.app.Application application, androidx.core.app.d.C0157d c0157d) {
            this.f9093a = application;
            this.f9094b = c0157d;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f9093a.unregisterActivityLifecycleCallbacks(this.f9094b);
        }
    }

    class c implements java.lang.Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ java.lang.Object f9095a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ java.lang.Object f9096b;

        c(java.lang.Object obj, java.lang.Object obj2) {
            this.f9095a = obj;
            this.f9096b = obj2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                java.lang.reflect.Method method = androidx.core.app.d.f9087d;
                if (method != null) {
                    method.invoke(this.f9095a, this.f9096b, java.lang.Boolean.FALSE, "AppCompat recreation");
                } else {
                    androidx.core.app.d.f9088e.invoke(this.f9095a, this.f9096b, java.lang.Boolean.FALSE);
                }
            } catch (java.lang.RuntimeException e9) {
                if (e9.getClass() == java.lang.RuntimeException.class && e9.getMessage() != null && e9.getMessage().startsWith("Unable to stop")) {
                    throw e9;
                }
            } catch (java.lang.Throwable th) {
                android.util.Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th);
            }
        }
    }

    /* renamed from: androidx.core.app.d$d, reason: collision with other inner class name */
    private static final class C0157d implements android.app.Application.ActivityLifecycleCallbacks {

        /* renamed from: a, reason: collision with root package name */
        java.lang.Object f9097a;

        /* renamed from: b, reason: collision with root package name */
        private android.app.Activity f9098b;

        /* renamed from: c, reason: collision with root package name */
        private final int f9099c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f9100d = false;

        /* renamed from: e, reason: collision with root package name */
        private boolean f9101e = false;

        /* renamed from: f, reason: collision with root package name */
        private boolean f9102f = false;

        C0157d(android.app.Activity activity) {
            this.f9098b = activity;
            this.f9099c = activity.hashCode();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(android.app.Activity activity, android.os.Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(android.app.Activity activity) {
            if (this.f9098b == activity) {
                this.f9098b = null;
                this.f9101e = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(android.app.Activity activity) {
            if (!this.f9101e || this.f9102f || this.f9100d || !androidx.core.app.d.h(this.f9097a, this.f9099c, activity)) {
                return;
            }
            this.f9102f = true;
            this.f9097a = null;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(android.app.Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(android.app.Activity activity, android.os.Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(android.app.Activity activity) {
            if (this.f9098b == activity) {
                this.f9100d = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(android.app.Activity activity) {
        }
    }

    static {
        java.lang.Class a9 = a();
        f9084a = a9;
        f9085b = b();
        f9086c = f();
        f9087d = d(a9);
        f9088e = c(a9);
        f9089f = e(a9);
    }

    private static java.lang.Class a() {
        try {
            return java.lang.Class.forName("android.app.ActivityThread");
        } catch (java.lang.Throwable unused) {
            return null;
        }
    }

    private static java.lang.reflect.Field b() {
        try {
            java.lang.reflect.Field declaredField = android.app.Activity.class.getDeclaredField("mMainThread");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (java.lang.Throwable unused) {
            return null;
        }
    }

    private static java.lang.reflect.Method c(java.lang.Class cls) {
        if (cls == null) {
            return null;
        }
        try {
            java.lang.reflect.Method declaredMethod = cls.getDeclaredMethod("performStopActivity", android.os.IBinder.class, java.lang.Boolean.TYPE);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (java.lang.Throwable unused) {
            return null;
        }
    }

    private static java.lang.reflect.Method d(java.lang.Class cls) {
        if (cls == null) {
            return null;
        }
        try {
            java.lang.reflect.Method declaredMethod = cls.getDeclaredMethod("performStopActivity", android.os.IBinder.class, java.lang.Boolean.TYPE, java.lang.String.class);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (java.lang.Throwable unused) {
            return null;
        }
    }

    private static java.lang.reflect.Method e(java.lang.Class cls) {
        if (g() && cls != null) {
            try {
                java.lang.Class<?> cls2 = java.lang.Boolean.TYPE;
                java.lang.reflect.Method declaredMethod = cls.getDeclaredMethod("requestRelaunchActivity", android.os.IBinder.class, java.util.List.class, java.util.List.class, java.lang.Integer.TYPE, cls2, android.content.res.Configuration.class, android.content.res.Configuration.class, cls2, cls2);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            } catch (java.lang.Throwable unused) {
            }
        }
        return null;
    }

    private static java.lang.reflect.Field f() {
        try {
            java.lang.reflect.Field declaredField = android.app.Activity.class.getDeclaredField("mToken");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (java.lang.Throwable unused) {
            return null;
        }
    }

    private static boolean g() {
        int i9 = android.os.Build.VERSION.SDK_INT;
        return i9 == 26 || i9 == 27;
    }

    protected static boolean h(java.lang.Object obj, int i9, android.app.Activity activity) {
        try {
            java.lang.Object obj2 = f9086c.get(activity);
            if (obj2 == obj && activity.hashCode() == i9) {
                f9090g.postAtFrontOfQueue(new androidx.core.app.d.c(f9085b.get(activity), obj2));
                return true;
            }
            return false;
        } catch (java.lang.Throwable th) {
            android.util.Log.e("ActivityRecreator", "Exception while fetching field values", th);
            return false;
        }
    }

    static boolean i(android.app.Activity activity) {
        java.lang.Object obj;
        if (android.os.Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
            return true;
        }
        if (g() && f9089f == null) {
            return false;
        }
        if (f9088e == null && f9087d == null) {
            return false;
        }
        try {
            java.lang.Object obj2 = f9086c.get(activity);
            if (obj2 == null || (obj = f9085b.get(activity)) == null) {
                return false;
            }
            android.app.Application application = activity.getApplication();
            androidx.core.app.d.C0157d c0157d = new androidx.core.app.d.C0157d(activity);
            application.registerActivityLifecycleCallbacks(c0157d);
            android.os.Handler handler = f9090g;
            handler.post(new androidx.core.app.d.a(c0157d, obj2));
            try {
                if (g()) {
                    java.lang.reflect.Method method = f9089f;
                    java.lang.Boolean bool = java.lang.Boolean.FALSE;
                    method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                } else {
                    activity.recreate();
                }
                handler.post(new androidx.core.app.d.b(application, c0157d));
                return true;
            } catch (java.lang.Throwable th) {
                f9090g.post(new androidx.core.app.d.b(application, c0157d));
                throw th;
            }
        } catch (java.lang.Throwable unused) {
            return false;
        }
    }
}
