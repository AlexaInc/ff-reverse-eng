package com.google.android.gms.measurement.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class U2 extends com.google.android.gms.measurement.internal.AbstractC1756v3 {

    /* renamed from: l, reason: collision with root package name */
    private static final java.util.concurrent.atomic.AtomicLong f19038l = new java.util.concurrent.atomic.AtomicLong(Long.MIN_VALUE);

    /* renamed from: c, reason: collision with root package name */
    private com.google.android.gms.measurement.internal.T2 f19039c;

    /* renamed from: d, reason: collision with root package name */
    private com.google.android.gms.measurement.internal.T2 f19040d;

    /* renamed from: e, reason: collision with root package name */
    private final java.util.concurrent.PriorityBlockingQueue f19041e;

    /* renamed from: f, reason: collision with root package name */
    private final java.util.concurrent.BlockingQueue f19042f;

    /* renamed from: g, reason: collision with root package name */
    private final java.lang.Thread.UncaughtExceptionHandler f19043g;

    /* renamed from: h, reason: collision with root package name */
    private final java.lang.Thread.UncaughtExceptionHandler f19044h;

    /* renamed from: i, reason: collision with root package name */
    private final java.lang.Object f19045i;

    /* renamed from: j, reason: collision with root package name */
    private final java.util.concurrent.Semaphore f19046j;

    /* renamed from: k, reason: collision with root package name */
    private volatile boolean f19047k;

    U2(com.google.android.gms.measurement.internal.X2 x22) {
        super(x22);
        this.f19045i = new java.lang.Object();
        this.f19046j = new java.util.concurrent.Semaphore(2);
        this.f19041e = new java.util.concurrent.PriorityBlockingQueue();
        this.f19042f = new java.util.concurrent.LinkedBlockingQueue();
        this.f19043g = new com.google.android.gms.measurement.internal.R2(this, "Thread death: Uncaught exception on worker thread");
        this.f19044h = new com.google.android.gms.measurement.internal.R2(this, "Thread death: Uncaught exception on network thread");
    }

    static /* bridge */ /* synthetic */ boolean C(com.google.android.gms.measurement.internal.U2 u22) {
        boolean z9 = u22.f19047k;
        return false;
    }

    private final void F(com.google.android.gms.measurement.internal.S2 s22) {
        synchronized (this.f19045i) {
            try {
                java.util.concurrent.PriorityBlockingQueue priorityBlockingQueue = this.f19041e;
                priorityBlockingQueue.add(s22);
                com.google.android.gms.measurement.internal.T2 t22 = this.f19039c;
                if (t22 == null) {
                    com.google.android.gms.measurement.internal.T2 t23 = new com.google.android.gms.measurement.internal.T2(this, "Measurement Worker", priorityBlockingQueue);
                    this.f19039c = t23;
                    t23.setUncaughtExceptionHandler(this.f19043g);
                    this.f19039c.start();
                } else {
                    t22.a();
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public final void A(java.lang.Runnable runnable) {
        k();
        z3.AbstractC3519k.l(runnable);
        F(new com.google.android.gms.measurement.internal.S2(this, runnable, false, "Task exception on worker thread"));
    }

    public final void B(java.lang.Runnable runnable) {
        k();
        z3.AbstractC3519k.l(runnable);
        F(new com.google.android.gms.measurement.internal.S2(this, runnable, true, "Task exception on worker thread"));
    }

    public final boolean D() {
        return java.lang.Thread.currentThread() == this.f19040d;
    }

    public final boolean E() {
        return java.lang.Thread.currentThread() == this.f19039c;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1749u3
    public final void g() {
        if (java.lang.Thread.currentThread() != this.f19040d) {
            throw new java.lang.IllegalStateException("Call expected from network thread");
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1749u3
    public final void h() {
        if (java.lang.Thread.currentThread() != this.f19039c) {
            throw new java.lang.IllegalStateException("Call expected from worker thread");
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1756v3
    protected final boolean j() {
        return false;
    }

    final java.lang.Object r(java.util.concurrent.atomic.AtomicReference atomicReference, long j9, java.lang.String str, java.lang.Runnable runnable) {
        synchronized (atomicReference) {
            this.f19700a.f().A(runnable);
            try {
                atomicReference.wait(j9);
            } catch (java.lang.InterruptedException unused) {
                this.f19700a.b().w().a("Interrupted waiting for " + str);
                return null;
            }
        }
        java.lang.Object obj = atomicReference.get();
        if (obj == null) {
            this.f19700a.b().w().a("Timed out waiting for ".concat(str));
        }
        return obj;
    }

    public final java.util.concurrent.Future s(java.util.concurrent.Callable callable) {
        k();
        z3.AbstractC3519k.l(callable);
        com.google.android.gms.measurement.internal.S2 s22 = new com.google.android.gms.measurement.internal.S2(this, callable, false, "Task exception on worker thread");
        if (java.lang.Thread.currentThread() != this.f19039c) {
            F(s22);
            return s22;
        }
        if (!this.f19041e.isEmpty()) {
            this.f19700a.b().w().a("Callable skipped the worker queue.");
        }
        s22.run();
        return s22;
    }

    public final java.util.concurrent.Future t(java.util.concurrent.Callable callable) {
        k();
        z3.AbstractC3519k.l(callable);
        com.google.android.gms.measurement.internal.S2 s22 = new com.google.android.gms.measurement.internal.S2(this, callable, true, "Task exception on worker thread");
        if (java.lang.Thread.currentThread() == this.f19039c) {
            s22.run();
            return s22;
        }
        F(s22);
        return s22;
    }

    public final void y() {
        if (java.lang.Thread.currentThread() == this.f19039c) {
            throw new java.lang.IllegalStateException("Call not expected from worker thread");
        }
    }

    public final void z(java.lang.Runnable runnable) {
        k();
        z3.AbstractC3519k.l(runnable);
        com.google.android.gms.measurement.internal.S2 s22 = new com.google.android.gms.measurement.internal.S2(this, runnable, false, "Task exception on network thread");
        synchronized (this.f19045i) {
            try {
                java.util.concurrent.BlockingQueue blockingQueue = this.f19042f;
                blockingQueue.add(s22);
                com.google.android.gms.measurement.internal.T2 t22 = this.f19040d;
                if (t22 == null) {
                    com.google.android.gms.measurement.internal.T2 t23 = new com.google.android.gms.measurement.internal.T2(this, "Measurement Network", blockingQueue);
                    this.f19040d = t23;
                    t23.setUncaughtExceptionHandler(this.f19044h);
                    this.f19040d.start();
                } else {
                    t22.a();
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }
}
