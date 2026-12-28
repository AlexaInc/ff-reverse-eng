package com.google.android.gms.internal.measurement;

import android.app.Activity;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class A1 extends AbstractRunnableC1064s1 {

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ Activity f14212e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ BinderC1087v0 f14213f;

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ C1 f14214g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    A1(C1 c12, Activity activity, BinderC1087v0 binderC1087v0) {
        super(c12.f14244a, true);
        this.f14212e = activity;
        this.f14213f = binderC1087v0;
        this.f14214g = c12;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1064s1
    final void a() {
        InterfaceC1111y0 interfaceC1111y0;
        interfaceC1111y0 = this.f14214g.f14244a.f14971i;
        ((InterfaceC1111y0) AbstractC2546k.l(interfaceC1111y0)).onActivitySaveInstanceStateByScionActivityInfo(zzdj.I2(this.f14212e), this.f14213f, this.f14879b);
    }
}
