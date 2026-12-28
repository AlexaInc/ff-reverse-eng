package com.google.android.gms.measurement.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
final class V implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ long f19056a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.measurement.internal.C1760w0 f19057b;

    V(com.google.android.gms.measurement.internal.C1760w0 c1760w0, long j9) {
        this.f19056a = j9;
        this.f19057b = c1760w0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f19057b.q(this.f19056a);
    }
}
