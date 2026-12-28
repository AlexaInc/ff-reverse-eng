package com.google.android.gms.internal.measurement;

import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class V0 extends AbstractRunnableC1064s1 {

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ zzff f14515e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    V0(zzff zzffVar) {
        super(zzffVar, true);
        this.f14515e = zzffVar;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1064s1
    final void a() {
        InterfaceC1111y0 interfaceC1111y0;
        interfaceC1111y0 = this.f14515e.f14971i;
        ((InterfaceC1111y0) AbstractC2546k.l(interfaceC1111y0)).resetAnalyticsData(this.f14878a);
    }
}
