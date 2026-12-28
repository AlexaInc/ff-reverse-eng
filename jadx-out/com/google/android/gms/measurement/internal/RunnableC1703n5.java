package com.google.android.gms.measurement.internal;

/* renamed from: com.google.android.gms.measurement.internal.n5, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class RunnableC1703n5 implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ long f19547a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.measurement.internal.C1758v5 f19548b;

    RunnableC1703n5(com.google.android.gms.measurement.internal.C1758v5 c1758v5, long j9) {
        this.f19547a = j9;
        this.f19548b = c1758v5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.gms.measurement.internal.C1758v5.r(this.f19548b, this.f19547a);
    }
}
