package com.google.android.gms.internal.measurement;

import android.app.Activity;
import z3.AbstractC2546k;

/* renamed from: com.google.android.gms.internal.measurement.v1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1088v1 extends AbstractRunnableC1064s1 {

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ Activity f14910e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ C1 f14911f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C1088v1(C1 c12, Activity activity) {
        super(c12.f14244a, true);
        this.f14910e = activity;
        this.f14911f = c12;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1064s1
    final void a() {
        InterfaceC1111y0 interfaceC1111y0;
        interfaceC1111y0 = this.f14911f.f14244a.f14971i;
        ((InterfaceC1111y0) AbstractC2546k.l(interfaceC1111y0)).onActivityStartedByScionActivityInfo(zzdj.I2(this.f14910e), this.f14879b);
    }
}
