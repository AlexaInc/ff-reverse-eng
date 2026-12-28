package com.google.android.gms.measurement.internal;

/* renamed from: com.google.android.gms.measurement.internal.o5, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class RunnableC1350o5 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ long f16522a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ C1398v5 f16523b;

    RunnableC1350o5(C1398v5 c1398v5, long j5) {
        this.f16522a = j5;
        this.f16523b = c1398v5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1398v5.q(this.f16523b, this.f16522a);
    }
}
