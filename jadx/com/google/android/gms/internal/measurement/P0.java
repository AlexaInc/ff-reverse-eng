package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class P0 extends AbstractRunnableC1064s1 {

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f14419e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ String f14420f;

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ Bundle f14421g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ zzff f14422h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    P0(zzff zzffVar, String str, String str2, Bundle bundle) {
        super(zzffVar, true);
        this.f14419e = str;
        this.f14420f = str2;
        this.f14421g = bundle;
        this.f14422h = zzffVar;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1064s1
    final void a() {
        InterfaceC1111y0 interfaceC1111y0;
        interfaceC1111y0 = this.f14422h.f14971i;
        ((InterfaceC1111y0) AbstractC2546k.l(interfaceC1111y0)).clearConditionalUserProperty(this.f14419e, this.f14420f, this.f14421g);
    }
}
