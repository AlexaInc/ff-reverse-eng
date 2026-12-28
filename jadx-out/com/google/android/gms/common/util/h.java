package com.google.android.gms.common.util;

/* loaded from: /home/user/ff_apk/classes.dex */
public class h implements com.google.android.gms.common.util.e {

    /* renamed from: a, reason: collision with root package name */
    private static final com.google.android.gms.common.util.h f16123a = new com.google.android.gms.common.util.h();

    private h() {
    }

    public static com.google.android.gms.common.util.e d() {
        return f16123a;
    }

    @Override // com.google.android.gms.common.util.e
    public final long a() {
        return java.lang.System.currentTimeMillis();
    }

    @Override // com.google.android.gms.common.util.e
    public final long b() {
        return java.lang.System.nanoTime();
    }

    @Override // com.google.android.gms.common.util.e
    public final long c() {
        return android.os.SystemClock.elapsedRealtime();
    }
}
