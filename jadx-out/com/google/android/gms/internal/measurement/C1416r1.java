package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.r1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C1416r1 extends com.google.android.gms.internal.measurement.AbstractRunnableC1424s1 {

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ java.lang.Long f17947e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ java.lang.String f17948f;

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ java.lang.String f17949g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ android.os.Bundle f17950h;

    /* renamed from: i, reason: collision with root package name */
    final /* synthetic */ boolean f17951i;

    /* renamed from: j, reason: collision with root package name */
    final /* synthetic */ boolean f17952j;

    /* renamed from: k, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.internal.measurement.zzff f17953k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C1416r1(com.google.android.gms.internal.measurement.zzff zzffVar, java.lang.Long l9, java.lang.String str, java.lang.String str2, android.os.Bundle bundle, boolean z9, boolean z10) {
        super(zzffVar, true);
        this.f17947e = l9;
        this.f17948f = str;
        this.f17949g = str2;
        this.f17950h = bundle;
        this.f17951i = z9;
        this.f17952j = z10;
        this.f17953k = zzffVar;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1424s1
    final void a() {
        com.google.android.gms.internal.measurement.InterfaceC1471y0 interfaceC1471y0;
        java.lang.Long l9 = this.f17947e;
        long longValue = l9 == null ? this.f17961a : l9.longValue();
        interfaceC1471y0 = this.f17953k.f18054i;
        ((com.google.android.gms.internal.measurement.InterfaceC1471y0) z3.AbstractC3519k.l(interfaceC1471y0)).logEvent(this.f17948f, this.f17949g, this.f17950h, this.f17951i, this.f17952j, longValue);
    }
}
