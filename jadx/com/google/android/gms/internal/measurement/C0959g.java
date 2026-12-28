package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.g, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0959g implements InterfaceC1047q {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f14627a;

    public C0959g(Boolean bool) {
        this.f14627a = bool == null ? false : bool.booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1047q
    public final InterfaceC1047q c() {
        return new C0959g(Boolean.valueOf(this.f14627a));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1047q
    public final Double d() {
        return Double.valueOf(true != this.f14627a ? 0.0d : 1.0d);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1047q
    public final Boolean e() {
        return Boolean.valueOf(this.f14627a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0959g) && this.f14627a == ((C0959g) obj).f14627a;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1047q
    public final String g() {
        return Boolean.toString(this.f14627a);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1047q
    public final InterfaceC1047q h(String str, X1 x12, List list) {
        if ("toString".equals(str)) {
            return new C1078u(Boolean.toString(this.f14627a));
        }
        throw new IllegalArgumentException(String.format("%s.%s is not a function.", Boolean.toString(this.f14627a), str));
    }

    public final int hashCode() {
        return Boolean.valueOf(this.f14627a).hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1047q
    public final Iterator l() {
        return null;
    }

    public final String toString() {
        return String.valueOf(this.f14627a);
    }
}
