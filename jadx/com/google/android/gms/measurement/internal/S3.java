package com.google.android.gms.measurement.internal;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class S3 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.internal.measurement.B0 f15931a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f15932b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f15933c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ boolean f15934d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f15935e;

    S3(AppMeasurementDynamiteService appMeasurementDynamiteService, com.google.android.gms.internal.measurement.B0 b02, String str, String str2, boolean z5) {
        this.f15931a = b02;
        this.f15932b = str;
        this.f15933c = str2;
        this.f15934d = z5;
        this.f15935e = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f15935e.f15720g.O().x(this.f15931a, this.f15932b, this.f15933c, this.f15934d);
    }
}
