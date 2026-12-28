package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class F3 {

    /* renamed from: a, reason: collision with root package name */
    private static E3 f14262a;

    public static synchronized E3 a() {
        E3 e32;
        synchronized (F3.class) {
            try {
                if (f14262a == null) {
                    b(new I3());
                }
                e32 = f14262a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return e32;
    }

    public static synchronized void b(E3 e32) {
        synchronized (F3.class) {
            if (f14262a != null) {
                throw new IllegalStateException("init() already called");
            }
            f14262a = e32;
        }
    }
}
