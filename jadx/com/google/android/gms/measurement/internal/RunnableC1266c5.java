package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;

/* renamed from: com.google.android.gms.measurement.internal.c5, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class RunnableC1266c5 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ ServiceConnectionC1294g5 f16144a;

    RunnableC1266c5(ServiceConnectionC1294g5 serviceConnectionC1294g5) {
        this.f16144a = serviceConnectionC1294g5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1301h5 c1301h5 = this.f16144a.f16200c;
        X2 x22 = c1301h5.f16617a;
        Context c5 = x22.c();
        x22.a();
        C1301h5.j0(c1301h5, new ComponentName(c5, "com.google.android.gms.measurement.AppMeasurementService"));
    }
}
