package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_apk/classes.dex */
public class J3 implements com.google.android.gms.internal.play_billing.C0 {

    /* renamed from: d, reason: collision with root package name */
    static final boolean f18306d = java.lang.Boolean.parseBoolean(java.lang.System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* renamed from: e, reason: collision with root package name */
    private static final java.util.logging.Logger f18307e = java.util.logging.Logger.getLogger(com.google.android.gms.internal.play_billing.J3.class.getName());

    /* renamed from: f, reason: collision with root package name */
    static final com.google.android.gms.internal.play_billing.D0 f18308f;

    /* renamed from: g, reason: collision with root package name */
    private static final java.lang.Object f18309g;

    /* renamed from: a, reason: collision with root package name */
    volatile java.lang.Object f18310a;

    /* renamed from: b, reason: collision with root package name */
    volatile com.google.android.gms.internal.play_billing.C1559o2 f18311b;

    /* renamed from: c, reason: collision with root package name */
    volatile com.google.android.gms.internal.play_billing.H3 f18312c;

    static {
        com.google.android.gms.internal.play_billing.D0 g32;
        try {
            g32 = new com.google.android.gms.internal.play_billing.C1535j3(java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(com.google.android.gms.internal.play_billing.H3.class, java.lang.Thread.class, "a"), java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(com.google.android.gms.internal.play_billing.H3.class, com.google.android.gms.internal.play_billing.H3.class, "b"), java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(com.google.android.gms.internal.play_billing.J3.class, com.google.android.gms.internal.play_billing.H3.class, "c"), java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(com.google.android.gms.internal.play_billing.J3.class, com.google.android.gms.internal.play_billing.C1559o2.class, "b"), java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(com.google.android.gms.internal.play_billing.J3.class, java.lang.Object.class, "a"));
            th = null;
        } catch (java.lang.Throwable th) {
            th = th;
            g32 = new com.google.android.gms.internal.play_billing.G3();
        }
        java.lang.Throwable th2 = th;
        f18308f = g32;
        if (th2 != null) {
            f18307e.logp(java.util.logging.Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "<clinit>", "SafeAtomicHelper is broken!", th2);
        }
        f18309g = new java.lang.Object();
    }

    protected J3() {
    }

    static void d(com.google.android.gms.internal.play_billing.J3 j32) {
        com.google.android.gms.internal.play_billing.H3 h32;
        com.google.android.gms.internal.play_billing.D0 d02;
        com.google.android.gms.internal.play_billing.C1559o2 c1559o2;
        com.google.android.gms.internal.play_billing.C1559o2 c1559o22;
        com.google.android.gms.internal.play_billing.C1559o2 c1559o23;
        do {
            h32 = j32.f18312c;
            d02 = f18308f;
        } while (!d02.e(j32, h32, com.google.android.gms.internal.play_billing.H3.f18296c));
        while (true) {
            c1559o2 = null;
            if (h32 == null) {
                break;
            }
            java.lang.Thread thread = h32.f18297a;
            if (thread != null) {
                h32.f18297a = null;
                java.util.concurrent.locks.LockSupport.unpark(thread);
            }
            h32 = h32.f18298b;
        }
        do {
            c1559o22 = j32.f18311b;
        } while (!d02.c(j32, c1559o22, com.google.android.gms.internal.play_billing.C1559o2.f18624d));
        while (true) {
            c1559o23 = c1559o2;
            c1559o2 = c1559o22;
            if (c1559o2 == null) {
                break;
            }
            c1559o22 = c1559o2.f18627c;
            c1559o2.f18627c = c1559o23;
        }
        while (c1559o23 != null) {
            java.lang.Runnable runnable = c1559o23.f18625a;
            com.google.android.gms.internal.play_billing.C1559o2 c1559o24 = c1559o23.f18627c;
            g(runnable, c1559o23.f18626b);
            c1559o23 = c1559o24;
        }
    }

    private final void f(java.lang.StringBuilder sb) {
        java.lang.Object obj;
        boolean z9 = false;
        while (true) {
            try {
                try {
                    obj = get();
                    break;
                } catch (java.lang.InterruptedException unused) {
                    z9 = true;
                } catch (java.lang.Throwable th) {
                    if (z9) {
                        java.lang.Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (java.util.concurrent.CancellationException unused2) {
                sb.append("CANCELLED");
                return;
            } catch (java.lang.RuntimeException e9) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e9.getClass());
                sb.append(" thrown from get()]");
                return;
            } catch (java.util.concurrent.ExecutionException e10) {
                sb.append("FAILURE, cause=[");
                sb.append(e10.getCause());
                sb.append("]");
                return;
            }
        }
        if (z9) {
            java.lang.Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        sb.append(obj == this ? "this future" : java.lang.String.valueOf(obj));
        sb.append("]");
    }

    private static void g(java.lang.Runnable runnable, java.util.concurrent.Executor executor) {
        try {
            executor.execute(runnable);
        } catch (java.lang.RuntimeException e9) {
            f18307e.logp(java.util.logging.Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "executeListener", "RuntimeException while executing runnable " + java.lang.String.valueOf(runnable) + " with executor " + java.lang.String.valueOf(executor), (java.lang.Throwable) e9);
        }
    }

    private final void h(com.google.android.gms.internal.play_billing.H3 h32) {
        h32.f18297a = null;
        while (true) {
            com.google.android.gms.internal.play_billing.H3 h33 = this.f18312c;
            if (h33 != com.google.android.gms.internal.play_billing.H3.f18296c) {
                com.google.android.gms.internal.play_billing.H3 h34 = null;
                while (h33 != null) {
                    com.google.android.gms.internal.play_billing.H3 h35 = h33.f18298b;
                    if (h33.f18297a != null) {
                        h34 = h33;
                    } else if (h34 != null) {
                        h34.f18298b = h35;
                        if (h34.f18297a == null) {
                            break;
                        }
                    } else if (!f18308f.e(this, h33, h35)) {
                        break;
                    }
                    h33 = h35;
                }
                return;
            }
            return;
        }
    }

    private static final java.lang.Object i(java.lang.Object obj) {
        if (obj instanceof com.google.android.gms.internal.play_billing.C1498c1) {
            java.lang.Throwable th = ((com.google.android.gms.internal.play_billing.C1498c1) obj).f18537a;
            java.util.concurrent.CancellationException cancellationException = new java.util.concurrent.CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof com.google.android.gms.internal.play_billing.R1) {
            throw new java.util.concurrent.ExecutionException(((com.google.android.gms.internal.play_billing.R1) obj).f18487a);
        }
        if (obj == f18309g) {
            return null;
        }
        return obj;
    }

    @Override // com.google.android.gms.internal.play_billing.C0
    public final void b(java.lang.Runnable runnable, java.util.concurrent.Executor executor) {
        executor.getClass();
        com.google.android.gms.internal.play_billing.C1559o2 c1559o2 = this.f18311b;
        com.google.android.gms.internal.play_billing.C1559o2 c1559o22 = com.google.android.gms.internal.play_billing.C1559o2.f18624d;
        if (c1559o2 != c1559o22) {
            com.google.android.gms.internal.play_billing.C1559o2 c1559o23 = new com.google.android.gms.internal.play_billing.C1559o2(runnable, executor);
            do {
                c1559o23.f18627c = c1559o2;
                if (f18308f.c(this, c1559o2, c1559o23)) {
                    return;
                } else {
                    c1559o2 = this.f18311b;
                }
            } while (c1559o2 != c1559o22);
        }
        g(runnable, executor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected java.lang.String c() {
        if (!(this instanceof java.util.concurrent.ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((java.util.concurrent.ScheduledFuture) this).getDelay(java.util.concurrent.TimeUnit.MILLISECONDS) + " ms]";
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z9) {
        java.lang.Object obj = this.f18310a;
        if (obj == null) {
            if (f18308f.d(this, obj, f18306d ? new com.google.android.gms.internal.play_billing.C1498c1(z9, new java.util.concurrent.CancellationException("Future.cancel() was called.")) : z9 ? com.google.android.gms.internal.play_billing.C1498c1.f18535b : com.google.android.gms.internal.play_billing.C1498c1.f18536c)) {
                d(this);
                return true;
            }
        }
        return false;
    }

    protected boolean e(java.lang.Object obj) {
        if (obj == null) {
            obj = f18309g;
        }
        if (!f18308f.d(this, null, obj)) {
            return false;
        }
        d(this);
        return true;
    }

    @Override // java.util.concurrent.Future
    public final java.lang.Object get() {
        java.lang.Object obj;
        if (java.lang.Thread.interrupted()) {
            throw new java.lang.InterruptedException();
        }
        java.lang.Object obj2 = this.f18310a;
        if (obj2 != null) {
            return i(obj2);
        }
        com.google.android.gms.internal.play_billing.H3 h32 = this.f18312c;
        com.google.android.gms.internal.play_billing.H3 h33 = com.google.android.gms.internal.play_billing.H3.f18296c;
        if (h32 != h33) {
            com.google.android.gms.internal.play_billing.H3 h34 = new com.google.android.gms.internal.play_billing.H3();
            do {
                com.google.android.gms.internal.play_billing.D0 d02 = f18308f;
                d02.a(h34, h32);
                if (d02.e(this, h32, h34)) {
                    do {
                        java.util.concurrent.locks.LockSupport.park(this);
                        if (java.lang.Thread.interrupted()) {
                            h(h34);
                            throw new java.lang.InterruptedException();
                        }
                        obj = this.f18310a;
                    } while (!(obj != null));
                    return i(obj);
                }
                h32 = this.f18312c;
            } while (h32 != h33);
        }
        return i(this.f18310a);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f18310a instanceof com.google.android.gms.internal.play_billing.C1498c1;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f18310a != null;
    }

    public final java.lang.String toString() {
        java.lang.String concat;
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.f18310a instanceof com.google.android.gms.internal.play_billing.C1498c1) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            f(sb);
        } else {
            try {
                concat = c();
            } catch (java.lang.RuntimeException e9) {
                concat = "Exception thrown from implementation: ".concat(java.lang.String.valueOf(e9.getClass()));
            }
            if (concat != null && !concat.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(concat);
                sb.append("]");
            } else if (isDone()) {
                f(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final java.lang.Object get(long j9, java.util.concurrent.TimeUnit timeUnit) {
        long nanos = timeUnit.toNanos(j9);
        if (!java.lang.Thread.interrupted()) {
            java.lang.Object obj = this.f18310a;
            if (obj != null) {
                return i(obj);
            }
            long nanoTime = nanos > 0 ? java.lang.System.nanoTime() + nanos : 0L;
            if (nanos >= 1000) {
                com.google.android.gms.internal.play_billing.H3 h32 = this.f18312c;
                com.google.android.gms.internal.play_billing.H3 h33 = com.google.android.gms.internal.play_billing.H3.f18296c;
                if (h32 != h33) {
                    com.google.android.gms.internal.play_billing.H3 h34 = new com.google.android.gms.internal.play_billing.H3();
                    do {
                        com.google.android.gms.internal.play_billing.D0 d02 = f18308f;
                        d02.a(h34, h32);
                        if (d02.e(this, h32, h34)) {
                            do {
                                java.util.concurrent.locks.LockSupport.parkNanos(this, nanos);
                                if (!java.lang.Thread.interrupted()) {
                                    java.lang.Object obj2 = this.f18310a;
                                    if (obj2 != null) {
                                        return i(obj2);
                                    }
                                    nanos = nanoTime - java.lang.System.nanoTime();
                                } else {
                                    h(h34);
                                    throw new java.lang.InterruptedException();
                                }
                            } while (nanos >= 1000);
                            h(h34);
                        } else {
                            h32 = this.f18312c;
                        }
                    } while (h32 != h33);
                }
                return i(this.f18310a);
            }
            while (nanos > 0) {
                java.lang.Object obj3 = this.f18310a;
                if (obj3 != null) {
                    return i(obj3);
                }
                if (!java.lang.Thread.interrupted()) {
                    nanos = nanoTime - java.lang.System.nanoTime();
                } else {
                    throw new java.lang.InterruptedException();
                }
            }
            java.lang.String j32 = toString();
            java.lang.String obj4 = timeUnit.toString();
            java.util.Locale locale = java.util.Locale.ROOT;
            java.lang.String lowerCase = obj4.toLowerCase(locale);
            java.lang.String str = "Waited " + j9 + " " + timeUnit.toString().toLowerCase(locale);
            if (nanos + 1000 < 0) {
                java.lang.String concat = str.concat(" (plus ");
                long j10 = -nanos;
                long convert = timeUnit.convert(j10, java.util.concurrent.TimeUnit.NANOSECONDS);
                long nanos2 = j10 - timeUnit.toNanos(convert);
                boolean z9 = convert == 0 || nanos2 > 1000;
                if (convert > 0) {
                    java.lang.String str2 = concat + convert + " " + lowerCase;
                    if (z9) {
                        str2 = str2.concat(",");
                    }
                    concat = str2.concat(" ");
                }
                if (z9) {
                    concat = concat + nanos2 + " nanoseconds ";
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new java.util.concurrent.TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new java.util.concurrent.TimeoutException(str + " for " + j32);
        }
        throw new java.lang.InterruptedException();
    }
}
