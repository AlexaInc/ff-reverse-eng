package com.google.android.gms.internal.play_billing;

import j$.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* renamed from: com.google.android.gms.internal.play_billing.g0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC1157g0 extends AbstractC1187m0 {
    protected AbstractC1157g0() {
    }

    static Object m(Object obj) {
        if (obj instanceof C1132b0) {
            Throwable th = ((C1132b0) obj).f15449b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (!(obj instanceof C1142d0)) {
            if (obj == AbstractC1187m0.f15526d) {
                return null;
            }
            return obj;
        }
        Throwable th2 = ((C1142d0) obj).f15457a;
        if (th2 != null) {
            throw new ExecutionException(th2);
        }
        AbstractC1187m0.f15527e.a().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
        throw new ExecutionException(C1142d0.f15456c.f15457a);
    }

    static boolean q(Object obj) {
        return !(obj instanceof RunnableC1137c0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static Object t(C0 c02) {
        Throwable c5;
        if (c02 instanceof InterfaceC1152f0) {
            Object obj = ((AbstractC1157g0) c02).f15530a;
            if (obj instanceof C1132b0) {
                C1132b0 c1132b0 = (C1132b0) obj;
                if (c1132b0.f15448a) {
                    Throwable th = c1132b0.f15449b;
                    obj = th != null ? new C1132b0(false, th) : C1132b0.f15447d;
                }
            }
            Objects.requireNonNull(obj);
            return obj;
        }
        if ((c02 instanceof J0) && (c5 = ((J0) c02).c()) != null) {
            return new C1142d0(c5);
        }
        boolean isCancelled = c02.isCancelled();
        if ((!AbstractC1187m0.f15528f) && isCancelled) {
            C1132b0 c1132b02 = C1132b0.f15447d;
            Objects.requireNonNull(c1132b02);
            return c1132b02;
        }
        try {
            Object u5 = u(c02);
            if (!isCancelled) {
                return u5 == null ? AbstractC1187m0.f15526d : u5;
            }
            return new C1132b0(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + String.valueOf(c02)));
        } catch (Error | Exception e5) {
            return new C1142d0(e5);
        } catch (CancellationException e6) {
            return !isCancelled ? new C1142d0(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(c02)), e6)) : new C1132b0(false, e6);
        } catch (ExecutionException e7) {
            return isCancelled ? new C1132b0(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(c02)), e7)) : new C1142d0(e7.getCause());
        }
    }

    private static Object u(Future future) {
        Object obj;
        boolean z5 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z5 = true;
            } catch (Throwable th) {
                if (z5) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z5) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    private final void v(StringBuilder sb) {
        try {
            Object u5 = u(this);
            sb.append("SUCCESS, result=[");
            if (u5 == null) {
                sb.append("null");
            } else if (u5 == this) {
                sb.append("this future");
            } else {
                sb.append(u5.getClass().getName());
                sb.append("@");
                sb.append(Integer.toHexString(System.identityHashCode(u5)));
            }
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (ExecutionException e5) {
            sb.append("FAILURE, cause=[");
            sb.append(e5.getCause());
            sb.append("]");
        } catch (Exception e6) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e6.getClass());
            sb.append(" thrown from get()]");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void w(AbstractC1157g0 abstractC1157g0, boolean z5) {
        C1147e0 c1147e0;
        C1147e0 c1147e02 = null;
        while (true) {
            abstractC1157g0.i();
            abstractC1157g0.p();
            C1147e0 c1147e03 = c1147e02;
            C1147e0 e5 = abstractC1157g0.e(C1147e0.f15464d);
            C1147e0 c1147e04 = c1147e03;
            while (e5 != null) {
                C1147e0 c1147e05 = e5.f15467c;
                e5.f15467c = c1147e04;
                c1147e04 = e5;
                e5 = c1147e05;
            }
            while (c1147e04 != null) {
                Runnable runnable = c1147e04.f15465a;
                c1147e0 = c1147e04.f15467c;
                Objects.requireNonNull(runnable);
                Runnable runnable2 = runnable;
                if (runnable2 instanceof RunnableC1137c0) {
                    RunnableC1137c0 runnableC1137c0 = (RunnableC1137c0) runnable2;
                    abstractC1157g0 = runnableC1137c0.f15450a;
                    if (abstractC1157g0.f15530a == runnableC1137c0 && AbstractC1187m0.k(abstractC1157g0, runnableC1137c0, t(runnableC1137c0.f15451b))) {
                        break;
                    }
                } else {
                    Executor executor = c1147e04.f15466b;
                    Objects.requireNonNull(executor);
                    x(runnable2, executor);
                }
                c1147e04 = c1147e0;
            }
            return;
            c1147e02 = c1147e0;
        }
    }

    private static void x(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e5) {
            AbstractC1187m0.f15527e.a().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", "RuntimeException while executing runnable " + String.valueOf(runnable) + " with executor " + String.valueOf(executor), (Throwable) e5);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.C0
    public final void b(Runnable runnable, Executor executor) {
        C1147e0 c1147e0;
        AbstractC1230w.c(executor, "Executor was null.");
        if (!isDone() && (c1147e0 = this.f15531b) != C1147e0.f15464d) {
            C1147e0 c1147e02 = new C1147e0(runnable, executor);
            do {
                c1147e02.f15467c = c1147e0;
                if (j(c1147e0, c1147e02)) {
                    return;
                } else {
                    c1147e0 = this.f15531b;
                }
            } while (c1147e0 != C1147e0.f15464d);
        }
        x(runnable, executor);
    }

    @Override // com.google.android.gms.internal.play_billing.J0
    protected final Throwable c() {
        if (!(this instanceof InterfaceC1152f0)) {
            return null;
        }
        Object obj = this.f15530a;
        if (obj instanceof C1142d0) {
            return ((C1142d0) obj).f15457a;
        }
        return null;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z5) {
        C1132b0 c1132b0;
        Object obj = this.f15530a;
        if (!(obj instanceof RunnableC1137c0) && !(obj == null)) {
            return false;
        }
        if (AbstractC1187m0.f15528f) {
            c1132b0 = new C1132b0(z5, new CancellationException("Future.cancel() was called."));
        } else {
            c1132b0 = z5 ? C1132b0.f15446c : C1132b0.f15447d;
            Objects.requireNonNull(c1132b0);
        }
        boolean z6 = false;
        AbstractC1157g0 abstractC1157g0 = this;
        while (true) {
            if (AbstractC1187m0.k(abstractC1157g0, obj, c1132b0)) {
                w(abstractC1157g0, z5);
                if (!(obj instanceof RunnableC1137c0)) {
                    break;
                }
                C0 c02 = ((RunnableC1137c0) obj).f15451b;
                if (!(c02 instanceof InterfaceC1152f0)) {
                    c02.cancel(z5);
                    break;
                }
                abstractC1157g0 = (AbstractC1157g0) c02;
                obj = abstractC1157g0.f15530a;
                if (!(obj == null) && !(obj instanceof RunnableC1137c0)) {
                    return true;
                }
                z6 = true;
            } else {
                obj = abstractC1157g0.f15530a;
                if (q(obj)) {
                    return z6;
                }
            }
        }
        return true;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return f();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f15530a instanceof C1132b0;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.f15530a;
        return (obj != null) & q(obj);
    }

    protected abstract String n();

    protected abstract void p();

    protected final boolean r(Throwable th) {
        if (!AbstractC1187m0.k(this, null, new C1142d0(th))) {
            return false;
        }
        w(this, false);
        return true;
    }

    protected final boolean s(C0 c02) {
        C1142d0 c1142d0;
        Object obj = this.f15530a;
        if (obj == null) {
            if (c02.isDone()) {
                if (!AbstractC1187m0.k(this, null, t(c02))) {
                    return false;
                }
                w(this, false);
                return true;
            }
            RunnableC1137c0 runnableC1137c0 = new RunnableC1137c0(this, c02);
            if (AbstractC1187m0.k(this, null, runnableC1137c0)) {
                try {
                    c02.b(runnableC1137c0, EnumC1215s0.INSTANCE);
                } catch (Throwable th) {
                    try {
                        c1142d0 = new C1142d0(th);
                    } catch (Error | Exception unused) {
                        c1142d0 = C1142d0.f15455b;
                    }
                    AbstractC1187m0.k(this, runnableC1137c0, c1142d0);
                }
                return true;
            }
            obj = this.f15530a;
        }
        if (obj instanceof C1132b0) {
            c02.cancel(((C1132b0) obj).f15448a);
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x009f, code lost:
    
        if (r3.isEmpty() != false) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String toString() {
        /*
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class r1 = r6.getClass()
            java.lang.String r1 = r1.getName()
            java.lang.String r2 = "com.google.common.util.concurrent."
            boolean r1 = r1.startsWith(r2)
            if (r1 == 0) goto L21
            java.lang.Class r1 = r6.getClass()
            java.lang.String r1 = r1.getSimpleName()
            r0.append(r1)
            goto L2c
        L21:
            java.lang.Class r1 = r6.getClass()
            java.lang.String r1 = r1.getName()
            r0.append(r1)
        L2c:
            r1 = 64
            r0.append(r1)
            int r1 = java.lang.System.identityHashCode(r6)
            java.lang.String r1 = java.lang.Integer.toHexString(r1)
            r0.append(r1)
            java.lang.String r1 = "[status="
            r0.append(r1)
            java.lang.Object r1 = r6.f15530a
            boolean r1 = r1 instanceof com.google.android.gms.internal.play_billing.C1132b0
            java.lang.String r2 = "]"
            if (r1 == 0) goto L50
            java.lang.String r1 = "CANCELLED"
            r0.append(r1)
            goto Ld0
        L50:
            boolean r1 = r6.isDone()
            if (r1 == 0) goto L5b
            r6.v(r0)
            goto Ld0
        L5b:
            int r1 = r0.length()
            java.lang.String r3 = "PENDING"
            r0.append(r3)
            java.lang.Object r3 = r6.f15530a
            boolean r4 = r3 instanceof com.google.android.gms.internal.play_billing.RunnableC1137c0
            java.lang.String r5 = "Exception thrown from implementation: "
            if (r4 == 0) goto L94
            java.lang.String r4 = ", setFuture=["
            r0.append(r4)
            com.google.android.gms.internal.play_billing.c0 r3 = (com.google.android.gms.internal.play_billing.RunnableC1137c0) r3
            com.google.android.gms.internal.play_billing.C0 r3 = r3.f15451b
            if (r3 != r6) goto L7f
            java.lang.String r3 = "this future"
            r0.append(r3)     // Catch: java.lang.Throwable -> L7d
            goto L90
        L7d:
            r3 = move-exception
            goto L83
        L7f:
            r0.append(r3)     // Catch: java.lang.Throwable -> L7d
            goto L90
        L83:
            com.google.android.gms.internal.play_billing.E0.a(r3)
            r0.append(r5)
            java.lang.Class r3 = r3.getClass()
            r0.append(r3)
        L90:
            r0.append(r2)
            goto Lc0
        L94:
            java.lang.String r3 = r6.n()     // Catch: java.lang.Throwable -> La3
            r4 = 0
            if (r3 == 0) goto La1
            boolean r5 = r3.isEmpty()     // Catch: java.lang.Throwable -> La3
            if (r5 == 0) goto Lb3
        La1:
            r3 = r4
            goto Lb3
        La3:
            r3 = move-exception
            com.google.android.gms.internal.play_billing.E0.a(r3)
            java.lang.Class r3 = r3.getClass()
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r3 = r5.concat(r3)
        Lb3:
            if (r3 == 0) goto Lc0
            java.lang.String r4 = ", info=["
            r0.append(r4)
            r0.append(r3)
            r0.append(r2)
        Lc0:
            boolean r3 = r6.isDone()
            if (r3 == 0) goto Ld0
            int r3 = r0.length()
            r0.delete(r1, r3)
            r6.v(r0)
        Ld0:
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.AbstractC1157g0.toString():java.lang.String");
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j5, TimeUnit timeUnit) {
        return g(j5, timeUnit);
    }
}
