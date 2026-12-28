package com.google.android.gms.measurement.internal;

/* renamed from: com.google.android.gms.measurement.internal.z3, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class RunnableC1424z3 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.internal.measurement.B0 f16695a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ zzbh f16696b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f16697c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f16698d;

    RunnableC1424z3(AppMeasurementDynamiteService appMeasurementDynamiteService, com.google.android.gms.internal.measurement.B0 b02, zzbh zzbhVar, String str) {
        this.f16695a = b02;
        this.f16696b = zzbhVar;
        this.f16697c = str;
        this.f16698d = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16698d.f15720g.O().A(this.f16695a, this.f16696b, this.f16697c);
    }
}
