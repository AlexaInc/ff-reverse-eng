package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_apk/classes.dex */
final class N3 extends com.google.android.gms.internal.play_billing.J3 {

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.internal.play_billing.O3 f18470h;

    N3(com.google.android.gms.internal.play_billing.O3 o32) {
        j$.util.Objects.requireNonNull(o32);
        this.f18470h = o32;
    }

    @Override // com.google.android.gms.internal.play_billing.J3
    protected final java.lang.String c() {
        com.google.android.gms.internal.play_billing.K3 k32 = (com.google.android.gms.internal.play_billing.K3) this.f18470h.f18483a.get();
        if (k32 == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + java.lang.String.valueOf(k32.f18316a) + "]";
    }
}
