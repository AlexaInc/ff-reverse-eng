package com.google.android.gms.measurement.internal;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class M5 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ X5 f15867a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ W5 f15868b;

    M5(W5 w5, X5 x5) {
        this.f15867a = x5;
        this.f15868b = w5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        W5 w5 = this.f15868b;
        W5.m(w5, this.f15867a);
        w5.l0();
    }
}
