package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
final class N0 extends com.google.android.gms.internal.measurement.AbstractRunnableC1424s1 {

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ java.lang.String f17478e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ java.lang.String f17479f;

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ java.lang.Object f17480g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ boolean f17481h;

    /* renamed from: i, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.internal.measurement.zzff f17482i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    N0(com.google.android.gms.internal.measurement.zzff zzffVar, java.lang.String str, java.lang.String str2, java.lang.Object obj, boolean z9) {
        super(zzffVar, true);
        this.f17478e = str;
        this.f17479f = str2;
        this.f17480g = obj;
        this.f17481h = z9;
        this.f17482i = zzffVar;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1424s1
    final void a() {
        com.google.android.gms.internal.measurement.InterfaceC1471y0 interfaceC1471y0;
        interfaceC1471y0 = this.f17482i.f18054i;
        ((com.google.android.gms.internal.measurement.InterfaceC1471y0) z3.AbstractC3519k.l(interfaceC1471y0)).setUserProperty(this.f17478e, this.f17479f, P3.b.M1(this.f17480g), this.f17481h, this.f17961a);
    }
}
