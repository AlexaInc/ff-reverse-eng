package com.google.android.gms.measurement.internal;

import android.text.TextUtils;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class X0 {

    /* renamed from: a, reason: collision with root package name */
    private final r4.H f16030a;

    X0(r4.H h5) {
        this.f16030a = h5;
    }

    static X0 a(String str) {
        return new X0((TextUtils.isEmpty(str) || str.length() > 1) ? r4.H.UNINITIALIZED : C1417y3.g(str.charAt(0)));
    }

    final r4.H b() {
        return this.f16030a;
    }

    final String c() {
        return String.valueOf(C1417y3.a(this.f16030a));
    }
}
