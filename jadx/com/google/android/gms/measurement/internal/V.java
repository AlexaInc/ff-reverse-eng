package com.google.android.gms.measurement.internal;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class V implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ long f15973a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ C1400w0 f15974b;

    V(C1400w0 c1400w0, long j5) {
        this.f15973a = j5;
        this.f15974b = c1400w0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f15974b.q(this.f15973a);
    }
}
