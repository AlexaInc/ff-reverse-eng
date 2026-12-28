package com.google.android.gms.measurement.internal;

/* renamed from: com.google.android.gms.measurement.internal.o5, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class RunnableC1710o5 implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ long f19605a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.measurement.internal.C1758v5 f19606b;

    RunnableC1710o5(com.google.android.gms.measurement.internal.C1758v5 c1758v5, long j9) {
        this.f19605a = j9;
        this.f19606b = c1758v5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.gms.measurement.internal.C1758v5.q(this.f19606b, this.f19605a);
    }
}
