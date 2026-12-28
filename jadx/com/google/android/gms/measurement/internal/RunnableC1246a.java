package com.google.android.gms.measurement.internal;

/* renamed from: com.google.android.gms.measurement.internal.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class RunnableC1246a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f16109a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ long f16110b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ C1400w0 f16111c;

    RunnableC1246a(C1400w0 c1400w0, String str, long j5) {
        this.f16109a = str;
        this.f16110b = j5;
        this.f16111c = c1400w0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1400w0.i(this.f16111c, this.f16109a, this.f16110b);
    }
}
