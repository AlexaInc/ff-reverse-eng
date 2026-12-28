package com.google.android.gms.internal.measurement;

import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class X0 extends AbstractRunnableC1064s1 {

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ long f14543e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ zzff f14544f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    X0(zzff zzffVar, long j5) {
        super(zzffVar, true);
        this.f14543e = j5;
        this.f14544f = zzffVar;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1064s1
    final void a() {
        InterfaceC1111y0 interfaceC1111y0;
        interfaceC1111y0 = this.f14544f.f14971i;
        ((InterfaceC1111y0) AbstractC2546k.l(interfaceC1111y0)).setSessionTimeoutDuration(this.f14543e);
    }
}
