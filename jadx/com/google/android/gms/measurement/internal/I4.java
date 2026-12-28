package com.google.android.gms.measurement.internal;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class I4 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.internal.measurement.B0 f15836a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f15837b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f15838c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f15839d;

    I4(AppMeasurementDynamiteService appMeasurementDynamiteService, com.google.android.gms.internal.measurement.B0 b02, String str, String str2) {
        this.f15836a = b02;
        this.f15837b = str;
        this.f15838c = str2;
        this.f15839d = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f15839d.f15720g.O().t(this.f15836a, this.f15837b, this.f15838c);
    }
}
