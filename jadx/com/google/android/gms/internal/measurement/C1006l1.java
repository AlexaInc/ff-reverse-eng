package com.google.android.gms.internal.measurement;

import z3.AbstractC2546k;

/* renamed from: com.google.android.gms.internal.measurement.l1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1006l1 extends AbstractRunnableC1064s1 {

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f14711e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ BinderC1087v0 f14712f;

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ zzff f14713g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C1006l1(zzff zzffVar, String str, BinderC1087v0 binderC1087v0) {
        super(zzffVar, true);
        this.f14711e = str;
        this.f14712f = binderC1087v0;
        this.f14713g = zzffVar;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1064s1
    final void a() {
        InterfaceC1111y0 interfaceC1111y0;
        interfaceC1111y0 = this.f14713g.f14971i;
        ((InterfaceC1111y0) AbstractC2546k.l(interfaceC1111y0)).getMaxUserProperties(this.f14711e, this.f14712f);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1064s1
    protected final void b() {
        this.f14712f.d(null);
    }
}
