package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;

/* renamed from: com.google.android.gms.measurement.internal.c4, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1265c4 implements e6 {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ C1342n4 f16143a;

    C1265c4(C1342n4 c1342n4) {
        this.f16143a = c1342n4;
    }

    @Override // com.google.android.gms.measurement.internal.e6
    public final void a(String str, String str2, Bundle bundle) {
        if (TextUtils.isEmpty(str)) {
            this.f16143a.C("auto", "_err", bundle);
        } else {
            this.f16143a.E("auto", "_err", bundle, str);
        }
    }
}
