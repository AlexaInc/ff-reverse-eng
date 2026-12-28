package com.google.android.gms.internal.measurement;

import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class Q0 extends AbstractRunnableC1064s1 {

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f14437e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ String f14438f;

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ BinderC1087v0 f14439g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ zzff f14440h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Q0(zzff zzffVar, String str, String str2, BinderC1087v0 binderC1087v0) {
        super(zzffVar, true);
        this.f14437e = str;
        this.f14438f = str2;
        this.f14439g = binderC1087v0;
        this.f14440h = zzffVar;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1064s1
    final void a() {
        InterfaceC1111y0 interfaceC1111y0;
        interfaceC1111y0 = this.f14440h.f14971i;
        ((InterfaceC1111y0) AbstractC2546k.l(interfaceC1111y0)).getConditionalUserProperties(this.f14437e, this.f14438f, this.f14439g);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1064s1
    protected final void b() {
        this.f14439g.d(null);
    }
}
