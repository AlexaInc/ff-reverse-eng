package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.f, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1310f implements com.google.android.gms.internal.measurement.InterfaceC1373m, com.google.android.gms.internal.measurement.InterfaceC1407q, java.lang.Iterable {

    /* renamed from: a, reason: collision with root package name */
    final java.util.SortedMap f17704a;

    /* renamed from: b, reason: collision with root package name */
    final java.util.Map f17705b;

    public C1310f() {
        this.f17704a = new java.util.TreeMap();
        this.f17705b = new java.util.TreeMap();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1373m
    public final boolean b(java.lang.String str) {
        return "length".equals(str) || this.f17705b.containsKey(str);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1407q
    public final com.google.android.gms.internal.measurement.InterfaceC1407q c() {
        com.google.android.gms.internal.measurement.C1310f c1310f = new com.google.android.gms.internal.measurement.C1310f();
        for (java.util.Map.Entry entry : this.f17704a.entrySet()) {
            if (entry.getValue() instanceof com.google.android.gms.internal.measurement.InterfaceC1373m) {
                c1310f.f17704a.put((java.lang.Integer) entry.getKey(), (com.google.android.gms.internal.measurement.InterfaceC1407q) entry.getValue());
            } else {
                c1310f.f17704a.put((java.lang.Integer) entry.getKey(), ((com.google.android.gms.internal.measurement.InterfaceC1407q) entry.getValue()).c());
            }
        }
        return c1310f;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1407q
    public final java.lang.Double d() {
        java.util.SortedMap sortedMap = this.f17704a;
        return sortedMap.size() == 1 ? n(0).d() : sortedMap.size() <= 0 ? java.lang.Double.valueOf(0.0d) : java.lang.Double.valueOf(Double.NaN);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1407q
    public final java.lang.Boolean e() {
        return java.lang.Boolean.TRUE;
    }

    public final boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof com.google.android.gms.internal.measurement.C1310f)) {
            return false;
        }
        com.google.android.gms.internal.measurement.C1310f c1310f = (com.google.android.gms.internal.measurement.C1310f) obj;
        if (m() != c1310f.m()) {
            return false;
        }
        java.util.SortedMap sortedMap = this.f17704a;
        if (sortedMap.isEmpty()) {
            return c1310f.f17704a.isEmpty();
        }
        for (int intValue = ((java.lang.Integer) sortedMap.firstKey()).intValue(); intValue <= ((java.lang.Integer) sortedMap.lastKey()).intValue(); intValue++) {
            if (!n(intValue).equals(c1310f.n(intValue))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1373m
    public final void f(java.lang.String str, com.google.android.gms.internal.measurement.InterfaceC1407q interfaceC1407q) {
        if (interfaceC1407q == null) {
            this.f17705b.remove(str);
        } else {
            this.f17705b.put(str, interfaceC1407q);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1407q
    public final java.lang.String g() {
        return p(",");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1407q
    public final com.google.android.gms.internal.measurement.InterfaceC1407q h(java.lang.String str, com.google.android.gms.internal.measurement.X1 x12, java.util.List list) {
        return ("concat".equals(str) || "every".equals(str) || "filter".equals(str) || "forEach".equals(str) || "indexOf".equals(str) || "join".equals(str) || "lastIndexOf".equals(str) || "map".equals(str) || "pop".equals(str) || "push".equals(str) || "reduce".equals(str) || "reduceRight".equals(str) || "reverse".equals(str) || "shift".equals(str) || "slice".equals(str) || "some".equals(str) || "sort".equals(str) || "splice".equals(str) || "toString".equals(str) || "unshift".equals(str)) ? com.google.android.gms.internal.measurement.D.a(str, this, x12, list) : com.google.android.gms.internal.measurement.AbstractC1355k.a(this, new com.google.android.gms.internal.measurement.C1438u(str), x12, list);
    }

    public final int hashCode() {
        return this.f17704a.hashCode() * 31;
    }

    @Override // java.lang.Iterable
    public final java.util.Iterator iterator() {
        return new com.google.android.gms.internal.measurement.C1301e(this);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1373m
    public final com.google.android.gms.internal.measurement.InterfaceC1407q j(java.lang.String str) {
        com.google.android.gms.internal.measurement.InterfaceC1407q interfaceC1407q;
        return "length".equals(str) ? new com.google.android.gms.internal.measurement.C1337i(java.lang.Double.valueOf(m())) : (!b(str) || (interfaceC1407q = (com.google.android.gms.internal.measurement.InterfaceC1407q) this.f17705b.get(str)) == null) ? com.google.android.gms.internal.measurement.InterfaceC1407q.f17935r : interfaceC1407q;
    }

    public final int k() {
        return this.f17704a.size();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1407q
    public final java.util.Iterator l() {
        return new com.google.android.gms.internal.measurement.C1292d(this, this.f17704a.keySet().iterator(), this.f17705b.keySet().iterator());
    }

    public final int m() {
        java.util.SortedMap sortedMap = this.f17704a;
        if (sortedMap.isEmpty()) {
            return 0;
        }
        return ((java.lang.Integer) sortedMap.lastKey()).intValue() + 1;
    }

    public final com.google.android.gms.internal.measurement.InterfaceC1407q n(int i9) {
        com.google.android.gms.internal.measurement.InterfaceC1407q interfaceC1407q;
        if (i9 < m()) {
            return (!w(i9) || (interfaceC1407q = (com.google.android.gms.internal.measurement.InterfaceC1407q) this.f17704a.get(java.lang.Integer.valueOf(i9))) == null) ? com.google.android.gms.internal.measurement.InterfaceC1407q.f17935r : interfaceC1407q;
        }
        throw new java.lang.IndexOutOfBoundsException("Attempting to get element outside of current array");
    }

    public final java.lang.String p(java.lang.String str) {
        java.lang.String str2;
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        if (!this.f17704a.isEmpty()) {
            int i9 = 0;
            while (true) {
                str2 = str == null ? "" : str;
                if (i9 >= m()) {
                    break;
                }
                com.google.android.gms.internal.measurement.InterfaceC1407q n9 = n(i9);
                sb.append(str2);
                if (!(n9 instanceof com.google.android.gms.internal.measurement.C1446v) && !(n9 instanceof com.google.android.gms.internal.measurement.C1391o)) {
                    sb.append(n9.g());
                }
                i9++;
            }
            sb.delete(0, str2.length());
        }
        return sb.toString();
    }

    public final java.util.Iterator q() {
        return this.f17704a.keySet().iterator();
    }

    public final java.util.List r() {
        java.util.ArrayList arrayList = new java.util.ArrayList(m());
        for (int i9 = 0; i9 < m(); i9++) {
            arrayList.add(n(i9));
        }
        return arrayList;
    }

    public final void s() {
        this.f17704a.clear();
    }

    public final void t(int i9, com.google.android.gms.internal.measurement.InterfaceC1407q interfaceC1407q) {
        if (i9 < 0) {
            throw new java.lang.IllegalArgumentException("Invalid value index: " + i9);
        }
        if (i9 >= m()) {
            v(i9, interfaceC1407q);
            return;
        }
        java.util.SortedMap sortedMap = this.f17704a;
        for (int intValue = ((java.lang.Integer) sortedMap.lastKey()).intValue(); intValue >= i9; intValue--) {
            java.lang.Integer valueOf = java.lang.Integer.valueOf(intValue);
            com.google.android.gms.internal.measurement.InterfaceC1407q interfaceC1407q2 = (com.google.android.gms.internal.measurement.InterfaceC1407q) sortedMap.get(valueOf);
            if (interfaceC1407q2 != null) {
                v(intValue + 1, interfaceC1407q2);
                sortedMap.remove(valueOf);
            }
        }
        v(i9, interfaceC1407q);
    }

    public final java.lang.String toString() {
        return p(",");
    }

    public final void u(int i9) {
        java.util.SortedMap sortedMap = this.f17704a;
        int intValue = ((java.lang.Integer) sortedMap.lastKey()).intValue();
        if (i9 > intValue || i9 < 0) {
            return;
        }
        sortedMap.remove(java.lang.Integer.valueOf(i9));
        if (i9 == intValue) {
            int i10 = i9 - 1;
            java.lang.Integer valueOf = java.lang.Integer.valueOf(i10);
            if (sortedMap.containsKey(valueOf) || i10 < 0) {
                return;
            }
            sortedMap.put(valueOf, com.google.android.gms.internal.measurement.InterfaceC1407q.f17935r);
            return;
        }
        while (true) {
            i9++;
            if (i9 > ((java.lang.Integer) sortedMap.lastKey()).intValue()) {
                return;
            }
            java.lang.Integer valueOf2 = java.lang.Integer.valueOf(i9);
            com.google.android.gms.internal.measurement.InterfaceC1407q interfaceC1407q = (com.google.android.gms.internal.measurement.InterfaceC1407q) sortedMap.get(valueOf2);
            if (interfaceC1407q != null) {
                sortedMap.put(java.lang.Integer.valueOf(i9 - 1), interfaceC1407q);
                sortedMap.remove(valueOf2);
            }
        }
    }

    public final void v(int i9, com.google.android.gms.internal.measurement.InterfaceC1407q interfaceC1407q) {
        if (i9 > 32468) {
            throw new java.lang.IllegalStateException("Array too large");
        }
        if (i9 < 0) {
            throw new java.lang.IndexOutOfBoundsException("Out of bounds index: " + i9);
        }
        if (interfaceC1407q == null) {
            this.f17704a.remove(java.lang.Integer.valueOf(i9));
        } else {
            this.f17704a.put(java.lang.Integer.valueOf(i9), interfaceC1407q);
        }
    }

    public final boolean w(int i9) {
        if (i9 >= 0) {
            java.util.SortedMap sortedMap = this.f17704a;
            if (i9 <= ((java.lang.Integer) sortedMap.lastKey()).intValue()) {
                return sortedMap.containsKey(java.lang.Integer.valueOf(i9));
            }
        }
        throw new java.lang.IndexOutOfBoundsException("Out of bounds index: " + i9);
    }

    public C1310f(java.util.List list) {
        this();
        if (list != null) {
            for (int i9 = 0; i9 < list.size(); i9++) {
                v(i9, (com.google.android.gms.internal.measurement.InterfaceC1407q) list.get(i9));
            }
        }
    }
}
