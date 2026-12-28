package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class r implements com.google.android.gms.internal.measurement.InterfaceC1407q {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f17945a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.ArrayList f17946b;

    public r(java.lang.String str, java.util.List list) {
        this.f17945a = str;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.f17946b = arrayList;
        arrayList.addAll(list);
    }

    public final java.lang.String a() {
        return this.f17945a;
    }

    public final java.util.ArrayList b() {
        return this.f17946b;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1407q
    public final com.google.android.gms.internal.measurement.InterfaceC1407q c() {
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1407q
    public final java.lang.Double d() {
        throw new java.lang.IllegalStateException("Statement cannot be cast as Double");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1407q
    public final java.lang.Boolean e() {
        throw new java.lang.IllegalStateException("Statement cannot be cast as Boolean");
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.google.android.gms.internal.measurement.r)) {
            return false;
        }
        com.google.android.gms.internal.measurement.r rVar = (com.google.android.gms.internal.measurement.r) obj;
        java.lang.String str = this.f17945a;
        if (str == null ? rVar.f17945a == null : str.equals(rVar.f17945a)) {
            return this.f17946b.equals(rVar.f17946b);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1407q
    public final java.lang.String g() {
        throw new java.lang.IllegalStateException("Statement cannot be cast as String");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1407q
    public final com.google.android.gms.internal.measurement.InterfaceC1407q h(java.lang.String str, com.google.android.gms.internal.measurement.X1 x12, java.util.List list) {
        throw new java.lang.IllegalStateException("Statement is not an evaluated entity");
    }

    public final int hashCode() {
        java.lang.String str = this.f17945a;
        return ((str != null ? str.hashCode() : 0) * 31) + this.f17946b.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1407q
    public final java.util.Iterator l() {
        return null;
    }
}
