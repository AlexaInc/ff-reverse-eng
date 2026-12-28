package com.google.firebase;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class m {
    public static com.google.firebase.m a(long j9, long j10, long j11) {
        return new com.google.firebase.a(j9, j10, j11);
    }

    public static com.google.firebase.m e() {
        return a(java.lang.System.currentTimeMillis(), android.os.SystemClock.elapsedRealtime(), android.os.SystemClock.uptimeMillis());
    }

    public abstract long b();

    public abstract long c();

    public abstract long d();
}
