package com.google.android.gms.measurement.internal;

/* renamed from: com.google.android.gms.measurement.internal.j5, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class RunnableC1315j5 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.internal.measurement.B0 f16371a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f16372b;

    RunnableC1315j5(AppMeasurementDynamiteService appMeasurementDynamiteService, com.google.android.gms.internal.measurement.B0 b02) {
        this.f16371a = b02;
        this.f16372b = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AppMeasurementDynamiteService appMeasurementDynamiteService = this.f16372b;
        appMeasurementDynamiteService.f15720g.Q().H(this.f16371a, appMeasurementDynamiteService.f15720g.n());
    }
}
