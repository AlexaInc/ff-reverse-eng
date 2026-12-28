package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.g0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC1517g0 extends com.google.android.gms.internal.play_billing.AbstractC1547m0 {
    protected AbstractC1517g0() {
    }

    static java.lang.Object m(java.lang.Object obj) {
        if (obj instanceof com.google.android.gms.internal.play_billing.C1492b0) {
            java.lang.Throwable th = ((com.google.android.gms.internal.play_billing.C1492b0) obj).f18532b;
            java.util.concurrent.CancellationException cancellationException = new java.util.concurrent.CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (!(obj instanceof com.google.android.gms.internal.play_billing.C1502d0)) {
            if (obj == com.google.android.gms.internal.play_billing.AbstractC1547m0.f18609d) {
                return null;
            }
            return obj;
        }
        java.lang.Throwable th2 = ((com.google.android.gms.internal.play_billing.C1502d0) obj).f18540a;
        if (th2 != null) {
            throw new java.util.concurrent.ExecutionException(th2);
        }
        com.google.android.gms.internal.play_billing.AbstractC1547m0.f18610e.a().logp(java.util.logging.Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
        throw new java.util.concurrent.ExecutionException(com.google.android.gms.internal.play_billing.C1502d0.f18539c.f18540a);
    }

    static boolean q(java.lang.Object obj) {
        return !(obj instanceof com.google.android.gms.internal.play_billing.RunnableC1497c0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static java.lang.Object t(com.google.android.gms.internal.play_billing.C0 c02) {
        java.lang.Throwable c9;
        if (c02 instanceof com.google.android.gms.internal.play_billing.InterfaceC1512f0) {
            java.lang.Object obj = ((com.google.android.gms.internal.play_billing.AbstractC1517g0) c02).f18613a;
            if (obj instanceof com.google.android.gms.internal.play_billing.C1492b0) {
                com.google.android.gms.internal.play_billing.C1492b0 c1492b0 = (com.google.android.gms.internal.play_billing.C1492b0) obj;
                if (c1492b0.f18531a) {
                    java.lang.Throwable th = c1492b0.f18532b;
                    obj = th != null ? new com.google.android.gms.internal.play_billing.C1492b0(false, th) : com.google.android.gms.internal.play_billing.C1492b0.f18530d;
                }
            }
            j$.util.Objects.requireNonNull(obj);
            return obj;
        }
        if ((c02 instanceof com.google.android.gms.internal.play_billing.J0) && (c9 = ((com.google.android.gms.internal.play_billing.J0) c02).c()) != null) {
            return new com.google.android.gms.internal.play_billing.C1502d0(c9);
        }
        boolean isCancelled = c02.isCancelled();
        if ((!com.google.android.gms.internal.play_billing.AbstractC1547m0.f18611f) && isCancelled) {
            com.google.android.gms.internal.play_billing.C1492b0 c1492b02 = com.google.android.gms.internal.play_billing.C1492b0.f18530d;
            j$.util.Objects.requireNonNull(c1492b02);
            return c1492b02;
        }
        try {
            java.lang.Object u9 = u(c02);
            if (!isCancelled) {
                return u9 == null ? com.google.android.gms.internal.play_billing.AbstractC1547m0.f18609d : u9;
            }
            return new com.google.android.gms.internal.play_billing.C1492b0(false, new java.lang.IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + java.lang.String.valueOf(c02)));
        } catch (java.lang.Error | java.lang.Exception e9) {
            return new com.google.android.gms.internal.play_billing.C1502d0(e9);
        } catch (java.util.concurrent.CancellationException e10) {
            return !isCancelled ? new com.google.android.gms.internal.play_billing.C1502d0(new java.lang.IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(java.lang.String.valueOf(c02)), e10)) : new com.google.android.gms.internal.play_billing.C1492b0(false, e10);
        } catch (java.util.concurrent.ExecutionException e11) {
            return isCancelled ? new com.google.android.gms.internal.play_billing.C1492b0(false, new java.lang.IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(java.lang.String.valueOf(c02)), e11)) : new com.google.android.gms.internal.play_billing.C1502d0(e11.getCause());
        }
    }

    private static java.lang.Object u(java.util.concurrent.Future future) {
        java.lang.Object obj;
        boolean z9 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (java.lang.InterruptedException unused) {
                z9 = true;
            } catch (java.lang.Throwable th) {
                if (z9) {
                    java.lang.Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z9) {
            java.lang.Thread.currentThread().interrupt();
        }
        return obj;
    }

    private final void v(java.lang.StringBuilder sb) {
        try {
            java.lang.Object u9 = u(this);
            sb.append("SUCCESS, result=[");
            if (u9 == null) {
                sb.append("null");
            } else if (u9 == this) {
                sb.append("this future");
            } else {
                sb.append(u9.getClass().getName());
                sb.append("@");
                sb.append(java.lang.Integer.toHexString(java.lang.System.identityHashCode(u9)));
            }
            sb.append("]");
        } catch (java.util.concurrent.CancellationException unused) {
            sb.append("CANCELLED");
        } catch (java.util.concurrent.ExecutionException e9) {
            sb.append("FAILURE, cause=[");
            sb.append(e9.getCause());
            sb.append("]");
        } catch (java.lang.Exception e10) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e10.getClass());
            sb.append(" thrown from get()]");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void w(com.google.android.gms.internal.play_billing.AbstractC1517g0 abstractC1517g0, boolean z9) {
        com.google.android.gms.internal.play_billing.C1507e0 c1507e0;
        com.google.android.gms.internal.play_billing.C1507e0 c1507e02 = null;
        while (true) {
            abstractC1517g0.i();
            abstractC1517g0.p();
            com.google.android.gms.internal.play_billing.C1507e0 c1507e03 = c1507e02;
            com.google.android.gms.internal.play_billing.C1507e0 e9 = abstractC1517g0.e(com.google.android.gms.internal.play_billing.C1507e0.f18547d);
            com.google.android.gms.internal.play_billing.C1507e0 c1507e04 = c1507e03;
            while (e9 != null) {
                com.google.android.gms.internal.play_billing.C1507e0 c1507e05 = e9.f18550c;
                e9.f18550c = c1507e04;
                c1507e04 = e9;
                e9 = c1507e05;
            }
            while (c1507e04 != null) {
                java.lang.Runnable runnable = c1507e04.f18548a;
                c1507e0 = c1507e04.f18550c;
                j$.util.Objects.requireNonNull(runnable);
                java.lang.Runnable runnable2 = runnable;
                if (runnable2 instanceof com.google.android.gms.internal.play_billing.RunnableC1497c0) {
                    com.google.android.gms.internal.play_billing.RunnableC1497c0 runnableC1497c0 = (com.google.android.gms.internal.play_billing.RunnableC1497c0) runnable2;
                    abstractC1517g0 = runnableC1497c0.f18533a;
                    if (abstractC1517g0.f18613a == runnableC1497c0 && com.google.android.gms.internal.play_billing.AbstractC1547m0.k(abstractC1517g0, runnableC1497c0, t(runnableC1497c0.f18534b))) {
                        break;
                    }
                } else {
                    java.util.concurrent.Executor executor = c1507e04.f18549b;
                    j$.util.Objects.requireNonNull(executor);
                    x(runnable2, executor);
                }
                c1507e04 = c1507e0;
            }
            return;
            c1507e02 = c1507e0;
        }
    }

    private static void x(java.lang.Runnable runnable, java.util.concurrent.Executor executor) {
        try {
            executor.execute(runnable);
        } catch (java.lang.Exception e9) {
            com.google.android.gms.internal.play_billing.AbstractC1547m0.f18610e.a().logp(java.util.logging.Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", "RuntimeException while executing runnable " + java.lang.String.valueOf(runnable) + " with executor " + java.lang.String.valueOf(executor), (java.lang.Throwable) e9);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.C0
    public final void b(java.lang.Runnable runnable, java.util.concurrent.Executor executor) {
        com.google.android.gms.internal.play_billing.C1507e0 c1507e0;
        com.google.android.gms.internal.play_billing.AbstractC1590w.c(executor, "Executor was null.");
        if (!isDone() && (c1507e0 = this.f18614b) != com.google.android.gms.internal.play_billing.C1507e0.f18547d) {
            com.google.android.gms.internal.play_billing.C1507e0 c1507e02 = new com.google.android.gms.internal.play_billing.C1507e0(runnable, executor);
            do {
                c1507e02.f18550c = c1507e0;
                if (j(c1507e0, c1507e02)) {
                    return;
                } else {
                    c1507e0 = this.f18614b;
                }
            } while (c1507e0 != com.google.android.gms.internal.play_billing.C1507e0.f18547d);
        }
        x(runnable, executor);
    }

    @Override // com.google.android.gms.internal.play_billing.J0
    protected final java.lang.Throwable c() {
        if (!(this instanceof com.google.android.gms.internal.play_billing.InterfaceC1512f0)) {
            return null;
        }
        java.lang.Object obj = this.f18613a;
        if (obj instanceof com.google.android.gms.internal.play_billing.C1502d0) {
            return ((com.google.android.gms.internal.play_billing.C1502d0) obj).f18540a;
        }
        return null;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z9) {
        com.google.android.gms.internal.play_billing.C1492b0 c1492b0;
        java.lang.Object obj = this.f18613a;
        if (!(obj instanceof com.google.android.gms.internal.play_billing.RunnableC1497c0) && !(obj == null)) {
            return false;
        }
        if (com.google.android.gms.internal.play_billing.AbstractC1547m0.f18611f) {
            c1492b0 = new com.google.android.gms.internal.play_billing.C1492b0(z9, new java.util.concurrent.CancellationException("Future.cancel() was called."));
        } else {
            c1492b0 = z9 ? com.google.android.gms.internal.play_billing.C1492b0.f18529c : com.google.android.gms.internal.play_billing.C1492b0.f18530d;
            j$.util.Objects.requireNonNull(c1492b0);
        }
        boolean z10 = false;
        com.google.android.gms.internal.play_billing.AbstractC1517g0 abstractC1517g0 = this;
        while (true) {
            if (com.google.android.gms.internal.play_billing.AbstractC1547m0.k(abstractC1517g0, obj, c1492b0)) {
                w(abstractC1517g0, z9);
                if (!(obj instanceof com.google.android.gms.internal.play_billing.RunnableC1497c0)) {
                    break;
                }
                com.google.android.gms.internal.play_billing.C0 c02 = ((com.google.android.gms.internal.play_billing.RunnableC1497c0) obj).f18534b;
                if (!(c02 instanceof com.google.android.gms.internal.play_billing.InterfaceC1512f0)) {
                    c02.cancel(z9);
                    break;
                }
                abstractC1517g0 = (com.google.android.gms.internal.play_billing.AbstractC1517g0) c02;
                obj = abstractC1517g0.f18613a;
                if (!(obj == null) && !(obj instanceof com.google.android.gms.internal.play_billing.RunnableC1497c0)) {
                    return true;
                }
                z10 = true;
            } else {
                obj = abstractC1517g0.f18613a;
                if (q(obj)) {
                    return z10;
                }
            }
        }
        return true;
    }

    @Override // java.util.concurrent.Future
    public final java.lang.Object get() {
        return f();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f18613a instanceof com.google.android.gms.internal.play_billing.C1492b0;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        java.lang.Object obj = this.f18613a;
        return (obj != null) & q(obj);
    }

    protected abstract java.lang.String n();

    protected abstract void p();

    protected final boolean r(java.lang.Throwable th) {
        if (!com.google.android.gms.internal.play_billing.AbstractC1547m0.k(this, null, new com.google.android.gms.internal.play_billing.C1502d0(th))) {
            return false;
        }
        w(this, false);
        return true;
    }

    protected final boolean s(com.google.android.gms.internal.play_billing.C0 c02) {
        com.google.android.gms.internal.play_billing.C1502d0 c1502d0;
        java.lang.Object obj = this.f18613a;
        if (obj == null) {
            if (c02.isDone()) {
                if (!com.google.android.gms.internal.play_billing.AbstractC1547m0.k(this, null, t(c02))) {
                    return false;
                }
                w(this, false);
                return true;
            }
            com.google.android.gms.internal.play_billing.RunnableC1497c0 runnableC1497c0 = new com.google.android.gms.internal.play_billing.RunnableC1497c0(this, c02);
            if (com.google.android.gms.internal.play_billing.AbstractC1547m0.k(this, null, runnableC1497c0)) {
                try {
                    c02.b(runnableC1497c0, com.google.android.gms.internal.play_billing.EnumC1575s0.INSTANCE);
                } catch (java.lang.Throwable th) {
                    try {
                        c1502d0 = new com.google.android.gms.internal.play_billing.C1502d0(th);
                    } catch (java.lang.Error | java.lang.Exception unused) {
                        c1502d0 = com.google.android.gms.internal.play_billing.C1502d0.f18538b;
                    }
                    com.google.android.gms.internal.play_billing.AbstractC1547m0.k(this, runnableC1497c0, c1502d0);
                }
                return true;
            }
            obj = this.f18613a;
        }
        if (obj instanceof com.google.android.gms.internal.play_billing.C1492b0) {
            c02.cancel(((com.google.android.gms.internal.play_billing.C1492b0) obj).f18531a);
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
            java.lang.Object r1 = r6.f18613a
            boolean r1 = r1 instanceof com.google.android.gms.internal.play_billing.C1492b0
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
            java.lang.Object r3 = r6.f18613a
            boolean r4 = r3 instanceof com.google.android.gms.internal.play_billing.RunnableC1497c0
            java.lang.String r5 = "Exception thrown from implementation: "
            if (r4 == 0) goto L94
            java.lang.String r4 = ", setFuture=["
            r0.append(r4)
            com.google.android.gms.internal.play_billing.c0 r3 = (com.google.android.gms.internal.play_billing.RunnableC1497c0) r3
            com.google.android.gms.internal.play_billing.C0 r3 = r3.f18534b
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.AbstractC1517g0.toString():java.lang.String");
    }

    @Override // java.util.concurrent.Future
    public final java.lang.Object get(long j9, java.util.concurrent.TimeUnit timeUnit) {
        return g(j9, timeUnit);
    }
}
