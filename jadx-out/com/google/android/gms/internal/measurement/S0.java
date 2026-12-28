package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
final class S0 extends com.google.android.gms.internal.measurement.AbstractRunnableC1424s1 {

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.internal.measurement.zzdj f17528e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ java.lang.String f17529f;

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ java.lang.String f17530g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.internal.measurement.zzff f17531h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    S0(com.google.android.gms.internal.measurement.zzff zzffVar, com.google.android.gms.internal.measurement.zzdj zzdjVar, java.lang.String str, java.lang.String str2) {
        super(zzffVar, true);
        this.f17528e = zzdjVar;
        this.f17529f = str;
        this.f17530g = str2;
        this.f17531h = zzffVar;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1424s1
    final void a() {
        com.google.android.gms.internal.measurement.InterfaceC1471y0 interfaceC1471y0;
        interfaceC1471y0 = this.f17531h.f18054i;
        ((com.google.android.gms.internal.measurement.InterfaceC1471y0) z3.AbstractC3519k.l(interfaceC1471y0)).setCurrentScreenByScionActivityInfo(this.f17528e, this.f17529f, this.f17530g, this.f17961a);
    }
}
