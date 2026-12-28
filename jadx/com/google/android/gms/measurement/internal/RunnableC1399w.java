package com.google.android.gms.measurement.internal;

/* renamed from: com.google.android.gms.measurement.internal.w, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class RunnableC1399w implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f16636a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ long f16637b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ C1400w0 f16638c;

    RunnableC1399w(C1400w0 c1400w0, String str, long j5) {
        this.f16636a = str;
        this.f16637b = j5;
        this.f16638c = c1400w0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1400w0.j(this.f16638c, this.f16636a, this.f16637b);
    }
}
