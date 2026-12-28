package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
final class Z0 extends com.google.android.gms.internal.measurement.AbstractRunnableC1424s1 {

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ java.lang.String f17647e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.internal.measurement.zzff f17648f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Z0(com.google.android.gms.internal.measurement.zzff zzffVar, java.lang.String str) {
        super(zzffVar, true);
        this.f17647e = str;
        this.f17648f = zzffVar;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1424s1
    final void a() {
        com.google.android.gms.internal.measurement.InterfaceC1471y0 interfaceC1471y0;
        interfaceC1471y0 = this.f17648f.f18054i;
        ((com.google.android.gms.internal.measurement.InterfaceC1471y0) z3.AbstractC3519k.l(interfaceC1471y0)).endAdUnitExposure(this.f17647e, this.f17962b);
    }
}
