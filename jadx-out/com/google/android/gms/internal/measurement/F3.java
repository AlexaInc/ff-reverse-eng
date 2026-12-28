package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class F3 {

    /* renamed from: a, reason: collision with root package name */
    private static com.google.android.gms.internal.measurement.E3 f17345a;

    public static synchronized com.google.android.gms.internal.measurement.E3 a() {
        com.google.android.gms.internal.measurement.E3 e32;
        synchronized (com.google.android.gms.internal.measurement.F3.class) {
            try {
                if (f17345a == null) {
                    b(new com.google.android.gms.internal.measurement.I3());
                }
                e32 = f17345a;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return e32;
    }

    public static synchronized void b(com.google.android.gms.internal.measurement.E3 e32) {
        synchronized (com.google.android.gms.internal.measurement.F3.class) {
            if (f17345a != null) {
                throw new java.lang.IllegalStateException("init() already called");
            }
            f17345a = e32;
        }
    }
}
