package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class O0 extends AbstractRunnableC1064s1 {

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ Bundle f14405e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ zzff f14406f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    O0(zzff zzffVar, Bundle bundle) {
        super(zzffVar, true);
        this.f14405e = bundle;
        this.f14406f = zzffVar;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1064s1
    final void a() {
        InterfaceC1111y0 interfaceC1111y0;
        interfaceC1111y0 = this.f14406f.f14971i;
        ((InterfaceC1111y0) AbstractC2546k.l(interfaceC1111y0)).setConditionalUserProperty(this.f14405e, this.f14878a);
    }
}
