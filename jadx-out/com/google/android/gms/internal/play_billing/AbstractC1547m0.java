package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.m0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
abstract class AbstractC1547m0 extends com.google.android.gms.internal.play_billing.J0 implements com.google.android.gms.internal.play_billing.C0 {

    /* renamed from: d, reason: collision with root package name */
    static final java.lang.Object f18609d = new java.lang.Object();

    /* renamed from: e, reason: collision with root package name */
    static final com.google.android.gms.internal.play_billing.B0 f18610e = new com.google.android.gms.internal.play_billing.B0(com.google.android.gms.internal.play_billing.AbstractC1517g0.class);

    /* renamed from: f, reason: collision with root package name */
    static final boolean f18611f;

    /* renamed from: g, reason: collision with root package name */
    private static final com.google.android.gms.internal.play_billing.AbstractC1522h0 f18612g;

    /* renamed from: a, reason: collision with root package name */
    volatile java.lang.Object f18613a;

    /* renamed from: b, reason: collision with root package name */
    volatile com.google.android.gms.internal.play_billing.C1507e0 f18614b;

    /* renamed from: c, reason: collision with root package name */
    volatile com.google.android.gms.internal.play_billing.C1542l0 f18615c;

    static {
        boolean z9;
        java.lang.Throwable th;
        java.lang.Throwable th2;
        com.google.android.gms.internal.play_billing.AbstractC1522h0 c1532j0;
        try {
            z9 = java.lang.Boolean.parseBoolean(java.lang.System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (java.lang.SecurityException unused) {
            z9 = false;
        }
        f18611f = z9;
        java.lang.String property = java.lang.System.getProperty("java.runtime.name", "");
        com.google.android.gms.internal.play_billing.AbstractC1571r0 abstractC1571r0 = null;
        if (property == null || property.contains("Android")) {
            try {
                c1532j0 = new com.google.android.gms.internal.play_billing.C1537k0(abstractC1571r0);
            } catch (java.lang.Error | java.lang.Exception e9) {
                try {
                    c1532j0 = new com.google.android.gms.internal.play_billing.C1527i0(abstractC1571r0);
                    th = null;
                    th2 = e9;
                } catch (java.lang.Error | java.lang.Exception e10) {
                    th = e10;
                    th2 = e9;
                    c1532j0 = new com.google.android.gms.internal.play_billing.C1532j0(abstractC1571r0);
                }
            }
        } else {
            try {
                c1532j0 = new com.google.android.gms.internal.play_billing.C1527i0(abstractC1571r0);
            } catch (java.lang.NoClassDefFoundError unused2) {
                c1532j0 = new com.google.android.gms.internal.play_billing.C1532j0(abstractC1571r0);
            }
        }
        th = null;
        th2 = null;
        f18612g = c1532j0;
        if (th != null) {
            com.google.android.gms.internal.play_billing.B0 b02 = f18610e;
            java.util.logging.Logger a9 = b02.a();
            java.util.logging.Level level = java.util.logging.Level.SEVERE;
            a9.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            b02.a().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    AbstractC1547m0() {
    }

    private final void d(com.google.android.gms.internal.play_billing.C1542l0 c1542l0) {
        c1542l0.f18604a = null;
        while (true) {
            com.google.android.gms.internal.play_billing.C1542l0 c1542l02 = this.f18615c;
            if (c1542l02 != com.google.android.gms.internal.play_billing.C1542l0.f18603c) {
                com.google.android.gms.internal.play_billing.C1542l0 c1542l03 = null;
                while (c1542l02 != null) {
                    com.google.android.gms.internal.play_billing.C1542l0 c1542l04 = c1542l02.f18605b;
                    if (c1542l02.f18604a != null) {
                        c1542l03 = c1542l02;
                    } else if (c1542l03 != null) {
                        c1542l03.f18605b = c1542l04;
                        if (c1542l03.f18604a == null) {
                            break;
                        }
                    } else if (!f18612g.g(this, c1542l02, c1542l04)) {
                        break;
                    }
                    c1542l02 = c1542l04;
                }
                return;
            }
            return;
        }
    }

    static boolean k(com.google.android.gms.internal.play_billing.AbstractC1547m0 abstractC1547m0, java.lang.Object obj, java.lang.Object obj2) {
        return f18612g.f(abstractC1547m0, obj, obj2);
    }

    final com.google.android.gms.internal.play_billing.C1507e0 e(com.google.android.gms.internal.play_billing.C1507e0 c1507e0) {
        return f18612g.a(this, c1507e0);
    }

    final java.lang.Object f() {
        java.lang.Object obj;
        if (java.lang.Thread.interrupted()) {
            throw new java.lang.InterruptedException();
        }
        java.lang.Object obj2 = this.f18613a;
        if ((obj2 != null) && com.google.android.gms.internal.play_billing.AbstractC1517g0.q(obj2)) {
            return com.google.android.gms.internal.play_billing.AbstractC1517g0.m(obj2);
        }
        com.google.android.gms.internal.play_billing.C1542l0 c1542l0 = this.f18615c;
        if (c1542l0 != com.google.android.gms.internal.play_billing.C1542l0.f18603c) {
            com.google.android.gms.internal.play_billing.C1542l0 c1542l02 = new com.google.android.gms.internal.play_billing.C1542l0();
            do {
                com.google.android.gms.internal.play_billing.AbstractC1522h0 abstractC1522h0 = f18612g;
                abstractC1522h0.c(c1542l02, c1542l0);
                if (abstractC1522h0.g(this, c1542l0, c1542l02)) {
                    do {
                        java.util.concurrent.locks.LockSupport.park(this);
                        if (java.lang.Thread.interrupted()) {
                            d(c1542l02);
                            throw new java.lang.InterruptedException();
                        }
                        obj = this.f18613a;
                    } while (!((obj != null) & com.google.android.gms.internal.play_billing.AbstractC1517g0.q(obj)));
                    return com.google.android.gms.internal.play_billing.AbstractC1517g0.m(obj);
                }
                c1542l0 = this.f18615c;
            } while (c1542l0 != com.google.android.gms.internal.play_billing.C1542l0.f18603c);
        }
        java.lang.Object obj3 = this.f18613a;
        j$.util.Objects.requireNonNull(obj3);
        return com.google.android.gms.internal.play_billing.AbstractC1517g0.m(obj3);
    }

    final java.lang.Object g(long j9, java.util.concurrent.TimeUnit timeUnit) {
        long nanos = timeUnit.toNanos(j9);
        if (java.lang.Thread.interrupted()) {
            throw new java.lang.InterruptedException();
        }
        java.lang.Object obj = this.f18613a;
        boolean z9 = true;
        if ((obj != null) && com.google.android.gms.internal.play_billing.AbstractC1517g0.q(obj)) {
            return com.google.android.gms.internal.play_billing.AbstractC1517g0.m(obj);
        }
        long nanoTime = nanos > 0 ? java.lang.System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            com.google.android.gms.internal.play_billing.C1542l0 c1542l0 = this.f18615c;
            if (c1542l0 != com.google.android.gms.internal.play_billing.C1542l0.f18603c) {
                com.google.android.gms.internal.play_billing.C1542l0 c1542l02 = new com.google.android.gms.internal.play_billing.C1542l0();
                do {
                    com.google.android.gms.internal.play_billing.AbstractC1522h0 abstractC1522h0 = f18612g;
                    abstractC1522h0.c(c1542l02, c1542l0);
                    if (abstractC1522h0.g(this, c1542l0, c1542l02)) {
                        do {
                            java.util.concurrent.locks.LockSupport.parkNanos(this, java.lang.Math.min(nanos, 2147483647999999999L));
                            if (java.lang.Thread.interrupted()) {
                                d(c1542l02);
                                throw new java.lang.InterruptedException();
                            }
                            java.lang.Object obj2 = this.f18613a;
                            if ((obj2 != null) && com.google.android.gms.internal.play_billing.AbstractC1517g0.q(obj2)) {
                                return com.google.android.gms.internal.play_billing.AbstractC1517g0.m(obj2);
                            }
                            nanos = nanoTime - java.lang.System.nanoTime();
                        } while (nanos >= 1000);
                        d(c1542l02);
                    } else {
                        c1542l0 = this.f18615c;
                    }
                } while (c1542l0 != com.google.android.gms.internal.play_billing.C1542l0.f18603c);
            }
            java.lang.Object obj3 = this.f18613a;
            j$.util.Objects.requireNonNull(obj3);
            return com.google.android.gms.internal.play_billing.AbstractC1517g0.m(obj3);
        }
        while (nanos > 0) {
            java.lang.Object obj4 = this.f18613a;
            if ((obj4 != null) && com.google.android.gms.internal.play_billing.AbstractC1517g0.q(obj4)) {
                return com.google.android.gms.internal.play_billing.AbstractC1517g0.m(obj4);
            }
            if (java.lang.Thread.interrupted()) {
                throw new java.lang.InterruptedException();
            }
            nanos = nanoTime - java.lang.System.nanoTime();
        }
        java.lang.String obj5 = toString();
        java.lang.String obj6 = timeUnit.toString();
        java.util.Locale locale = java.util.Locale.ROOT;
        java.lang.String lowerCase = obj6.toLowerCase(locale);
        java.lang.String str = "Waited " + j9 + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            java.lang.String concat = str.concat(" (plus ");
            long j10 = -nanos;
            long convert = timeUnit.convert(j10, java.util.concurrent.TimeUnit.NANOSECONDS);
            long nanos2 = j10 - timeUnit.toNanos(convert);
            if (convert != 0 && nanos2 <= 1000) {
                z9 = false;
            }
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
        throw new java.util.concurrent.TimeoutException(str + " for " + obj5);
    }

    final void i() {
        for (com.google.android.gms.internal.play_billing.C1542l0 b9 = f18612g.b(this, com.google.android.gms.internal.play_billing.C1542l0.f18603c); b9 != null; b9 = b9.f18605b) {
            java.lang.Thread thread = b9.f18604a;
            if (thread != null) {
                b9.f18604a = null;
                java.util.concurrent.locks.LockSupport.unpark(thread);
            }
        }
    }

    final boolean j(com.google.android.gms.internal.play_billing.C1507e0 c1507e0, com.google.android.gms.internal.play_billing.C1507e0 c1507e02) {
        return f18612g.e(this, c1507e0, c1507e02);
    }
}
