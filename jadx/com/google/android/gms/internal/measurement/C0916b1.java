package com.google.android.gms.internal.measurement;

import z3.AbstractC2546k;

/* renamed from: com.google.android.gms.internal.measurement.b1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C0916b1 extends AbstractRunnableC1064s1 {

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ Runnable f14587e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ zzff f14588f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0916b1(zzff zzffVar, Runnable runnable) {
        super(zzffVar, true);
        this.f14587e = runnable;
        this.f14588f = zzffVar;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1064s1
    final void a() {
        InterfaceC1111y0 interfaceC1111y0;
        interfaceC1111y0 = this.f14588f.f14971i;
        ((InterfaceC1111y0) AbstractC2546k.l(interfaceC1111y0)).retrieveAndUploadBatches(new BinderC0907a1(this, this.f14587e));
    }
}
