package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.Bundle;
import z3.AbstractC2546k;

/* renamed from: com.google.android.gms.internal.measurement.u1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1080u1 extends AbstractRunnableC1064s1 {

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ Bundle f14901e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ Activity f14902f;

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ C1 f14903g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C1080u1(C1 c12, Bundle bundle, Activity activity) {
        super(c12.f14244a, true);
        this.f14901e = bundle;
        this.f14902f = activity;
        this.f14903g = c12;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1064s1
    final void a() {
        Bundle bundle;
        InterfaceC1111y0 interfaceC1111y0;
        Bundle bundle2 = this.f14901e;
        if (bundle2 != null) {
            bundle = new Bundle();
            if (bundle2.containsKey("com.google.app_measurement.screen_service")) {
                Object obj = bundle2.get("com.google.app_measurement.screen_service");
                if (obj instanceof Bundle) {
                    bundle.putBundle("com.google.app_measurement.screen_service", (Bundle) obj);
                }
            }
        } else {
            bundle = null;
        }
        interfaceC1111y0 = this.f14903g.f14244a.f14971i;
        InterfaceC1111y0 interfaceC1111y02 = (InterfaceC1111y0) AbstractC2546k.l(interfaceC1111y0);
        Activity activity = this.f14902f;
        interfaceC1111y02.onActivityCreatedByScionActivityInfo(zzdj.I2(activity), bundle, this.f14879b);
    }
}
