package com.google.android.gms.internal.measurement;

import android.os.Bundle;

/* renamed from: com.google.android.gms.internal.measurement.t1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class BinderC1072t1 extends H0 {

    /* renamed from: g, reason: collision with root package name */
    private final r4.N f14890g;

    BinderC1072t1(r4.N n5) {
        this.f14890g = n5;
    }

    @Override // com.google.android.gms.internal.measurement.I0
    public final int b() {
        return System.identityHashCode(this.f14890g);
    }

    @Override // com.google.android.gms.internal.measurement.I0
    public final void w1(String str, String str2, Bundle bundle, long j5) {
        this.f14890g.a(str, str2, bundle, j5);
    }
}
