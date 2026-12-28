package com.google.android.gms.measurement.internal;

/* renamed from: com.google.android.gms.measurement.internal.d3, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class RunnableC1271d3 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.internal.measurement.B0 f16147a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f16148b;

    RunnableC1271d3(AppMeasurementDynamiteService appMeasurementDynamiteService, com.google.android.gms.internal.measurement.B0 b02) {
        this.f16147a = b02;
        this.f16148b = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16148b.f15720g.O().r(this.f16147a);
    }
}
