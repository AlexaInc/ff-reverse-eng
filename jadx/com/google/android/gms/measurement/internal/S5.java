package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class S5 implements e6 {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ W5 f15938a;

    S5(W5 w5) {
        this.f15938a = w5;
    }

    @Override // com.google.android.gms.measurement.internal.e6
    public final void a(String str, String str2, Bundle bundle) {
        X2 x22;
        X2 x23;
        if (!TextUtils.isEmpty(str)) {
            this.f15938a.f().A(new R5(this, str, str2, bundle));
            return;
        }
        W5 w5 = this.f15938a;
        x22 = w5.f16015l;
        if (x22 != null) {
            x23 = w5.f16015l;
            x23.b().r().b("AppId not known when logging event", str2);
        }
    }
}
