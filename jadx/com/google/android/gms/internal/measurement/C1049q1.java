package com.google.android.gms.internal.measurement;

import z3.AbstractC2546k;

/* renamed from: com.google.android.gms.internal.measurement.q1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1049q1 extends AbstractRunnableC1064s1 {

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ BinderC1072t1 f14857e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ zzff f14858f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C1049q1(zzff zzffVar, BinderC1072t1 binderC1072t1) {
        super(zzffVar, true);
        this.f14857e = binderC1072t1;
        this.f14858f = zzffVar;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1064s1
    final void a() {
        InterfaceC1111y0 interfaceC1111y0;
        interfaceC1111y0 = this.f14858f.f14971i;
        ((InterfaceC1111y0) AbstractC2546k.l(interfaceC1111y0)).registerOnMeasurementEventListener(this.f14857e);
    }
}
