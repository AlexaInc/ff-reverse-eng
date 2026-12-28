package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
final class U0 extends com.google.android.gms.internal.measurement.AbstractRunnableC1424s1 {

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ android.os.Bundle f17594e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.internal.measurement.zzff f17595f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    U0(com.google.android.gms.internal.measurement.zzff zzffVar, android.os.Bundle bundle) {
        super(zzffVar, true);
        this.f17594e = bundle;
        this.f17595f = zzffVar;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1424s1
    final void a() {
        com.google.android.gms.internal.measurement.InterfaceC1471y0 interfaceC1471y0;
        interfaceC1471y0 = this.f17595f.f18054i;
        ((com.google.android.gms.internal.measurement.InterfaceC1471y0) z3.AbstractC3519k.l(interfaceC1471y0)).setConsentThirdParty(this.f17594e, this.f17961a);
    }
}
