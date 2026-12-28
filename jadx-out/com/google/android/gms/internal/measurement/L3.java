package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
final class L3 extends com.google.android.gms.internal.measurement.AbstractC1342i4 {

    /* renamed from: a, reason: collision with root package name */
    private final android.content.Context f17398a;

    /* renamed from: b, reason: collision with root package name */
    private final X4.k f17399b;

    L3(android.content.Context context, X4.k kVar) {
        this.f17398a = context;
        this.f17399b = kVar;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1342i4
    final android.content.Context a() {
        return this.f17398a;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1342i4
    final X4.k b() {
        return this.f17399b;
    }

    public final boolean equals(java.lang.Object obj) {
        X4.k kVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof com.google.android.gms.internal.measurement.AbstractC1342i4) {
            com.google.android.gms.internal.measurement.AbstractC1342i4 abstractC1342i4 = (com.google.android.gms.internal.measurement.AbstractC1342i4) obj;
            if (this.f17398a.equals(abstractC1342i4.a()) && ((kVar = this.f17399b) != null ? kVar.equals(abstractC1342i4.b()) : abstractC1342i4.b() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.f17398a.hashCode() ^ 1000003;
        X4.k kVar = this.f17399b;
        return (hashCode * 1000003) ^ (kVar == null ? 0 : kVar.hashCode());
    }

    public final java.lang.String toString() {
        X4.k kVar = this.f17399b;
        return "FlagsContext{context=" + this.f17398a.toString() + ", hermeticFileOverrides=" + java.lang.String.valueOf(kVar) + "}";
    }
}
