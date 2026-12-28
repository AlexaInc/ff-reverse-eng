package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
final class T0 extends com.google.android.gms.internal.measurement.AbstractRunnableC1424s1 {

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ java.lang.Boolean f17535e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.internal.measurement.zzff f17536f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    T0(com.google.android.gms.internal.measurement.zzff zzffVar, java.lang.Boolean bool) {
        super(zzffVar, true);
        this.f17535e = bool;
        this.f17536f = zzffVar;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1424s1
    final void a() {
        com.google.android.gms.internal.measurement.InterfaceC1471y0 interfaceC1471y0;
        interfaceC1471y0 = this.f17536f.f18054i;
        ((com.google.android.gms.internal.measurement.InterfaceC1471y0) z3.AbstractC3519k.l(interfaceC1471y0)).setMeasurementEnabled(this.f17535e.booleanValue(), this.f17961a);
    }
}
