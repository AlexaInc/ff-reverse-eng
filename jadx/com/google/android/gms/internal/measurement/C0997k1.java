package com.google.android.gms.internal.measurement;

import z3.AbstractC2546k;

/* renamed from: com.google.android.gms.internal.measurement.k1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C0997k1 extends AbstractRunnableC1064s1 {

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f14694e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ Object f14695f;

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ zzff f14696g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0997k1(zzff zzffVar, boolean z5, int i5, String str, Object obj, Object obj2, Object obj3) {
        super(zzffVar, false);
        this.f14694e = str;
        this.f14695f = obj;
        this.f14696g = zzffVar;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1064s1
    final void a() {
        InterfaceC1111y0 interfaceC1111y0;
        interfaceC1111y0 = this.f14696g.f14971i;
        ((InterfaceC1111y0) AbstractC2546k.l(interfaceC1111y0)).logHealthData(5, this.f14694e, P3.b.M1(this.f14695f), P3.b.M1(null), P3.b.M1(null));
    }
}
