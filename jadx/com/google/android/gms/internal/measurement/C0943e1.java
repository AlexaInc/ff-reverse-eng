package com.google.android.gms.internal.measurement;

import z3.AbstractC2546k;

/* renamed from: com.google.android.gms.internal.measurement.e1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C0943e1 extends AbstractRunnableC1064s1 {

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ BinderC1087v0 f14617e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ zzff f14618f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0943e1(zzff zzffVar, BinderC1087v0 binderC1087v0) {
        super(zzffVar, true);
        this.f14617e = binderC1087v0;
        this.f14618f = zzffVar;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1064s1
    final void a() {
        InterfaceC1111y0 interfaceC1111y0;
        interfaceC1111y0 = this.f14618f.f14971i;
        ((InterfaceC1111y0) AbstractC2546k.l(interfaceC1111y0)).getCachedAppInstanceId(this.f14617e);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1064s1
    protected final void b() {
        this.f14617e.d(null);
    }
}
