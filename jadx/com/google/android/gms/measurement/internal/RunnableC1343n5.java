package com.google.android.gms.measurement.internal;

/* renamed from: com.google.android.gms.measurement.internal.n5, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class RunnableC1343n5 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ long f16464a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ C1398v5 f16465b;

    RunnableC1343n5(C1398v5 c1398v5, long j5) {
        this.f16464a = j5;
        this.f16465b = c1398v5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1398v5.r(this.f16465b, this.f16464a);
    }
}
