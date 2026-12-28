package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.k1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C1357k1 extends com.google.android.gms.internal.measurement.AbstractRunnableC1424s1 {

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ java.lang.String f17777e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ java.lang.Object f17778f;

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.internal.measurement.zzff f17779g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C1357k1(com.google.android.gms.internal.measurement.zzff zzffVar, boolean z9, int i9, java.lang.String str, java.lang.Object obj, java.lang.Object obj2, java.lang.Object obj3) {
        super(zzffVar, false);
        this.f17777e = str;
        this.f17778f = obj;
        this.f17779g = zzffVar;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1424s1
    final void a() {
        com.google.android.gms.internal.measurement.InterfaceC1471y0 interfaceC1471y0;
        interfaceC1471y0 = this.f17779g.f18054i;
        ((com.google.android.gms.internal.measurement.InterfaceC1471y0) z3.AbstractC3519k.l(interfaceC1471y0)).logHealthData(5, this.f17777e, P3.b.M1(this.f17778f), P3.b.M1(null), P3.b.M1(null));
    }
}
