package com.google.android.gms.internal.play_billing;

import j$.util.Objects;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: com.google.android.gms.internal.play_billing.m0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class AbstractC1187m0 extends J0 implements C0 {

    /* renamed from: d, reason: collision with root package name */
    static final Object f15526d = new Object();

    /* renamed from: e, reason: collision with root package name */
    static final B0 f15527e = new B0(AbstractC1157g0.class);

    /* renamed from: f, reason: collision with root package name */
    static final boolean f15528f;

    /* renamed from: g, reason: collision with root package name */
    private static final AbstractC1162h0 f15529g;

    /* renamed from: a, reason: collision with root package name */
    volatile Object f15530a;

    /* renamed from: b, reason: collision with root package name */
    volatile C1147e0 f15531b;

    /* renamed from: c, reason: collision with root package name */
    volatile C1182l0 f15532c;

    static {
        boolean z5;
        Throwable th;
        Throwable th2;
        AbstractC1162h0 c1172j0;
        try {
            z5 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z5 = false;
        }
        f15528f = z5;
        String property = System.getProperty("java.runtime.name", "");
        AbstractC1211r0 abstractC1211r0 = null;
        if (property == null || property.contains("Android")) {
            try {
                c1172j0 = new C1177k0(abstractC1211r0);
            } catch (Error | Exception e5) {
                try {
                    c1172j0 = new C1167i0(abstractC1211r0);
                    th = null;
                    th2 = e5;
                } catch (Error | Exception e6) {
                    th = e6;
                    th2 = e5;
                    c1172j0 = new C1172j0(abstractC1211r0);
                }
            }
        } else {
            try {
                c1172j0 = new C1167i0(abstractC1211r0);
            } catch (NoClassDefFoundError unused2) {
                c1172j0 = new C1172j0(abstractC1211r0);
            }
        }
        th = null;
        th2 = null;
        f15529g = c1172j0;
        if (th != null) {
            B0 b02 = f15527e;
            Logger a5 = b02.a();
            Level level = Level.SEVERE;
            a5.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            b02.a().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    AbstractC1187m0() {
    }

    private final void d(C1182l0 c1182l0) {
        c1182l0.f15521a = null;
        while (true) {
            C1182l0 c1182l02 = this.f15532c;
            if (c1182l02 != C1182l0.f15520c) {
                C1182l0 c1182l03 = null;
                while (c1182l02 != null) {
                    C1182l0 c1182l04 = c1182l02.f15522b;
                    if (c1182l02.f15521a != null) {
                        c1182l03 = c1182l02;
                    } else if (c1182l03 != null) {
                        c1182l03.f15522b = c1182l04;
                        if (c1182l03.f15521a == null) {
                            break;
                        }
                    } else if (!f15529g.g(this, c1182l02, c1182l04)) {
                        break;
                    }
                    c1182l02 = c1182l04;
                }
                return;
            }
            return;
        }
    }

    static boolean k(AbstractC1187m0 abstractC1187m0, Object obj, Object obj2) {
        return f15529g.f(abstractC1187m0, obj, obj2);
    }

    final C1147e0 e(C1147e0 c1147e0) {
        return f15529g.a(this, c1147e0);
    }

    final Object f() {
        Object obj;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.f15530a;
        if ((obj2 != null) && AbstractC1157g0.q(obj2)) {
            return AbstractC1157g0.m(obj2);
        }
        C1182l0 c1182l0 = this.f15532c;
        if (c1182l0 != C1182l0.f15520c) {
            C1182l0 c1182l02 = new C1182l0();
            do {
                AbstractC1162h0 abstractC1162h0 = f15529g;
                abstractC1162h0.c(c1182l02, c1182l0);
                if (abstractC1162h0.g(this, c1182l0, c1182l02)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            d(c1182l02);
                            throw new InterruptedException();
                        }
                        obj = this.f15530a;
                    } while (!((obj != null) & AbstractC1157g0.q(obj)));
                    return AbstractC1157g0.m(obj);
                }
                c1182l0 = this.f15532c;
            } while (c1182l0 != C1182l0.f15520c);
        }
        Object obj3 = this.f15530a;
        Objects.requireNonNull(obj3);
        return AbstractC1157g0.m(obj3);
    }

    final Object g(long j5, TimeUnit timeUnit) {
        long nanos = timeUnit.toNanos(j5);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f15530a;
        boolean z5 = true;
        if ((obj != null) && AbstractC1157g0.q(obj)) {
            return AbstractC1157g0.m(obj);
        }
        long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            C1182l0 c1182l0 = this.f15532c;
            if (c1182l0 != C1182l0.f15520c) {
                C1182l0 c1182l02 = new C1182l0();
                do {
                    AbstractC1162h0 abstractC1162h0 = f15529g;
                    abstractC1162h0.c(c1182l02, c1182l0);
                    if (abstractC1162h0.g(this, c1182l0, c1182l02)) {
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                d(c1182l02);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f15530a;
                            if ((obj2 != null) && AbstractC1157g0.q(obj2)) {
                                return AbstractC1157g0.m(obj2);
                            }
                            nanos = nanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        d(c1182l02);
                    } else {
                        c1182l0 = this.f15532c;
                    }
                } while (c1182l0 != C1182l0.f15520c);
            }
            Object obj3 = this.f15530a;
            Objects.requireNonNull(obj3);
            return AbstractC1157g0.m(obj3);
        }
        while (nanos > 0) {
            Object obj4 = this.f15530a;
            if ((obj4 != null) && AbstractC1157g0.q(obj4)) {
                return AbstractC1157g0.m(obj4);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = nanoTime - System.nanoTime();
        }
        String obj5 = toString();
        String obj6 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = obj6.toLowerCase(locale);
        String str = "Waited " + j5 + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String concat = str.concat(" (plus ");
            long j6 = -nanos;
            long convert = timeUnit.convert(j6, TimeUnit.NANOSECONDS);
            long nanos2 = j6 - timeUnit.toNanos(convert);
            if (convert != 0 && nanos2 <= 1000) {
                z5 = false;
            }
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
        throw new TimeoutException(str + " for " + obj5);
    }

    final void i() {
        for (C1182l0 b5 = f15529g.b(this, C1182l0.f15520c); b5 != null; b5 = b5.f15522b) {
            Thread thread = b5.f15521a;
            if (thread != null) {
                b5.f15521a = null;
                LockSupport.unpark(thread);
            }
        }
    }

    final boolean j(C1147e0 c1147e0, C1147e0 c1147e02) {
        return f15529g.e(this, c1147e0, c1147e02);
    }
}
