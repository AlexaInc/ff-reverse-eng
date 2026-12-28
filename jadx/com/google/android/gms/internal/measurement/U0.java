package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class U0 extends AbstractRunnableC1064s1 {

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ Bundle f14511e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ zzff f14512f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    U0(zzff zzffVar, Bundle bundle) {
        super(zzffVar, true);
        this.f14511e = bundle;
        this.f14512f = zzffVar;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1064s1
    final void a() {
        InterfaceC1111y0 interfaceC1111y0;
        interfaceC1111y0 = this.f14512f.f14971i;
        ((InterfaceC1111y0) AbstractC2546k.l(interfaceC1111y0)).setConsentThirdParty(this.f14511e, this.f14878a);
    }
}
