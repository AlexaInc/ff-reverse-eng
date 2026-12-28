package U3;

import android.app.Activity;
import android.app.Application;
import android.os.Looper;
import com.google.android.gms.tasks.AbstractC1428b;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class p {

    /* renamed from: g, reason: collision with root package name */
    private static final AtomicReference f2881g = new AtomicReference();

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f2882h = 0;

    /* renamed from: a, reason: collision with root package name */
    private final Application f2883a;

    /* renamed from: e, reason: collision with root package name */
    private WeakReference f2887e;

    /* renamed from: b, reason: collision with root package name */
    private final Application.ActivityLifecycleCallbacks f2884b = new o(this, null);

    /* renamed from: c, reason: collision with root package name */
    private final Object f2885c = new Object();

    /* renamed from: d, reason: collision with root package name */
    private final Set f2886d = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: f, reason: collision with root package name */
    private boolean f2888f = false;

    public p(Application application) {
        this.f2883a = application;
    }

    public static p b(Application application) {
        AbstractC2546k.l(application);
        AtomicReference atomicReference = f2881g;
        p pVar = (p) atomicReference.get();
        if (pVar != null) {
            return pVar;
        }
        p pVar2 = new p(application);
        while (!k.b.a(atomicReference, null, pVar2) && atomicReference.get() == null) {
        }
        return (p) f2881g.get();
    }

    static /* bridge */ /* synthetic */ void c(p pVar, Activity activity) {
        synchronized (pVar.f2885c) {
            try {
                WeakReference weakReference = pVar.f2887e;
                if (weakReference == null) {
                    return;
                }
                if (weakReference.get() == activity) {
                    pVar.f2887e = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static /* bridge */ /* synthetic */ void d(p pVar, Activity activity) {
        AbstractC2546k.l(activity);
        synchronized (pVar.f2885c) {
            try {
                if (pVar.a() == activity) {
                    return;
                }
                pVar.f2887e = new WeakReference(activity);
                Iterator it = pVar.f2886d.iterator();
                while (it.hasNext()) {
                    ((m) it.next()).a(activity);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public final void f(m mVar) {
        Activity a5 = a();
        if (a5 == null) {
            return;
        }
        mVar.a(a5);
    }

    public final Activity a() {
        Activity activity;
        synchronized (this.f2885c) {
            WeakReference weakReference = this.f2887e;
            activity = weakReference == null ? null : (Activity) weakReference.get();
        }
        return activity;
    }

    public final void e(final m mVar) {
        AbstractC2546k.l(mVar);
        synchronized (this.f2885c) {
            this.f2886d.add(mVar);
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            f(mVar);
        } else {
            AbstractC1428b.f16802a.execute(new Runnable() { // from class: U3.l
                @Override // java.lang.Runnable
                public final void run() {
                    p.this.f(mVar);
                }
            });
        }
    }

    public final void g() {
        synchronized (this.f2885c) {
            try {
                if (!this.f2888f) {
                    this.f2883a.registerActivityLifecycleCallbacks(this.f2884b);
                    this.f2888f = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
