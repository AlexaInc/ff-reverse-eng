package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class F1 extends java.util.AbstractMap {

    /* renamed from: a, reason: collision with root package name */
    private final int f16830a;

    /* renamed from: b, reason: collision with root package name */
    private java.util.List f16831b;

    /* renamed from: c, reason: collision with root package name */
    private java.util.Map f16832c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f16833d;

    /* renamed from: e, reason: collision with root package name */
    private volatile com.google.android.gms.internal.drive.O1 f16834e;

    /* renamed from: f, reason: collision with root package name */
    private java.util.Map f16835f;

    /* renamed from: g, reason: collision with root package name */
    private volatile com.google.android.gms.internal.drive.I1 f16836g;

    private F1(int i9) {
        this.f16830a = i9;
        this.f16831b = java.util.Collections.EMPTY_LIST;
        java.util.Map map = java.util.Collections.EMPTY_MAP;
        this.f16832c = map;
        this.f16835f = map;
    }

    private final int d(java.lang.Comparable comparable) {
        int i9;
        int size = this.f16831b.size();
        int i10 = size - 1;
        if (i10 >= 0) {
            int compareTo = comparable.compareTo((java.lang.Comparable) ((com.google.android.gms.internal.drive.M1) this.f16831b.get(i10)).getKey());
            if (compareTo > 0) {
                i9 = size + 1;
                return -i9;
            }
            if (compareTo == 0) {
                return i10;
            }
        }
        int i11 = 0;
        while (i11 <= i10) {
            int i12 = (i11 + i10) / 2;
            int compareTo2 = comparable.compareTo((java.lang.Comparable) ((com.google.android.gms.internal.drive.M1) this.f16831b.get(i12)).getKey());
            if (compareTo2 < 0) {
                i10 = i12 - 1;
            } else {
                if (compareTo2 <= 0) {
                    return i12;
                }
                i11 = i12 + 1;
            }
        }
        i9 = i11 + 1;
        return -i9;
    }

    static com.google.android.gms.internal.drive.F1 h(int i9) {
        return new com.google.android.gms.internal.drive.G1(i9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final java.lang.Object j(int i9) {
        r();
        java.lang.Object value = ((com.google.android.gms.internal.drive.M1) this.f16831b.remove(i9)).getValue();
        if (!this.f16832c.isEmpty()) {
            java.util.Iterator it = s().entrySet().iterator();
            this.f16831b.add(new com.google.android.gms.internal.drive.M1(this, (java.util.Map.Entry) it.next()));
            it.remove();
        }
        return value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r() {
        if (this.f16833d) {
            throw new java.lang.UnsupportedOperationException();
        }
    }

    private final java.util.SortedMap s() {
        r();
        if (this.f16832c.isEmpty() && !(this.f16832c instanceof java.util.TreeMap)) {
            java.util.TreeMap treeMap = new java.util.TreeMap();
            this.f16832c = treeMap;
            this.f16835f = treeMap.descendingMap();
        }
        return (java.util.SortedMap) this.f16832c;
    }

    public final boolean c() {
        return this.f16833d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        r();
        if (!this.f16831b.isEmpty()) {
            this.f16831b.clear();
        }
        if (this.f16832c.isEmpty()) {
            return;
        }
        this.f16832c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(java.lang.Object obj) {
        java.lang.Comparable comparable = (java.lang.Comparable) obj;
        return d(comparable) >= 0 || this.f16832c.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public java.util.Set entrySet() {
        if (this.f16834e == null) {
            this.f16834e = new com.google.android.gms.internal.drive.O1(this, null);
        }
        return this.f16834e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.google.android.gms.internal.drive.F1)) {
            return super.equals(obj);
        }
        com.google.android.gms.internal.drive.F1 f12 = (com.google.android.gms.internal.drive.F1) obj;
        int size = size();
        if (size != f12.size()) {
            return false;
        }
        int o9 = o();
        if (o9 != f12.o()) {
            return entrySet().equals(f12.entrySet());
        }
        for (int i9 = 0; i9 < o9; i9++) {
            if (!i(i9).equals(f12.i(i9))) {
                return false;
            }
        }
        if (o9 != size) {
            return this.f16832c.equals(f12.f16832c);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final java.lang.Object put(java.lang.Comparable comparable, java.lang.Object obj) {
        r();
        int d9 = d(comparable);
        if (d9 >= 0) {
            return ((com.google.android.gms.internal.drive.M1) this.f16831b.get(d9)).setValue(obj);
        }
        r();
        if (this.f16831b.isEmpty() && !(this.f16831b instanceof java.util.ArrayList)) {
            this.f16831b = new java.util.ArrayList(this.f16830a);
        }
        int i9 = -(d9 + 1);
        if (i9 >= this.f16830a) {
            return s().put(comparable, obj);
        }
        int size = this.f16831b.size();
        int i10 = this.f16830a;
        if (size == i10) {
            com.google.android.gms.internal.drive.M1 m12 = (com.google.android.gms.internal.drive.M1) this.f16831b.remove(i10 - 1);
            s().put((java.lang.Comparable) m12.getKey(), m12.getValue());
        }
        this.f16831b.add(i9, new com.google.android.gms.internal.drive.M1(this, comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public java.lang.Object get(java.lang.Object obj) {
        java.lang.Comparable comparable = (java.lang.Comparable) obj;
        int d9 = d(comparable);
        return d9 >= 0 ? ((com.google.android.gms.internal.drive.M1) this.f16831b.get(d9)).getValue() : this.f16832c.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int o9 = o();
        int i9 = 0;
        for (int i10 = 0; i10 < o9; i10++) {
            i9 += ((com.google.android.gms.internal.drive.M1) this.f16831b.get(i10)).hashCode();
        }
        return this.f16832c.size() > 0 ? i9 + this.f16832c.hashCode() : i9;
    }

    public final java.util.Map.Entry i(int i9) {
        return (java.util.Map.Entry) this.f16831b.get(i9);
    }

    public void l() {
        if (this.f16833d) {
            return;
        }
        this.f16832c = this.f16832c.isEmpty() ? java.util.Collections.EMPTY_MAP : j$.util.DesugarCollections.unmodifiableMap(this.f16832c);
        this.f16835f = this.f16835f.isEmpty() ? java.util.Collections.EMPTY_MAP : j$.util.DesugarCollections.unmodifiableMap(this.f16835f);
        this.f16833d = true;
    }

    public final int o() {
        return this.f16831b.size();
    }

    public final java.lang.Iterable p() {
        return this.f16832c.isEmpty() ? com.google.android.gms.internal.drive.J1.a() : this.f16832c.entrySet();
    }

    final java.util.Set q() {
        if (this.f16836g == null) {
            this.f16836g = new com.google.android.gms.internal.drive.I1(this, null);
        }
        return this.f16836g;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public java.lang.Object remove(java.lang.Object obj) {
        r();
        java.lang.Comparable comparable = (java.lang.Comparable) obj;
        int d9 = d(comparable);
        if (d9 >= 0) {
            return j(d9);
        }
        if (this.f16832c.isEmpty()) {
            return null;
        }
        return this.f16832c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f16831b.size() + this.f16832c.size();
    }

    /* synthetic */ F1(int i9, com.google.android.gms.internal.drive.G1 g12) {
        this(i9);
    }
}
