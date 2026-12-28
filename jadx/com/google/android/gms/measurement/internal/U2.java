package com.google.android.gms.measurement.internal;

import java.lang.Thread;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class U2 extends AbstractC1396v3 {

    /* renamed from: l, reason: collision with root package name */
    private static final AtomicLong f15955l = new AtomicLong(Long.MIN_VALUE);

    /* renamed from: c, reason: collision with root package name */
    private T2 f15956c;

    /* renamed from: d, reason: collision with root package name */
    private T2 f15957d;

    /* renamed from: e, reason: collision with root package name */
    private final PriorityBlockingQueue f15958e;

    /* renamed from: f, reason: collision with root package name */
    private final BlockingQueue f15959f;

    /* renamed from: g, reason: collision with root package name */
    private final Thread.UncaughtExceptionHandler f15960g;

    /* renamed from: h, reason: collision with root package name */
    private final Thread.UncaughtExceptionHandler f15961h;

    /* renamed from: i, reason: collision with root package name */
    private final Object f15962i;

    /* renamed from: j, reason: collision with root package name */
    private final Semaphore f15963j;

    /* renamed from: k, reason: collision with root package name */
    private volatile boolean f15964k;

    U2(X2 x22) {
        super(x22);
        this.f15962i = new Object();
        this.f15963j = new Semaphore(2);
        this.f15958e = new PriorityBlockingQueue();
        this.f15959f = new LinkedBlockingQueue();
        this.f15960g = new R2(this, "Thread death: Uncaught exception on worker thread");
        this.f15961h = new R2(this, "Thread death: Uncaught exception on network thread");
    }

    static /* bridge */ /* synthetic */ boolean C(U2 u22) {
        boolean z5 = u22.f15964k;
        return false;
    }

    private final void F(S2 s22) {
        synchronized (this.f15962i) {
            try {
                PriorityBlockingQueue priorityBlockingQueue = this.f15958e;
                priorityBlockingQueue.add(s22);
                T2 t22 = this.f15956c;
                if (t22 == null) {
                    T2 t23 = new T2(this, "Measurement Worker", priorityBlockingQueue);
                    this.f15956c = t23;
                    t23.setUncaughtExceptionHandler(this.f15960g);
                    this.f15956c.start();
                } else {
                    t22.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void A(Runnable runnable) {
        k();
        AbstractC2546k.l(runnable);
        F(new S2(this, runnable, false, "Task exception on worker thread"));
    }

    public final void B(Runnable runnable) {
        k();
        AbstractC2546k.l(runnable);
        F(new S2(this, runnable, true, "Task exception on worker thread"));
    }

    public final boolean D() {
        return Thread.currentThread() == this.f15957d;
    }

    public final boolean E() {
        return Thread.currentThread() == this.f15956c;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1389u3
    public final void g() {
        if (Thread.currentThread() != this.f15957d) {
            throw new IllegalStateException("Call expected from network thread");
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1389u3
    public final void h() {
        if (Thread.currentThread() != this.f15956c) {
            throw new IllegalStateException("Call expected from worker thread");
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1396v3
    protected final boolean j() {
        return false;
    }

    final Object r(AtomicReference atomicReference, long j5, String str, Runnable runnable) {
        synchronized (atomicReference) {
            this.f16617a.f().A(runnable);
            try {
                atomicReference.wait(j5);
            } catch (InterruptedException unused) {
                this.f16617a.b().w().a("Interrupted waiting for " + str);
                return null;
            }
        }
        Object obj = atomicReference.get();
        if (obj == null) {
            this.f16617a.b().w().a("Timed out waiting for ".concat(str));
        }
        return obj;
    }

    public final Future s(Callable callable) {
        k();
        AbstractC2546k.l(callable);
        S2 s22 = new S2(this, callable, false, "Task exception on worker thread");
        if (Thread.currentThread() != this.f15956c) {
            F(s22);
            return s22;
        }
        if (!this.f15958e.isEmpty()) {
            this.f16617a.b().w().a("Callable skipped the worker queue.");
        }
        s22.run();
        return s22;
    }

    public final Future t(Callable callable) {
        k();
        AbstractC2546k.l(callable);
        S2 s22 = new S2(this, callable, true, "Task exception on worker thread");
        if (Thread.currentThread() == this.f15956c) {
            s22.run();
            return s22;
        }
        F(s22);
        return s22;
    }

    public final void y() {
        if (Thread.currentThread() == this.f15956c) {
            throw new IllegalStateException("Call not expected from worker thread");
        }
    }

    public final void z(Runnable runnable) {
        k();
        AbstractC2546k.l(runnable);
        S2 s22 = new S2(this, runnable, false, "Task exception on network thread");
        synchronized (this.f15962i) {
            try {
                BlockingQueue blockingQueue = this.f15959f;
                blockingQueue.add(s22);
                T2 t22 = this.f15957d;
                if (t22 == null) {
                    T2 t23 = new T2(this, "Measurement Network", blockingQueue);
                    this.f15957d = t23;
                    t23.setUncaughtExceptionHandler(this.f15961h);
                    this.f15957d.start();
                } else {
                    t22.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
