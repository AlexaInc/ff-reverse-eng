package com.google.android.gms.measurement.internal;

import android.util.Log;
import r4.InterfaceC2339n;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class A3 implements InterfaceC2339n {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ X2 f15716a;

    A3(B3 b32, X2 x22) {
        this.f15716a = x22;
    }

    @Override // r4.InterfaceC2339n
    public final boolean zza() {
        X2 x22 = this.f15716a;
        return x22.q() && Log.isLoggable(x22.b().D(), 3);
    }
}
