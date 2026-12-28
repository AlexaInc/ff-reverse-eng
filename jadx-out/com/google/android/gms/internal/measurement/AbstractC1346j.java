package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.j, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC1346j implements com.google.android.gms.internal.measurement.InterfaceC1373m, com.google.android.gms.internal.measurement.InterfaceC1407q {

    /* renamed from: a, reason: collision with root package name */
    protected final java.lang.String f17758a;

    /* renamed from: b, reason: collision with root package name */
    protected final java.util.Map f17759b = new java.util.HashMap();

    public AbstractC1346j(java.lang.String str) {
        this.f17758a = str;
    }

    public abstract com.google.android.gms.internal.measurement.InterfaceC1407q a(com.google.android.gms.internal.measurement.X1 x12, java.util.List list);

    @Override // com.google.android.gms.internal.measurement.InterfaceC1373m
    public final boolean b(java.lang.String str) {
        return this.f17759b.containsKey(str);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1407q
    public com.google.android.gms.internal.measurement.InterfaceC1407q c() {
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1407q
    public final java.lang.Double d() {
        return java.lang.Double.valueOf(Double.NaN);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1407q
    public final java.lang.Boolean e() {
        return java.lang.Boolean.TRUE;
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.google.android.gms.internal.measurement.AbstractC1346j)) {
            return false;
        }
        com.google.android.gms.internal.measurement.AbstractC1346j abstractC1346j = (com.google.android.gms.internal.measurement.AbstractC1346j) obj;
        java.lang.String str = this.f17758a;
        if (str != null) {
            return str.equals(abstractC1346j.f17758a);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1373m
    public final void f(java.lang.String str, com.google.android.gms.internal.measurement.InterfaceC1407q interfaceC1407q) {
        if (interfaceC1407q == null) {
            this.f17759b.remove(str);
        } else {
            this.f17759b.put(str, interfaceC1407q);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1407q
    public final java.lang.String g() {
        return this.f17758a;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1407q
    public final com.google.android.gms.internal.measurement.InterfaceC1407q h(java.lang.String str, com.google.android.gms.internal.measurement.X1 x12, java.util.List list) {
        return "toString".equals(str) ? new com.google.android.gms.internal.measurement.C1438u(this.f17758a) : com.google.android.gms.internal.measurement.AbstractC1355k.a(this, new com.google.android.gms.internal.measurement.C1438u(str), x12, list);
    }

    public final int hashCode() {
        java.lang.String str = this.f17758a;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final java.lang.String i() {
        return this.f17758a;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1373m
    public final com.google.android.gms.internal.measurement.InterfaceC1407q j(java.lang.String str) {
        java.util.Map map = this.f17759b;
        return map.containsKey(str) ? (com.google.android.gms.internal.measurement.InterfaceC1407q) map.get(str) : com.google.android.gms.internal.measurement.InterfaceC1407q.f17935r;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1407q
    public final java.util.Iterator l() {
        return com.google.android.gms.internal.measurement.AbstractC1355k.b(this.f17759b);
    }
}
