package com.google.android.gms.internal.measurement;

import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class R0 extends AbstractRunnableC1064s1 {

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f14442e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ zzff f14443f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    R0(zzff zzffVar, String str) {
        super(zzffVar, true);
        this.f14442e = str;
        this.f14443f = zzffVar;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1064s1
    final void a() {
        InterfaceC1111y0 interfaceC1111y0;
        interfaceC1111y0 = this.f14443f.f14971i;
        ((InterfaceC1111y0) AbstractC2546k.l(interfaceC1111y0)).setUserId(this.f14442e, this.f14878a);
    }
}
