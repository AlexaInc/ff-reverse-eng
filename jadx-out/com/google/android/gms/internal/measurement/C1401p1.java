package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.p1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C1401p1 extends com.google.android.gms.internal.measurement.AbstractRunnableC1424s1 {

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ android.os.Bundle f17927e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.internal.measurement.zzff f17928f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C1401p1(com.google.android.gms.internal.measurement.zzff zzffVar, android.os.Bundle bundle) {
        super(zzffVar, true);
        this.f17927e = bundle;
        this.f17928f = zzffVar;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1424s1
    final void a() {
        com.google.android.gms.internal.measurement.InterfaceC1471y0 interfaceC1471y0;
        interfaceC1471y0 = this.f17928f.f18054i;
        ((com.google.android.gms.internal.measurement.InterfaceC1471y0) z3.AbstractC3519k.l(interfaceC1471y0)).setDefaultEventParameters(this.f17927e);
    }
}
