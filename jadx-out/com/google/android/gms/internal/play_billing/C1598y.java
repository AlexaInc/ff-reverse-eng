package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.y, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1598y {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.internal.play_billing.B f18673a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f18674b;

    /* renamed from: c, reason: collision with root package name */
    private long f18675c;

    /* renamed from: d, reason: collision with root package name */
    private long f18676d;

    C1598y(com.google.android.gms.internal.play_billing.B b9) {
        com.google.android.gms.internal.play_billing.AbstractC1590w.c(b9, "ticker");
        this.f18673a = b9;
    }

    public static com.google.android.gms.internal.play_billing.C1598y b(com.google.android.gms.internal.play_billing.B b9) {
        com.google.android.gms.internal.play_billing.C1598y c1598y = new com.google.android.gms.internal.play_billing.C1598y(b9);
        c1598y.e();
        return c1598y;
    }

    public static com.google.android.gms.internal.play_billing.C1598y c(com.google.android.gms.internal.play_billing.B b9) {
        return new com.google.android.gms.internal.play_billing.C1598y(b9);
    }

    private final long h() {
        return this.f18674b ? (this.f18673a.a() - this.f18676d) + this.f18675c : this.f18675c;
    }

    public final long a(java.util.concurrent.TimeUnit timeUnit) {
        return timeUnit.convert(h(), java.util.concurrent.TimeUnit.NANOSECONDS);
    }

    public final com.google.android.gms.internal.play_billing.C1598y d() {
        this.f18675c = 0L;
        this.f18674b = false;
        return this;
    }

    public final com.google.android.gms.internal.play_billing.C1598y e() {
        com.google.android.gms.internal.play_billing.AbstractC1590w.e(!this.f18674b, "This stopwatch is already running.");
        this.f18674b = true;
        this.f18676d = this.f18673a.a();
        return this;
    }

    public final com.google.android.gms.internal.play_billing.C1598y f() {
        long a9 = this.f18673a.a();
        com.google.android.gms.internal.play_billing.AbstractC1590w.e(this.f18674b, "This stopwatch is already stopped.");
        this.f18674b = false;
        this.f18675c += a9 - this.f18676d;
        return this;
    }

    public final boolean g() {
        return this.f18674b;
    }

    public final java.lang.String toString() {
        java.lang.String str;
        long h9 = h();
        java.util.concurrent.TimeUnit timeUnit = java.util.concurrent.TimeUnit.DAYS;
        java.util.concurrent.TimeUnit timeUnit2 = java.util.concurrent.TimeUnit.NANOSECONDS;
        if (timeUnit.convert(h9, timeUnit2) <= 0) {
            timeUnit = java.util.concurrent.TimeUnit.HOURS;
            if (timeUnit.convert(h9, timeUnit2) <= 0) {
                timeUnit = java.util.concurrent.TimeUnit.MINUTES;
                if (timeUnit.convert(h9, timeUnit2) <= 0) {
                    timeUnit = java.util.concurrent.TimeUnit.SECONDS;
                    if (timeUnit.convert(h9, timeUnit2) <= 0) {
                        timeUnit = java.util.concurrent.TimeUnit.MILLISECONDS;
                        if (timeUnit.convert(h9, timeUnit2) <= 0) {
                            timeUnit = java.util.concurrent.TimeUnit.MICROSECONDS;
                            if (timeUnit.convert(h9, timeUnit2) <= 0) {
                                timeUnit = timeUnit2;
                            }
                        }
                    }
                }
            }
        }
        java.lang.String format = java.lang.String.format(java.util.Locale.ROOT, "%.4g", java.lang.Double.valueOf(h9 / timeUnit2.convert(1L, timeUnit)));
        switch (com.google.android.gms.internal.play_billing.AbstractC1594x.f18671a[timeUnit.ordinal()]) {
            case 1:
                str = "ns";
                break;
            case 2:
                str = "μs";
                break;
            case 3:
                str = "ms";
                break;
            case 4:
                str = "s";
                break;
            case 5:
                str = "min";
                break;
            case 6:
                str = "h";
                break;
            case 7:
                str = "d";
                break;
            default:
                throw new java.lang.AssertionError();
        }
        return format + " " + str;
    }
}
