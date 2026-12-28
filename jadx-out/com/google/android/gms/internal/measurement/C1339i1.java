package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.i1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C1339i1 extends com.google.android.gms.internal.measurement.AbstractRunnableC1424s1 {

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ java.lang.String f17752e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ java.lang.String f17753f;

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ boolean f17754g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.internal.measurement.BinderC1447v0 f17755h;

    /* renamed from: i, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.internal.measurement.zzff f17756i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C1339i1(com.google.android.gms.internal.measurement.zzff zzffVar, java.lang.String str, java.lang.String str2, boolean z9, com.google.android.gms.internal.measurement.BinderC1447v0 binderC1447v0) {
        super(zzffVar, true);
        this.f17752e = str;
        this.f17753f = str2;
        this.f17754g = z9;
        this.f17755h = binderC1447v0;
        this.f17756i = zzffVar;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1424s1
    final void a() {
        com.google.android.gms.internal.measurement.InterfaceC1471y0 interfaceC1471y0;
        interfaceC1471y0 = this.f17756i.f18054i;
        ((com.google.android.gms.internal.measurement.InterfaceC1471y0) z3.AbstractC3519k.l(interfaceC1471y0)).getUserProperties(this.f17752e, this.f17753f, this.f17754g, this.f17755h);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1424s1
    protected final void b() {
        this.f17755h.d(null);
    }
}
