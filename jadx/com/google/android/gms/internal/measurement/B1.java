package com.google.android.gms.internal.measurement;

import android.app.Activity;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class B1 extends AbstractRunnableC1064s1 {

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ Activity f14233e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ C1 f14234f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    B1(C1 c12, Activity activity) {
        super(c12.f14244a, true);
        this.f14233e = activity;
        this.f14234f = c12;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1064s1
    final void a() {
        InterfaceC1111y0 interfaceC1111y0;
        interfaceC1111y0 = this.f14234f.f14244a.f14971i;
        ((InterfaceC1111y0) AbstractC2546k.l(interfaceC1111y0)).onActivityDestroyedByScionActivityInfo(zzdj.I2(this.f14233e), this.f14879b);
    }
}
