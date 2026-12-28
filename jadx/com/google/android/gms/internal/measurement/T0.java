package com.google.android.gms.internal.measurement;

import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class T0 extends AbstractRunnableC1064s1 {

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ Boolean f14452e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ zzff f14453f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    T0(zzff zzffVar, Boolean bool) {
        super(zzffVar, true);
        this.f14452e = bool;
        this.f14453f = zzffVar;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1064s1
    final void a() {
        InterfaceC1111y0 interfaceC1111y0;
        interfaceC1111y0 = this.f14453f.f14971i;
        ((InterfaceC1111y0) AbstractC2546k.l(interfaceC1111y0)).setMeasurementEnabled(this.f14452e.booleanValue(), this.f14878a);
    }
}
