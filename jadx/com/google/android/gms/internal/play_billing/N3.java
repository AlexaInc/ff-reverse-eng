package com.google.android.gms.internal.play_billing;

import j$.util.Objects;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class N3 extends J3 {

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ O3 f15387h;

    N3(O3 o32) {
        Objects.requireNonNull(o32);
        this.f15387h = o32;
    }

    @Override // com.google.android.gms.internal.play_billing.J3
    protected final String c() {
        K3 k32 = (K3) this.f15387h.f15400a.get();
        if (k32 == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + String.valueOf(k32.f15233a) + "]";
    }
}
