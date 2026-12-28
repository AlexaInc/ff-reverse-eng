package com.google.android.gms.measurement.internal;

/* renamed from: com.google.android.gms.measurement.internal.k4, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class RunnableC1321k4 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ C1417y3 f16381a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ long f16382b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ boolean f16383c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ C1342n4 f16384d;

    RunnableC1321k4(C1342n4 c1342n4, C1417y3 c1417y3, long j5, boolean z5) {
        this.f16381a = c1417y3;
        this.f16382b = j5;
        this.f16383c = z5;
        this.f16384d = c1342n4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1342n4 c1342n4 = this.f16384d;
        C1417y3 c1417y3 = this.f16381a;
        c1342n4.X(c1417y3);
        C1342n4.r(c1342n4, c1417y3, this.f16382b, false, this.f16383c);
    }
}
