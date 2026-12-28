package com.google.android.gms.measurement.internal;

/* renamed from: com.google.android.gms.measurement.internal.w, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class RunnableC1759w implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ java.lang.String f19719a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ long f19720b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.measurement.internal.C1760w0 f19721c;

    RunnableC1759w(com.google.android.gms.measurement.internal.C1760w0 c1760w0, java.lang.String str, long j9) {
        this.f19719a = str;
        this.f19720b = j9;
        this.f19721c = c1760w0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.gms.measurement.internal.C1760w0.j(this.f19721c, this.f19719a, this.f19720b);
    }
}
