package com.google.android.gms.internal.measurement;

import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class S0 extends AbstractRunnableC1064s1 {

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ zzdj f14445e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ String f14446f;

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ String f14447g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ zzff f14448h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    S0(zzff zzffVar, zzdj zzdjVar, String str, String str2) {
        super(zzffVar, true);
        this.f14445e = zzdjVar;
        this.f14446f = str;
        this.f14447g = str2;
        this.f14448h = zzffVar;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1064s1
    final void a() {
        InterfaceC1111y0 interfaceC1111y0;
        interfaceC1111y0 = this.f14448h.f14971i;
        ((InterfaceC1111y0) AbstractC2546k.l(interfaceC1111y0)).setCurrentScreenByScionActivityInfo(this.f14445e, this.f14446f, this.f14447g, this.f14878a);
    }
}
