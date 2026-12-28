package com.google.android.gms.common.api.internal;

@com.google.android.gms.common.annotation.KeepName
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class BasePendingResult<R extends w3.i> extends w3.AbstractC3364e {

    /* renamed from: m, reason: collision with root package name */
    static final java.lang.ThreadLocal f15821m = new com.google.android.gms.common.api.internal.b();

    /* renamed from: b, reason: collision with root package name */
    protected final com.google.android.gms.common.api.internal.BasePendingResult.a f15823b;

    /* renamed from: c, reason: collision with root package name */
    protected final java.lang.ref.WeakReference f15824c;

    /* renamed from: g, reason: collision with root package name */
    private w3.i f15828g;

    /* renamed from: h, reason: collision with root package name */
    private com.google.android.gms.common.api.Status f15829h;

    /* renamed from: i, reason: collision with root package name */
    private volatile boolean f15830i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f15831j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f15832k;

    @com.google.android.gms.common.annotation.KeepName
    private com.google.android.gms.common.api.internal.c resultGuardian;

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Object f15822a = new java.lang.Object();

    /* renamed from: d, reason: collision with root package name */
    private final java.util.concurrent.CountDownLatch f15825d = new java.util.concurrent.CountDownLatch(1);

    /* renamed from: e, reason: collision with root package name */
    private final java.util.ArrayList f15826e = new java.util.ArrayList();

    /* renamed from: f, reason: collision with root package name */
    private final java.util.concurrent.atomic.AtomicReference f15827f = new java.util.concurrent.atomic.AtomicReference();

    /* renamed from: l, reason: collision with root package name */
    private boolean f15833l = false;

    public static class a extends d4.g {
        public a(android.os.Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(android.os.Message message) {
            int i9 = message.what;
            if (i9 == 1) {
                android.util.Pair pair = (android.util.Pair) message.obj;
                android.support.v4.media.session.b.a(pair.first);
                w3.i iVar = (w3.i) pair.second;
                try {
                    throw null;
                } catch (java.lang.RuntimeException e9) {
                    com.google.android.gms.common.api.internal.BasePendingResult.m(iVar);
                    throw e9;
                }
            }
            if (i9 == 2) {
                ((com.google.android.gms.common.api.internal.BasePendingResult) message.obj).f(com.google.android.gms.common.api.Status.f15805i);
                return;
            }
            android.util.Log.wtf("BasePendingResult", "Don't know how to handle message: " + i9, new java.lang.Exception());
        }
    }

    protected BasePendingResult(com.google.android.gms.common.api.c cVar) {
        this.f15823b = new com.google.android.gms.common.api.internal.BasePendingResult.a(cVar != null ? cVar.d() : android.os.Looper.getMainLooper());
        this.f15824c = new java.lang.ref.WeakReference(cVar);
    }

    private final w3.i i() {
        w3.i iVar;
        synchronized (this.f15822a) {
            z3.AbstractC3519k.q(!this.f15830i, "Result has already been consumed.");
            z3.AbstractC3519k.q(g(), "Result is not ready.");
            iVar = this.f15828g;
            this.f15828g = null;
            this.f15830i = true;
        }
        android.support.v4.media.session.b.a(this.f15827f.getAndSet(null));
        return (w3.i) z3.AbstractC3519k.l(iVar);
    }

    private final void j(w3.i iVar) {
        this.f15828g = iVar;
        this.f15829h = iVar.getStatus();
        this.f15825d.countDown();
        if (!this.f15831j && (this.f15828g instanceof w3.g)) {
            this.resultGuardian = new com.google.android.gms.common.api.internal.c(this, null);
        }
        java.util.ArrayList arrayList = this.f15826e;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((w3.AbstractC3364e.a) arrayList.get(i9)).a(this.f15829h);
        }
        this.f15826e.clear();
    }

    public static void m(w3.i iVar) {
        if (iVar instanceof w3.g) {
            try {
                ((w3.g) iVar).release();
            } catch (java.lang.RuntimeException e9) {
                android.util.Log.w("BasePendingResult", "Unable to release ".concat(java.lang.String.valueOf(iVar)), e9);
            }
        }
    }

    @Override // w3.AbstractC3364e
    public final void c(w3.AbstractC3364e.a aVar) {
        z3.AbstractC3519k.b(aVar != null, "Callback cannot be null.");
        synchronized (this.f15822a) {
            try {
                if (g()) {
                    aVar.a(this.f15829h);
                } else {
                    this.f15826e.add(aVar);
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    @Override // w3.AbstractC3364e
    public final w3.i d(long j9, java.util.concurrent.TimeUnit timeUnit) {
        if (j9 > 0) {
            z3.AbstractC3519k.k("await must not be called on the UI thread when time is greater than zero.");
        }
        z3.AbstractC3519k.q(!this.f15830i, "Result has already been consumed.");
        z3.AbstractC3519k.q(true, "Cannot await if then() has been called.");
        try {
            if (!this.f15825d.await(j9, timeUnit)) {
                f(com.google.android.gms.common.api.Status.f15805i);
            }
        } catch (java.lang.InterruptedException unused) {
            f(com.google.android.gms.common.api.Status.f15803g);
        }
        z3.AbstractC3519k.q(g(), "Result is not ready.");
        return i();
    }

    protected abstract w3.i e(com.google.android.gms.common.api.Status status);

    public final void f(com.google.android.gms.common.api.Status status) {
        synchronized (this.f15822a) {
            try {
                if (!g()) {
                    h(e(status));
                    this.f15832k = true;
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public final boolean g() {
        return this.f15825d.getCount() == 0;
    }

    public final void h(w3.i iVar) {
        synchronized (this.f15822a) {
            try {
                if (this.f15832k || this.f15831j) {
                    m(iVar);
                    return;
                }
                g();
                z3.AbstractC3519k.q(!g(), "Results have already been set");
                z3.AbstractC3519k.q(!this.f15830i, "Result has already been consumed");
                j(iVar);
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public final void l() {
        boolean z9 = true;
        if (!this.f15833l && !((java.lang.Boolean) f15821m.get()).booleanValue()) {
            z9 = false;
        }
        this.f15833l = z9;
    }
}
