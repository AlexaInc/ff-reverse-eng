package com.google.android.gms.internal.play_billing;

import android.os.SystemClock;

/* renamed from: com.google.android.gms.internal.play_billing.o, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC1196o {

    /* renamed from: a, reason: collision with root package name */
    private static final B f15537a;

    static {
        B c1191n;
        try {
            SystemClock.elapsedRealtimeNanos();
            c1191n = new C1186m();
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            c1191n = new C1191n();
        }
        f15537a = c1191n;
    }

    public static B a() {
        return f15537a;
    }
}
