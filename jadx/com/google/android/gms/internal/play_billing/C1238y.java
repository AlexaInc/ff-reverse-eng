package com.google.android.gms.internal.play_billing;

import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* renamed from: com.google.android.gms.internal.play_billing.y, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1238y {

    /* renamed from: a, reason: collision with root package name */
    private final B f15590a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f15591b;

    /* renamed from: c, reason: collision with root package name */
    private long f15592c;

    /* renamed from: d, reason: collision with root package name */
    private long f15593d;

    C1238y(B b5) {
        AbstractC1230w.c(b5, "ticker");
        this.f15590a = b5;
    }

    public static C1238y b(B b5) {
        C1238y c1238y = new C1238y(b5);
        c1238y.e();
        return c1238y;
    }

    public static C1238y c(B b5) {
        return new C1238y(b5);
    }

    private final long h() {
        return this.f15591b ? (this.f15590a.a() - this.f15593d) + this.f15592c : this.f15592c;
    }

    public final long a(TimeUnit timeUnit) {
        return timeUnit.convert(h(), TimeUnit.NANOSECONDS);
    }

    public final C1238y d() {
        this.f15592c = 0L;
        this.f15591b = false;
        return this;
    }

    public final C1238y e() {
        AbstractC1230w.e(!this.f15591b, "This stopwatch is already running.");
        this.f15591b = true;
        this.f15593d = this.f15590a.a();
        return this;
    }

    public final C1238y f() {
        long a5 = this.f15590a.a();
        AbstractC1230w.e(this.f15591b, "This stopwatch is already stopped.");
        this.f15591b = false;
        this.f15592c += a5 - this.f15593d;
        return this;
    }

    public final boolean g() {
        return this.f15591b;
    }

    public final String toString() {
        String str;
        long h5 = h();
        TimeUnit timeUnit = TimeUnit.DAYS;
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        if (timeUnit.convert(h5, timeUnit2) <= 0) {
            timeUnit = TimeUnit.HOURS;
            if (timeUnit.convert(h5, timeUnit2) <= 0) {
                timeUnit = TimeUnit.MINUTES;
                if (timeUnit.convert(h5, timeUnit2) <= 0) {
                    timeUnit = TimeUnit.SECONDS;
                    if (timeUnit.convert(h5, timeUnit2) <= 0) {
                        timeUnit = TimeUnit.MILLISECONDS;
                        if (timeUnit.convert(h5, timeUnit2) <= 0) {
                            timeUnit = TimeUnit.MICROSECONDS;
                            if (timeUnit.convert(h5, timeUnit2) <= 0) {
                                timeUnit = timeUnit2;
                            }
                        }
                    }
                }
            }
        }
        String format = String.format(Locale.ROOT, "%.4g", Double.valueOf(h5 / timeUnit2.convert(1L, timeUnit)));
        switch (AbstractC1234x.f15588a[timeUnit.ordinal()]) {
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
                throw new AssertionError();
        }
        return format + " " + str;
    }
}
