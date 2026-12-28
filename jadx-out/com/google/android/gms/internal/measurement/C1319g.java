package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.g, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1319g implements com.google.android.gms.internal.measurement.InterfaceC1407q {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f17710a;

    public C1319g(java.lang.Boolean bool) {
        this.f17710a = bool == null ? false : bool.booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1407q
    public final com.google.android.gms.internal.measurement.InterfaceC1407q c() {
        return new com.google.android.gms.internal.measurement.C1319g(java.lang.Boolean.valueOf(this.f17710a));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1407q
    public final java.lang.Double d() {
        return java.lang.Double.valueOf(true != this.f17710a ? 0.0d : 1.0d);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1407q
    public final java.lang.Boolean e() {
        return java.lang.Boolean.valueOf(this.f17710a);
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof com.google.android.gms.internal.measurement.C1319g) && this.f17710a == ((com.google.android.gms.internal.measurement.C1319g) obj).f17710a;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1407q
    public final java.lang.String g() {
        return java.lang.Boolean.toString(this.f17710a);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1407q
    public final com.google.android.gms.internal.measurement.InterfaceC1407q h(java.lang.String str, com.google.android.gms.internal.measurement.X1 x12, java.util.List list) {
        if ("toString".equals(str)) {
            return new com.google.android.gms.internal.measurement.C1438u(java.lang.Boolean.toString(this.f17710a));
        }
        throw new java.lang.IllegalArgumentException(java.lang.String.format("%s.%s is not a function.", java.lang.Boolean.toString(this.f17710a), str));
    }

    public final int hashCode() {
        return java.lang.Boolean.valueOf(this.f17710a).hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1407q
    public final java.util.Iterator l() {
        return null;
    }

    public final java.lang.String toString() {
        return java.lang.String.valueOf(this.f17710a);
    }
}
