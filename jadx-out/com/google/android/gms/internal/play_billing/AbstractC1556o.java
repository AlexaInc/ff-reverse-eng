package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.o, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC1556o {

    /* renamed from: a, reason: collision with root package name */
    private static final com.google.android.gms.internal.play_billing.B f18620a;

    static {
        com.google.android.gms.internal.play_billing.B c1551n;
        try {
            android.os.SystemClock.elapsedRealtimeNanos();
            c1551n = new com.google.android.gms.internal.play_billing.C1546m();
        } catch (java.lang.Throwable unused) {
            android.os.SystemClock.elapsedRealtime();
            c1551n = new com.google.android.gms.internal.play_billing.C1551n();
        }
        f18620a = c1551n;
    }

    public static com.google.android.gms.internal.play_billing.B a() {
        return f18620a;
    }
}
