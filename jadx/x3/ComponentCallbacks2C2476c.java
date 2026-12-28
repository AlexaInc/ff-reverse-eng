package x3;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: x3.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class ComponentCallbacks2C2476c implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {

    /* renamed from: e, reason: collision with root package name */
    private static final ComponentCallbacks2C2476c f23943e = new ComponentCallbacks2C2476c();

    /* renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f23944a = new AtomicBoolean();

    /* renamed from: b, reason: collision with root package name */
    private final AtomicBoolean f23945b = new AtomicBoolean();

    /* renamed from: c, reason: collision with root package name */
    private final ArrayList f23946c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    private boolean f23947d = false;

    /* renamed from: x3.c$a */
    public interface a {
        void a(boolean z5);
    }

    private ComponentCallbacks2C2476c() {
    }

    public static ComponentCallbacks2C2476c b() {
        return f23943e;
    }

    public static void c(Application application) {
        ComponentCallbacks2C2476c componentCallbacks2C2476c = f23943e;
        synchronized (componentCallbacks2C2476c) {
            try {
                if (!componentCallbacks2C2476c.f23947d) {
                    application.registerActivityLifecycleCallbacks(componentCallbacks2C2476c);
                    application.registerComponentCallbacks(componentCallbacks2C2476c);
                    componentCallbacks2C2476c.f23947d = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void f(boolean z5) {
        synchronized (f23943e) {
            try {
                ArrayList arrayList = this.f23946c;
                int size = arrayList.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList.get(i5);
                    i5++;
                    ((a) obj).a(z5);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(a aVar) {
        synchronized (f23943e) {
            this.f23946c.add(aVar);
        }
    }

    public boolean d() {
        return this.f23944a.get();
    }

    public boolean e(boolean z5) {
        AtomicBoolean atomicBoolean = this.f23945b;
        if (!atomicBoolean.get()) {
            if (com.google.android.gms.common.util.q.b()) {
                return z5;
            }
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (!atomicBoolean.getAndSet(true) && runningAppProcessInfo.importance > 100) {
                this.f23944a.set(true);
            }
        }
        return d();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        AtomicBoolean atomicBoolean = this.f23945b;
        boolean compareAndSet = this.f23944a.compareAndSet(true, false);
        atomicBoolean.set(true);
        if (compareAndSet) {
            f(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        AtomicBoolean atomicBoolean = this.f23945b;
        boolean compareAndSet = this.f23944a.compareAndSet(true, false);
        atomicBoolean.set(true);
        if (compareAndSet) {
            f(false);
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i5) {
        if (i5 == 20 && this.f23944a.compareAndSet(false, true)) {
            this.f23945b.set(true);
            f(true);
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
