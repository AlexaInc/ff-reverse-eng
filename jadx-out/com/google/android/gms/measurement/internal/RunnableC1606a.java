package com.google.android.gms.measurement.internal;

/* renamed from: com.google.android.gms.measurement.internal.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class RunnableC1606a implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ java.lang.String f19192a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ long f19193b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.measurement.internal.C1760w0 f19194c;

    RunnableC1606a(com.google.android.gms.measurement.internal.C1760w0 c1760w0, java.lang.String str, long j9) {
        this.f19192a = str;
        this.f19193b = j9;
        this.f19194c = c1760w0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.gms.measurement.internal.C1760w0.i(this.f19194c, this.f19192a, this.f19193b);
    }
}
