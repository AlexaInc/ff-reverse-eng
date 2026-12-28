package Q0;

/* renamed from: Q0.t, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class C0601t implements X0.a {

    /* renamed from: l, reason: collision with root package name */
    private static final java.lang.String f3479l = P0.AbstractC0581u.i("Processor");

    /* renamed from: b, reason: collision with root package name */
    private android.content.Context f3481b;

    /* renamed from: c, reason: collision with root package name */
    private androidx.work.a f3482c;

    /* renamed from: d, reason: collision with root package name */
    private a1.c f3483d;

    /* renamed from: e, reason: collision with root package name */
    private androidx.work.impl.WorkDatabase f3484e;

    /* renamed from: g, reason: collision with root package name */
    private java.util.Map f3486g = new java.util.HashMap();

    /* renamed from: f, reason: collision with root package name */
    private java.util.Map f3485f = new java.util.HashMap();

    /* renamed from: i, reason: collision with root package name */
    private java.util.Set f3488i = new java.util.HashSet();

    /* renamed from: j, reason: collision with root package name */
    private final java.util.List f3489j = new java.util.ArrayList();

    /* renamed from: a, reason: collision with root package name */
    private android.os.PowerManager.WakeLock f3480a = null;

    /* renamed from: k, reason: collision with root package name */
    private final java.lang.Object f3490k = new java.lang.Object();

    /* renamed from: h, reason: collision with root package name */
    private java.util.Map f3487h = new java.util.HashMap();

    public C0601t(android.content.Context context, androidx.work.a aVar, a1.c cVar, androidx.work.impl.WorkDatabase workDatabase) {
        this.f3481b = context;
        this.f3482c = aVar;
        this.f3483d = cVar;
        this.f3484e = workDatabase;
    }

    public static /* synthetic */ Y0.w b(Q0.C0601t c0601t, java.util.ArrayList arrayList, java.lang.String str) {
        arrayList.addAll(c0601t.f3484e.L().a(str));
        return c0601t.f3484e.K().r(str);
    }

    public static /* synthetic */ void c(Q0.C0601t c0601t, Y0.n nVar, boolean z9) {
        synchronized (c0601t.f3490k) {
            try {
                java.util.Iterator it = c0601t.f3489j.iterator();
                while (it.hasNext()) {
                    ((Q0.InterfaceC0588f) it.next()).a(nVar, z9);
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ void d(Q0.C0601t c0601t, Y4.d dVar, Q0.X x9) {
        boolean z9;
        c0601t.getClass();
        try {
            z9 = ((java.lang.Boolean) dVar.get()).booleanValue();
        } catch (java.lang.InterruptedException | java.util.concurrent.ExecutionException unused) {
            z9 = true;
        }
        c0601t.l(x9, z9);
    }

    private Q0.X f(java.lang.String str) {
        Q0.X x9 = (Q0.X) this.f3485f.remove(str);
        boolean z9 = x9 != null;
        if (!z9) {
            x9 = (Q0.X) this.f3486g.remove(str);
        }
        this.f3487h.remove(str);
        if (z9) {
            r();
        }
        return x9;
    }

    private Q0.X h(java.lang.String str) {
        Q0.X x9 = (Q0.X) this.f3485f.get(str);
        return x9 == null ? (Q0.X) this.f3486g.get(str) : x9;
    }

    private static boolean i(java.lang.String str, Q0.X x9, int i9) {
        if (x9 == null) {
            P0.AbstractC0581u.e().a(f3479l, "WorkerWrapper could not be found for " + str);
            return false;
        }
        x9.o(i9);
        P0.AbstractC0581u.e().a(f3479l, "WorkerWrapper interrupted for " + str);
        return true;
    }

    private void l(Q0.X x9, boolean z9) {
        synchronized (this.f3490k) {
            try {
                Y0.n l9 = x9.l();
                java.lang.String b9 = l9.b();
                if (h(b9) == x9) {
                    f(b9);
                }
                P0.AbstractC0581u.e().a(f3479l, getClass().getSimpleName() + " " + b9 + " executed; reschedule = " + z9);
                java.util.Iterator it = this.f3489j.iterator();
                while (it.hasNext()) {
                    ((Q0.InterfaceC0588f) it.next()).a(l9, z9);
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    private void n(final Y0.n nVar, final boolean z9) {
        this.f3483d.b().execute(new java.lang.Runnable() { // from class: Q0.s
            @Override // java.lang.Runnable
            public final void run() {
                Q0.C0601t.c(Q0.C0601t.this, nVar, z9);
            }
        });
    }

    private void r() {
        synchronized (this.f3490k) {
            try {
                if (this.f3485f.isEmpty()) {
                    try {
                        this.f3481b.startService(androidx.work.impl.foreground.a.g(this.f3481b));
                    } catch (java.lang.Throwable th) {
                        P0.AbstractC0581u.e().d(f3479l, "Unable to stop foreground service", th);
                    }
                    android.os.PowerManager.WakeLock wakeLock = this.f3480a;
                    if (wakeLock != null) {
                        wakeLock.release();
                        this.f3480a = null;
                    }
                }
            } catch (java.lang.Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // X0.a
    public void a(java.lang.String str, P0.C0571j c0571j) {
        synchronized (this.f3490k) {
            try {
                P0.AbstractC0581u.e().f(f3479l, "Moving WorkSpec (" + str + ") to the foreground");
                Q0.X x9 = (Q0.X) this.f3486g.remove(str);
                if (x9 != null) {
                    if (this.f3480a == null) {
                        android.os.PowerManager.WakeLock b9 = Z0.E.b(this.f3481b, "ProcessorForegroundLck");
                        this.f3480a = b9;
                        b9.acquire();
                    }
                    this.f3485f.put(str, x9);
                    androidx.core.content.b.r(this.f3481b, androidx.work.impl.foreground.a.f(this.f3481b, x9.l(), c0571j));
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public void e(Q0.InterfaceC0588f interfaceC0588f) {
        synchronized (this.f3490k) {
            this.f3489j.add(interfaceC0588f);
        }
    }

    public Y0.w g(java.lang.String str) {
        synchronized (this.f3490k) {
            try {
                Q0.X h9 = h(str);
                if (h9 == null) {
                    return null;
                }
                return h9.m();
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public boolean j(java.lang.String str) {
        boolean contains;
        synchronized (this.f3490k) {
            contains = this.f3488i.contains(str);
        }
        return contains;
    }

    public boolean k(java.lang.String str) {
        boolean z9;
        synchronized (this.f3490k) {
            z9 = h(str) != null;
        }
        return z9;
    }

    public void m(Q0.InterfaceC0588f interfaceC0588f) {
        synchronized (this.f3490k) {
            this.f3489j.remove(interfaceC0588f);
        }
    }

    public boolean o(Q0.C0606y c0606y) {
        return p(c0606y, null);
    }

    public boolean p(Q0.C0606y c0606y, androidx.work.WorkerParameters.a aVar) {
        java.lang.Throwable th;
        Y0.n a9 = c0606y.a();
        final java.lang.String b9 = a9.b();
        final java.util.ArrayList arrayList = new java.util.ArrayList();
        Y0.w wVar = (Y0.w) this.f3484e.B(new java.util.concurrent.Callable() { // from class: Q0.q
            @Override // java.util.concurrent.Callable
            public final java.lang.Object call() {
                return Q0.C0601t.b(Q0.C0601t.this, arrayList, b9);
            }
        });
        if (wVar == null) {
            P0.AbstractC0581u.e().k(f3479l, "Didn't find WorkSpec for id " + a9);
            n(a9, false);
            return false;
        }
        synchronized (this.f3490k) {
            try {
                try {
                } catch (java.lang.Throwable th2) {
                    th = th2;
                    th = th;
                    throw th;
                }
            } catch (java.lang.Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
            try {
                if (k(b9)) {
                    java.util.Set set = (java.util.Set) this.f3487h.get(b9);
                    if (((Q0.C0606y) set.iterator().next()).a().a() == a9.a()) {
                        set.add(c0606y);
                        P0.AbstractC0581u.e().a(f3479l, "Work " + a9 + " is already enqueued for processing");
                    } else {
                        n(a9, false);
                    }
                    return false;
                }
                if (wVar.f() != a9.a()) {
                    n(a9, false);
                    return false;
                }
                final Q0.X a10 = new Q0.X.a(this.f3481b, this.f3482c, this.f3483d, this, this.f3484e, wVar, arrayList).k(aVar).a();
                final Y4.d q9 = a10.q();
                q9.a(new java.lang.Runnable() { // from class: Q0.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        Q0.C0601t.d(Q0.C0601t.this, q9, a10);
                    }
                }, this.f3483d.b());
                this.f3486g.put(b9, a10);
                java.util.HashSet hashSet = new java.util.HashSet();
                hashSet.add(c0606y);
                this.f3487h.put(b9, hashSet);
                P0.AbstractC0581u.e().a(f3479l, getClass().getSimpleName() + ": processing " + a9);
                return true;
            } catch (java.lang.Throwable th4) {
                th = th4;
                throw th;
            }
        }
    }

    public boolean q(java.lang.String str, int i9) {
        Q0.X f9;
        synchronized (this.f3490k) {
            P0.AbstractC0581u.e().a(f3479l, "Processor cancelling " + str);
            this.f3488i.add(str);
            f9 = f(str);
        }
        return i(str, f9, i9);
    }

    public boolean s(Q0.C0606y c0606y, int i9) {
        Q0.X f9;
        java.lang.String b9 = c0606y.a().b();
        synchronized (this.f3490k) {
            f9 = f(b9);
        }
        return i(b9, f9, i9);
    }

    public boolean t(Q0.C0606y c0606y, int i9) {
        java.lang.String b9 = c0606y.a().b();
        synchronized (this.f3490k) {
            try {
                if (this.f3485f.get(b9) == null) {
                    java.util.Set set = (java.util.Set) this.f3487h.get(b9);
                    if (set != null && set.contains(c0606y)) {
                        return i(b9, f(b9), i9);
                    }
                    return false;
                }
                P0.AbstractC0581u.e().a(f3479l, "Ignored stopWork. WorkerWrapper " + b9 + " is in foreground");
                return false;
            } finally {
            }
        }
    }
}
