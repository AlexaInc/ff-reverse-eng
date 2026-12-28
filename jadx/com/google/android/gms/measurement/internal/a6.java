package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class a6 implements r4.N {

    /* renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.internal.measurement.I0 f16121a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f16122b;

    a6(AppMeasurementDynamiteService appMeasurementDynamiteService, com.google.android.gms.internal.measurement.I0 i02) {
        this.f16122b = appMeasurementDynamiteService;
        this.f16121a = i02;
    }

    @Override // r4.N
    public final void a(String str, String str2, Bundle bundle, long j5) {
        try {
            this.f16121a.w1(str, str2, bundle, j5);
        } catch (RemoteException e5) {
            X2 x22 = this.f16122b.f15720g;
            if (x22 != null) {
                x22.b().w().b("Event listener threw exception", e5);
            }
        }
    }
}
