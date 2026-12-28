package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class E5 implements r4.M {

    /* renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.internal.measurement.I0 f15782a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f15783b;

    E5(AppMeasurementDynamiteService appMeasurementDynamiteService, com.google.android.gms.internal.measurement.I0 i02) {
        this.f15783b = appMeasurementDynamiteService;
        this.f15782a = i02;
    }

    @Override // r4.M
    public final void a(String str, String str2, Bundle bundle, long j5) {
        try {
            this.f15782a.w1(str, str2, bundle, j5);
        } catch (RemoteException e5) {
            X2 x22 = this.f15783b.f15720g;
            if (x22 != null) {
                x22.b().w().b("Event interceptor threw exception", e5);
            }
        }
    }
}
