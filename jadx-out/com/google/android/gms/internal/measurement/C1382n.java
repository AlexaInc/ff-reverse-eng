package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.n, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class C1382n implements com.google.android.gms.internal.measurement.InterfaceC1373m, com.google.android.gms.internal.measurement.InterfaceC1407q {

    /* renamed from: a, reason: collision with root package name */
    final java.util.Map f17887a = new java.util.HashMap();

    public final java.util.List a() {
        return new java.util.ArrayList(this.f17887a.keySet());
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1373m
    public final boolean b(java.lang.String str) {
        return this.f17887a.containsKey(str);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1407q
    public final com.google.android.gms.internal.measurement.InterfaceC1407q c() {
        com.google.android.gms.internal.measurement.C1382n c1382n = new com.google.android.gms.internal.measurement.C1382n();
        for (java.util.Map.Entry entry : this.f17887a.entrySet()) {
            if (entry.getValue() instanceof com.google.android.gms.internal.measurement.InterfaceC1373m) {
                c1382n.f17887a.put((java.lang.String) entry.getKey(), (com.google.android.gms.internal.measurement.InterfaceC1407q) entry.getValue());
            } else {
                c1382n.f17887a.put((java.lang.String) entry.getKey(), ((com.google.android.gms.internal.measurement.InterfaceC1407q) entry.getValue()).c());
            }
        }
        return c1382n;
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
        if (obj instanceof com.google.android.gms.internal.measurement.C1382n) {
            return this.f17887a.equals(((com.google.android.gms.internal.measurement.C1382n) obj).f17887a);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1373m
    public final void f(java.lang.String str, com.google.android.gms.internal.measurement.InterfaceC1407q interfaceC1407q) {
        if (interfaceC1407q == null) {
            this.f17887a.remove(str);
        } else {
            this.f17887a.put(str, interfaceC1407q);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1407q
    public final java.lang.String g() {
        return "[object Object]";
    }

    public com.google.android.gms.internal.measurement.InterfaceC1407q h(java.lang.String str, com.google.android.gms.internal.measurement.X1 x12, java.util.List list) {
        return "toString".equals(str) ? new com.google.android.gms.internal.measurement.C1438u(toString()) : com.google.android.gms.internal.measurement.AbstractC1355k.a(this, new com.google.android.gms.internal.measurement.C1438u(str), x12, list);
    }

    public final int hashCode() {
        return this.f17887a.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1373m
    public final com.google.android.gms.internal.measurement.InterfaceC1407q j(java.lang.String str) {
        java.util.Map map = this.f17887a;
        return map.containsKey(str) ? (com.google.android.gms.internal.measurement.InterfaceC1407q) map.get(str) : com.google.android.gms.internal.measurement.InterfaceC1407q.f17935r;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1407q
    public final java.util.Iterator l() {
        return com.google.android.gms.internal.measurement.AbstractC1355k.b(this.f17887a);
    }

    public final java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder("{");
        java.util.Map map = this.f17887a;
        if (!map.isEmpty()) {
            for (java.lang.String str : map.keySet()) {
                sb.append(java.lang.String.format("%s: %s,", str, map.get(str)));
            }
            sb.deleteCharAt(sb.lastIndexOf(","));
        }
        sb.append("}");
        return sb.toString();
    }
}
