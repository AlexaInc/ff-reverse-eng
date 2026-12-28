package com.google.android.gms.measurement.internal;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class A4 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ C1397v4 f15717a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ long f15718b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ C4 f15719c;

    A4(C4 c42, C1397v4 c1397v4, long j5) {
        this.f15717a = c1397v4;
        this.f15718b = j5;
        this.f15719c = c42;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4 c42 = this.f15719c;
        c42.q(this.f15717a, false, this.f15718b);
        c42.f15749e = null;
        c42.f16617a.O().F(null);
    }
}
