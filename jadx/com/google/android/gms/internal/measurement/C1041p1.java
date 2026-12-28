package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import z3.AbstractC2546k;

/* renamed from: com.google.android.gms.internal.measurement.p1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1041p1 extends AbstractRunnableC1064s1 {

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ Bundle f14844e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ zzff f14845f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C1041p1(zzff zzffVar, Bundle bundle) {
        super(zzffVar, true);
        this.f14844e = bundle;
        this.f14845f = zzffVar;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1064s1
    final void a() {
        InterfaceC1111y0 interfaceC1111y0;
        interfaceC1111y0 = this.f14845f.f14971i;
        ((InterfaceC1111y0) AbstractC2546k.l(interfaceC1111y0)).setDefaultEventParameters(this.f14844e);
    }
}
