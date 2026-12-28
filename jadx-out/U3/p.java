package U3;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class p {

    /* renamed from: g, reason: collision with root package name */
    private static final java.util.concurrent.atomic.AtomicReference f4942g = new java.util.concurrent.atomic.AtomicReference();

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f4943h = 0;

    /* renamed from: a, reason: collision with root package name */
    private final android.app.Application f4944a;

    /* renamed from: e, reason: collision with root package name */
    private java.lang.ref.WeakReference f4948e;

    /* renamed from: b, reason: collision with root package name */
    private final android.app.Application.ActivityLifecycleCallbacks f4945b = new U3.o(this, null);

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.Object f4946c = new java.lang.Object();

    /* renamed from: d, reason: collision with root package name */
    private final java.util.Set f4947d = java.util.Collections.newSetFromMap(new java.util.WeakHashMap());

    /* renamed from: f, reason: collision with root package name */
    private boolean f4949f = false;

    public p(android.app.Application application) {
        this.f4944a = application;
    }

    public static U3.p b(android.app.Application application) {
        z3.AbstractC3519k.l(application);
        java.util.concurrent.atomic.AtomicReference atomicReference = f4942g;
        U3.p pVar = (U3.p) atomicReference.get();
        if (pVar != null) {
            return pVar;
        }
        U3.p pVar2 = new U3.p(application);
        while (!k.b.a(atomicReference, null, pVar2) && atomicReference.get() == null) {
        }
        return (U3.p) f4942g.get();
    }

    static /* bridge */ /* synthetic */ void c(U3.p pVar, android.app.Activity activity) {
        synchronized (pVar.f4946c) {
            try {
                java.lang.ref.WeakReference weakReference = pVar.f4948e;
                if (weakReference == null) {
                    return;
                }
                if (weakReference.get() == activity) {
                    pVar.f4948e = null;
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    static /* bridge */ /* synthetic */ void d(U3.p pVar, android.app.Activity activity) {
        z3.AbstractC3519k.l(activity);
        synchronized (pVar.f4946c) {
            try {
                if (pVar.a() == activity) {
                    return;
                }
                pVar.f4948e = new java.lang.ref.WeakReference(activity);
                java.util.Iterator it = pVar.f4947d.iterator();
                while (it.hasNext()) {
                    ((U3.m) it.next()).a(activity);
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public final void f(U3.m mVar) {
        android.app.Activity a9 = a();
        if (a9 == null) {
            return;
        }
        mVar.a(a9);
    }

    public final android.app.Activity a() {
        android.app.Activity activity;
        synchronized (this.f4946c) {
            java.lang.ref.WeakReference weakReference = this.f4948e;
            activity = weakReference == null ? null : (android.app.Activity) weakReference.get();
        }
        return activity;
    }

    public final void e(final U3.m mVar) {
        z3.AbstractC3519k.l(mVar);
        synchronized (this.f4946c) {
            this.f4947d.add(mVar);
        }
        if (android.os.Looper.myLooper() == android.os.Looper.getMainLooper()) {
            f(mVar);
        } else {
            com.google.android.gms.tasks.AbstractC1788b.f19885a.execute(new java.lang.Runnable() { // from class: U3.l
                @Override // java.lang.Runnable
                public final void run() {
                    U3.p.this.f(mVar);
                }
            });
        }
    }

    public final void g() {
        synchronized (this.f4946c) {
            try {
                if (!this.f4949f) {
                    this.f4944a.registerActivityLifecycleCallbacks(this.f4945b);
                    this.f4949f = true;
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }
}
