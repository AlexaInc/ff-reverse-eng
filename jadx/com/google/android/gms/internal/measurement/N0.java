package com.google.android.gms.internal.measurement;

import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class N0 extends AbstractRunnableC1064s1 {

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f14395e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ String f14396f;

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ Object f14397g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ boolean f14398h;

    /* renamed from: i, reason: collision with root package name */
    final /* synthetic */ zzff f14399i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    N0(zzff zzffVar, String str, String str2, Object obj, boolean z5) {
        super(zzffVar, true);
        this.f14395e = str;
        this.f14396f = str2;
        this.f14397g = obj;
        this.f14398h = z5;
        this.f14399i = zzffVar;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1064s1
    final void a() {
        InterfaceC1111y0 interfaceC1111y0;
        interfaceC1111y0 = this.f14399i.f14971i;
        ((InterfaceC1111y0) AbstractC2546k.l(interfaceC1111y0)).setUserProperty(this.f14395e, this.f14396f, P3.b.M1(this.f14397g), this.f14398h, this.f14878a);
    }
}
