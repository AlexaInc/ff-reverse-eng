package x3;

/* renamed from: x3.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class ComponentCallbacks2C3420c implements android.app.Application.ActivityLifecycleCallbacks, android.content.ComponentCallbacks2 {

    /* renamed from: e, reason: collision with root package name */
    private static final x3.ComponentCallbacks2C3420c f32208e = new x3.ComponentCallbacks2C3420c();

    /* renamed from: a, reason: collision with root package name */
    private final java.util.concurrent.atomic.AtomicBoolean f32209a = new java.util.concurrent.atomic.AtomicBoolean();

    /* renamed from: b, reason: collision with root package name */
    private final java.util.concurrent.atomic.AtomicBoolean f32210b = new java.util.concurrent.atomic.AtomicBoolean();

    /* renamed from: c, reason: collision with root package name */
    private final java.util.ArrayList f32211c = new java.util.ArrayList();

    /* renamed from: d, reason: collision with root package name */
    private boolean f32212d = false;

    /* renamed from: x3.c$a */
    public interface a {
        void a(boolean z9);
    }

    private ComponentCallbacks2C3420c() {
    }

    public static x3.ComponentCallbacks2C3420c b() {
        return f32208e;
    }

    public static void c(android.app.Application application) {
        x3.ComponentCallbacks2C3420c componentCallbacks2C3420c = f32208e;
        synchronized (componentCallbacks2C3420c) {
            try {
                if (!componentCallbacks2C3420c.f32212d) {
                    application.registerActivityLifecycleCallbacks(componentCallbacks2C3420c);
                    application.registerComponentCallbacks(componentCallbacks2C3420c);
                    componentCallbacks2C3420c.f32212d = true;
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    private final void f(boolean z9) {
        synchronized (f32208e) {
            try {
                java.util.ArrayList arrayList = this.f32211c;
                int size = arrayList.size();
                int i9 = 0;
                while (i9 < size) {
                    java.lang.Object obj = arrayList.get(i9);
                    i9++;
                    ((x3.ComponentCallbacks2C3420c.a) obj).a(z9);
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public void a(x3.ComponentCallbacks2C3420c.a aVar) {
        synchronized (f32208e) {
            this.f32211c.add(aVar);
        }
    }

    public boolean d() {
        return this.f32209a.get();
    }

    public boolean e(boolean z9) {
        java.util.concurrent.atomic.AtomicBoolean atomicBoolean = this.f32210b;
        if (!atomicBoolean.get()) {
            if (com.google.android.gms.common.util.q.b()) {
                return z9;
            }
            android.app.ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new android.app.ActivityManager.RunningAppProcessInfo();
            android.app.ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (!atomicBoolean.getAndSet(true) && runningAppProcessInfo.importance > 100) {
                this.f32209a.set(true);
            }
        }
        return d();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(android.app.Activity activity, android.os.Bundle bundle) {
        java.util.concurrent.atomic.AtomicBoolean atomicBoolean = this.f32210b;
        boolean compareAndSet = this.f32209a.compareAndSet(true, false);
        atomicBoolean.set(true);
        if (compareAndSet) {
            f(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(android.app.Activity activity) {
        java.util.concurrent.atomic.AtomicBoolean atomicBoolean = this.f32210b;
        boolean compareAndSet = this.f32209a.compareAndSet(true, false);
        atomicBoolean.set(true);
        if (compareAndSet) {
            f(false);
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i9) {
        if (i9 == 20 && this.f32209a.compareAndSet(false, true)) {
            this.f32210b.set(true);
            f(true);
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(android.app.Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(android.app.Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(android.app.Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(android.app.Activity activity) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(android.content.res.Configuration configuration) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(android.app.Activity activity, android.os.Bundle bundle) {
    }
}
