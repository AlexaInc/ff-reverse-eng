package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.h, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1328h implements com.google.android.gms.internal.measurement.InterfaceC1407q {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.internal.measurement.InterfaceC1407q f17721a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f17722b;

    public C1328h(java.lang.String str) {
        this.f17721a = com.google.android.gms.internal.measurement.InterfaceC1407q.f17935r;
        this.f17722b = str;
    }

    public final com.google.android.gms.internal.measurement.InterfaceC1407q a() {
        return this.f17721a;
    }

    public final java.lang.String b() {
        return this.f17722b;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1407q
    public final com.google.android.gms.internal.measurement.InterfaceC1407q c() {
        return new com.google.android.gms.internal.measurement.C1328h(this.f17722b, this.f17721a.c());
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1407q
    public final java.lang.Double d() {
        throw new java.lang.IllegalStateException("Control is not a double");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1407q
    public final java.lang.Boolean e() {
        throw new java.lang.IllegalStateException("Control is not a boolean");
    }

    public final boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof com.google.android.gms.internal.measurement.C1328h)) {
            return false;
        }
        com.google.android.gms.internal.measurement.C1328h c1328h = (com.google.android.gms.internal.measurement.C1328h) obj;
        return this.f17722b.equals(c1328h.f17722b) && this.f17721a.equals(c1328h.f17721a);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1407q
    public final java.lang.String g() {
        throw new java.lang.IllegalStateException("Control is not a String");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1407q
    public final com.google.android.gms.internal.measurement.InterfaceC1407q h(java.lang.String str, com.google.android.gms.internal.measurement.X1 x12, java.util.List list) {
        throw new java.lang.IllegalStateException("Control does not have functions");
    }

    public final int hashCode() {
        return (this.f17722b.hashCode() * 31) + this.f17721a.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1407q
    public final java.util.Iterator l() {
        return null;
    }

    public C1328h(java.lang.String str, com.google.android.gms.internal.measurement.InterfaceC1407q interfaceC1407q) {
        this.f17721a = interfaceC1407q;
        this.f17722b = str;
    }
}
