package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.v, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1086v implements InterfaceC1047q {
    @Override // com.google.android.gms.internal.measurement.InterfaceC1047q
    public final InterfaceC1047q c() {
        return InterfaceC1047q.f14852r;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1047q
    public final Double d() {
        return Double.valueOf(Double.NaN);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1047q
    public final Boolean e() {
        return Boolean.FALSE;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj instanceof C1086v;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1047q
    public final String g() {
        return "undefined";
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1047q
    public final InterfaceC1047q h(String str, X1 x12, List list) {
        throw new IllegalStateException(String.format("Undefined has no function %s", str));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1047q
    public final Iterator l() {
        return null;
    }
}
