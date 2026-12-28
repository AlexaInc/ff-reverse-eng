package com.google.android.gms.internal.measurement;

import z3.AbstractC2546k;

/* renamed from: com.google.android.gms.internal.measurement.i1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C0979i1 extends AbstractRunnableC1064s1 {

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f14669e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ String f14670f;

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ boolean f14671g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ BinderC1087v0 f14672h;

    /* renamed from: i, reason: collision with root package name */
    final /* synthetic */ zzff f14673i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0979i1(zzff zzffVar, String str, String str2, boolean z5, BinderC1087v0 binderC1087v0) {
        super(zzffVar, true);
        this.f14669e = str;
        this.f14670f = str2;
        this.f14671g = z5;
        this.f14672h = binderC1087v0;
        this.f14673i = zzffVar;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1064s1
    final void a() {
        InterfaceC1111y0 interfaceC1111y0;
        interfaceC1111y0 = this.f14673i.f14971i;
        ((InterfaceC1111y0) AbstractC2546k.l(interfaceC1111y0)).getUserProperties(this.f14669e, this.f14670f, this.f14671g, this.f14672h);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1064s1
    protected final void b() {
        this.f14672h.d(null);
    }
}
