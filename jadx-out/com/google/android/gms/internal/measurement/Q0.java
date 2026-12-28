package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
final class Q0 extends com.google.android.gms.internal.measurement.AbstractRunnableC1424s1 {

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ java.lang.String f17520e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ java.lang.String f17521f;

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.internal.measurement.BinderC1447v0 f17522g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.internal.measurement.zzff f17523h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Q0(com.google.android.gms.internal.measurement.zzff zzffVar, java.lang.String str, java.lang.String str2, com.google.android.gms.internal.measurement.BinderC1447v0 binderC1447v0) {
        super(zzffVar, true);
        this.f17520e = str;
        this.f17521f = str2;
        this.f17522g = binderC1447v0;
        this.f17523h = zzffVar;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1424s1
    final void a() {
        com.google.android.gms.internal.measurement.InterfaceC1471y0 interfaceC1471y0;
        interfaceC1471y0 = this.f17523h.f18054i;
        ((com.google.android.gms.internal.measurement.InterfaceC1471y0) z3.AbstractC3519k.l(interfaceC1471y0)).getConditionalUserProperties(this.f17520e, this.f17521f, this.f17522g);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1424s1
    protected final void b() {
        this.f17522g.d(null);
    }
}
