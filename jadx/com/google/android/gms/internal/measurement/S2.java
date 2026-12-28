package com.google.android.gms.internal.measurement;

import j$.util.DesugarCollections;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class S2 extends W4 implements InterfaceC1116y5 {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    /* synthetic */ S2(com.google.android.gms.internal.measurement.AbstractC1043p3 r1) {
        /*
            r0 = this;
            com.google.android.gms.internal.measurement.U2 r1 = com.google.android.gms.internal.measurement.U2.I()
            r0.<init>(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.S2.<init>(com.google.android.gms.internal.measurement.p3):void");
    }

    public final S2 A(V2 v22) {
        v();
        U2.O((U2) this.f14538b, (W2) v22.t());
        return this;
    }

    public final S2 B() {
        v();
        ((U2) this.f14538b).zze = Z4.t();
        return this;
    }

    public final S2 D(int i5, V2 v22) {
        v();
        U2.Q((U2) this.f14538b, i5, (W2) v22.t());
        return this;
    }

    public final S2 F(String str) {
        v();
        U2.R((U2) this.f14538b, str);
        return this;
    }

    public final S2 G(String str) {
        v();
        U2.S((U2) this.f14538b, str);
        return this;
    }

    public final W2 H(int i5) {
        return ((U2) this.f14538b).J(i5);
    }

    public final String I() {
        return ((U2) this.f14538b).K();
    }

    public final List J() {
        return DesugarCollections.unmodifiableList(((U2) this.f14538b).M());
    }

    public final int x() {
        return ((U2) this.f14538b).F();
    }

    public final S2 y(Iterable iterable) {
        v();
        U2.N((U2) this.f14538b, iterable);
        return this;
    }
}
