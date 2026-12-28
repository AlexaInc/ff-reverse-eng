package com.google.android.gms.measurement.internal;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class W2 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ B3 f15984a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ X2 f15985b;

    W2(X2 x22, B3 b32) {
        this.f15984a = b32;
        this.f15985b = x22;
    }

    @Override // java.lang.Runnable
    public final void run() {
        X2 x22 = this.f15985b;
        B3 b32 = this.f15984a;
        X2.h(x22, b32);
        x22.m(b32.f15735g);
    }
}
