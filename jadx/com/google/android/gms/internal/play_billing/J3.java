package com.google.android.gms.internal.play_billing;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class J3 implements C0 {

    /* renamed from: d, reason: collision with root package name */
    static final boolean f15223d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* renamed from: e, reason: collision with root package name */
    private static final Logger f15224e = Logger.getLogger(J3.class.getName());

    /* renamed from: f, reason: collision with root package name */
    static final D0 f15225f;

    /* renamed from: g, reason: collision with root package name */
    private static final Object f15226g;

    /* renamed from: a, reason: collision with root package name */
    volatile Object f15227a;

    /* renamed from: b, reason: collision with root package name */
    volatile C1199o2 f15228b;

    /* renamed from: c, reason: collision with root package name */
    volatile H3 f15229c;

    static {
        D0 g32;
        try {
            g32 = new C1175j3(AtomicReferenceFieldUpdater.newUpdater(H3.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(H3.class, H3.class, "b"), AtomicReferenceFieldUpdater.newUpdater(J3.class, H3.class, "c"), AtomicReferenceFieldUpdater.newUpdater(J3.class, C1199o2.class, "b"), AtomicReferenceFieldUpdater.newUpdater(J3.class, Object.class, "a"));
            th = null;
        } catch (Throwable th) {
            th = th;
            g32 = new G3();
        }
        Throwable th2 = th;
        f15225f = g32;
        if (th2 != null) {
            f15224e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "<clinit>", "SafeAtomicHelper is broken!", th2);
        }
        f15226g = new Object();
    }

    protected J3() {
    }

    static void d(J3 j32) {
        H3 h32;
        D0 d02;
        C1199o2 c1199o2;
        C1199o2 c1199o22;
        C1199o2 c1199o23;
        do {
            h32 = j32.f15229c;
            d02 = f15225f;
        } while (!d02.e(j32, h32, H3.f15213c));
        while (true) {
            c1199o2 = null;
            if (h32 == null) {
                break;
            }
            Thread thread = h32.f15214a;
            if (thread != null) {
                h32.f15214a = null;
                LockSupport.unpark(thread);
            }
            h32 = h32.f15215b;
        }
        do {
            c1199o22 = j32.f15228b;
        } while (!d02.c(j32, c1199o22, C1199o2.f15541d));
        while (true) {
            c1199o23 = c1199o2;
            c1199o2 = c1199o22;
            if (c1199o2 == null) {
                break;
            }
            c1199o22 = c1199o2.f15544c;
            c1199o2.f15544c = c1199o23;
        }
        while (c1199o23 != null) {
            Runnable runnable = c1199o23.f15542a;
            C1199o2 c1199o24 = c1199o23.f15544c;
            g(runnable, c1199o23.f15543b);
            c1199o23 = c1199o24;
        }
    }

    private final void f(StringBuilder sb) {
        Object obj;
        boolean z5 = false;
        while (true) {
            try {
                try {
                    obj = get();
                    break;
                } catch (InterruptedException unused) {
                    z5 = true;
                } catch (Throwable th) {
                    if (z5) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (CancellationException unused2) {
                sb.append("CANCELLED");
                return;
            } catch (RuntimeException e5) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e5.getClass());
                sb.append(" thrown from get()]");
                return;
            } catch (ExecutionException e6) {
                sb.append("FAILURE, cause=[");
                sb.append(e6.getCause());
                sb.append("]");
                return;
            }
        }
        if (z5) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        sb.append(obj == this ? "this future" : String.valueOf(obj));
        sb.append("]");
    }

    private static void g(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e5) {
            f15224e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "executeListener", "RuntimeException while executing runnable " + String.valueOf(runnable) + " with executor " + String.valueOf(executor), (Throwable) e5);
        }
    }

    private final void h(H3 h32) {
        h32.f15214a = null;
        while (true) {
            H3 h33 = this.f15229c;
            if (h33 != H3.f15213c) {
                H3 h34 = null;
                while (h33 != null) {
                    H3 h35 = h33.f15215b;
                    if (h33.f15214a != null) {
                        h34 = h33;
                    } else if (h34 != null) {
                        h34.f15215b = h35;
                        if (h34.f15214a == null) {
                            break;
                        }
                    } else if (!f15225f.e(this, h33, h35)) {
                        break;
                    }
                    h33 = h35;
                }
                return;
            }
            return;
        }
    }

    private static final Object i(Object obj) {
        if (obj instanceof C1138c1) {
            Throwable th = ((C1138c1) obj).f15454a;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof R1) {
            throw new ExecutionException(((R1) obj).f15404a);
        }
        if (obj == f15226g) {
            return null;
        }
        return obj;
    }

    @Override // com.google.android.gms.internal.play_billing.C0
    public final void b(Runnable runnable, Executor executor) {
        executor.getClass();
        C1199o2 c1199o2 = this.f15228b;
        C1199o2 c1199o22 = C1199o2.f15541d;
        if (c1199o2 != c1199o22) {
            C1199o2 c1199o23 = new C1199o2(runnable, executor);
            do {
                c1199o23.f15544c = c1199o2;
                if (f15225f.c(this, c1199o2, c1199o23)) {
                    return;
                } else {
                    c1199o2 = this.f15228b;
                }
            } while (c1199o2 != c1199o22);
        }
        g(runnable, executor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected String c() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z5) {
        Object obj = this.f15227a;
        if (obj == null) {
            if (f15225f.d(this, obj, f15223d ? new C1138c1(z5, new CancellationException("Future.cancel() was called.")) : z5 ? C1138c1.f15452b : C1138c1.f15453c)) {
                d(this);
                return true;
            }
        }
        return false;
    }

    protected boolean e(Object obj) {
        if (obj == null) {
            obj = f15226g;
        }
        if (!f15225f.d(this, null, obj)) {
            return false;
        }
        d(this);
        return true;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        Object obj;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.f15227a;
        if (obj2 != null) {
            return i(obj2);
        }
        H3 h32 = this.f15229c;
        H3 h33 = H3.f15213c;
        if (h32 != h33) {
            H3 h34 = new H3();
            do {
                D0 d02 = f15225f;
                d02.a(h34, h32);
                if (d02.e(this, h32, h34)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            h(h34);
                            throw new InterruptedException();
                        }
                        obj = this.f15227a;
                    } while (!(obj != null));
                    return i(obj);
                }
                h32 = this.f15229c;
            } while (h32 != h33);
        }
        return i(this.f15227a);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f15227a instanceof C1138c1;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f15227a != null;
    }

    public final String toString() {
        String concat;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.f15227a instanceof C1138c1) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            f(sb);
        } else {
            try {
                concat = c();
            } catch (RuntimeException e5) {
                concat = "Exception thrown from implementation: ".concat(String.valueOf(e5.getClass()));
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
    public final Object get(long j5, TimeUnit timeUnit) {
        long nanos = timeUnit.toNanos(j5);
        if (!Thread.interrupted()) {
            Object obj = this.f15227a;
            if (obj != null) {
                return i(obj);
            }
            long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
            if (nanos >= 1000) {
                H3 h32 = this.f15229c;
                H3 h33 = H3.f15213c;
                if (h32 != h33) {
                    H3 h34 = new H3();
                    do {
                        D0 d02 = f15225f;
                        d02.a(h34, h32);
                        if (d02.e(this, h32, h34)) {
                            do {
                                LockSupport.parkNanos(this, nanos);
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.f15227a;
                                    if (obj2 != null) {
                                        return i(obj2);
                                    }
                                    nanos = nanoTime - System.nanoTime();
                                } else {
                                    h(h34);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            h(h34);
                        } else {
                            h32 = this.f15229c;
                        }
                    } while (h32 != h33);
                }
                return i(this.f15227a);
            }
            while (nanos > 0) {
                Object obj3 = this.f15227a;
                if (obj3 != null) {
                    return i(obj3);
                }
                if (!Thread.interrupted()) {
                    nanos = nanoTime - System.nanoTime();
                } else {
                    throw new InterruptedException();
                }
            }
            String j32 = toString();
            String obj4 = timeUnit.toString();
            Locale locale = Locale.ROOT;
            String lowerCase = obj4.toLowerCase(locale);
            String str = "Waited " + j5 + " " + timeUnit.toString().toLowerCase(locale);
            if (nanos + 1000 < 0) {
                String concat = str.concat(" (plus ");
                long j6 = -nanos;
                long convert = timeUnit.convert(j6, TimeUnit.NANOSECONDS);
                long nanos2 = j6 - timeUnit.toNanos(convert);
                boolean z5 = convert == 0 || nanos2 > 1000;
                if (convert > 0) {
                    String str2 = concat + convert + " " + lowerCase;
                    if (z5) {
                        str2 = str2.concat(",");
                    }
                    concat = str2.concat(" ");
                }
                if (z5) {
                    concat = concat + nanos2 + " nanoseconds ";
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(str + " for " + j32);
        }
        throw new InterruptedException();
    }
}
