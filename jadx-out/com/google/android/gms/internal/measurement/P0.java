package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
final class P0 extends com.google.android.gms.internal.measurement.AbstractRunnableC1424s1 {

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ java.lang.String f17502e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ java.lang.String f17503f;

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ android.os.Bundle f17504g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.internal.measurement.zzff f17505h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    P0(com.google.android.gms.internal.measurement.zzff zzffVar, java.lang.String str, java.lang.String str2, android.os.Bundle bundle) {
        super(zzffVar, true);
        this.f17502e = str;
        this.f17503f = str2;
        this.f17504g = bundle;
        this.f17505h = zzffVar;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1424s1
    final void a() {
        com.google.android.gms.internal.measurement.InterfaceC1471y0 interfaceC1471y0;
        interfaceC1471y0 = this.f17505h.f18054i;
        ((com.google.android.gms.internal.measurement.InterfaceC1471y0) z3.AbstractC3519k.l(interfaceC1471y0)).clearConditionalUserProperty(this.f17502e, this.f17503f, this.f17504g);
    }
}
