package com.google.android.gms.internal.measurement;

import z3.AbstractC2546k;

/* renamed from: com.google.android.gms.internal.measurement.o1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1033o1 extends AbstractRunnableC1064s1 {

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ boolean f14828e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ zzff f14829f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C1033o1(zzff zzffVar, boolean z5) {
        super(zzffVar, true);
        this.f14828e = z5;
        this.f14829f = zzffVar;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1064s1
    final void a() {
        InterfaceC1111y0 interfaceC1111y0;
        interfaceC1111y0 = this.f14829f.f14971i;
        ((InterfaceC1111y0) AbstractC2546k.l(interfaceC1111y0)).setDataCollectionEnabled(this.f14828e);
    }
}
