package androidx.datastore.preferences.protobuf;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class b0 extends java.util.AbstractMap {

    /* renamed from: a, reason: collision with root package name */
    private java.util.List f9442a;

    /* renamed from: b, reason: collision with root package name */
    private java.util.Map f9443b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f9444c;

    /* renamed from: d, reason: collision with root package name */
    private volatile androidx.datastore.preferences.protobuf.b0.f f9445d;

    /* renamed from: e, reason: collision with root package name */
    private java.util.Map f9446e;

    /* renamed from: f, reason: collision with root package name */
    private volatile androidx.datastore.preferences.protobuf.b0.c f9447f;

    class a extends androidx.datastore.preferences.protobuf.b0 {
        a() {
            super(null);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ java.lang.Object put(java.lang.Object obj, java.lang.Object obj2) {
            return super.t((java.lang.Comparable) obj, obj2);
        }

        @Override // androidx.datastore.preferences.protobuf.b0
        public void r() {
            if (!q()) {
                if (m() > 0) {
                    android.support.v4.media.session.b.a(l(0).getKey());
                    throw null;
                }
                java.util.Iterator it = o().iterator();
                if (it.hasNext()) {
                    android.support.v4.media.session.b.a(((java.util.Map.Entry) it.next()).getKey());
                    throw null;
                }
            }
            super.r();
        }
    }

    private class c extends androidx.datastore.preferences.protobuf.b0.f {
        private c() {
            super(androidx.datastore.preferences.protobuf.b0.this, null);
        }

        @Override // androidx.datastore.preferences.protobuf.b0.f, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public java.util.Iterator iterator() {
            return new androidx.datastore.preferences.protobuf.b0.b(androidx.datastore.preferences.protobuf.b0.this, null);
        }

        /* synthetic */ c(androidx.datastore.preferences.protobuf.b0 b0Var, androidx.datastore.preferences.protobuf.b0.a aVar) {
            this();
        }
    }

    private class d implements java.lang.Comparable, java.util.Map.Entry {

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.Comparable f9452a;

        /* renamed from: b, reason: collision with root package name */
        private java.lang.Object f9453b;

        d(androidx.datastore.preferences.protobuf.b0 b0Var, java.util.Map.Entry entry) {
            this((java.lang.Comparable) entry.getKey(), entry.getValue());
        }

        private boolean b(java.lang.Object obj, java.lang.Object obj2) {
            return obj == null ? obj2 == null : obj.equals(obj2);
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(androidx.datastore.preferences.protobuf.b0.d dVar) {
            return getKey().compareTo(dVar.getKey());
        }

        @Override // java.util.Map.Entry
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public java.lang.Comparable getKey() {
            return this.f9452a;
        }

        @Override // java.util.Map.Entry
        public boolean equals(java.lang.Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof java.util.Map.Entry)) {
                return false;
            }
            java.util.Map.Entry entry = (java.util.Map.Entry) obj;
            return b(this.f9452a, entry.getKey()) && b(this.f9453b, entry.getValue());
        }

        @Override // java.util.Map.Entry
        public java.lang.Object getValue() {
            return this.f9453b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            java.lang.Comparable comparable = this.f9452a;
            int hashCode = comparable == null ? 0 : comparable.hashCode();
            java.lang.Object obj = this.f9453b;
            return hashCode ^ (obj != null ? obj.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public java.lang.Object setValue(java.lang.Object obj) {
            androidx.datastore.preferences.protobuf.b0.this.i();
            java.lang.Object obj2 = this.f9453b;
            this.f9453b = obj;
            return obj2;
        }

        public java.lang.String toString() {
            return this.f9452a + "=" + this.f9453b;
        }

        d(java.lang.Comparable comparable, java.lang.Object obj) {
            this.f9452a = comparable;
            this.f9453b = obj;
        }
    }

    private class f extends java.util.AbstractSet {
        private f() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean add(java.util.Map.Entry entry) {
            if (contains(entry)) {
                return false;
            }
            androidx.datastore.preferences.protobuf.b0.this.t((java.lang.Comparable) entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            androidx.datastore.preferences.protobuf.b0.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(java.lang.Object obj) {
            java.util.Map.Entry entry = (java.util.Map.Entry) obj;
            java.lang.Object obj2 = androidx.datastore.preferences.protobuf.b0.this.get(entry.getKey());
            java.lang.Object value = entry.getValue();
            if (obj2 != value) {
                return obj2 != null && obj2.equals(value);
            }
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public java.util.Iterator iterator() {
            return new androidx.datastore.preferences.protobuf.b0.e(androidx.datastore.preferences.protobuf.b0.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(java.lang.Object obj) {
            java.util.Map.Entry entry = (java.util.Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            androidx.datastore.preferences.protobuf.b0.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return androidx.datastore.preferences.protobuf.b0.this.size();
        }

        /* synthetic */ f(androidx.datastore.preferences.protobuf.b0 b0Var, androidx.datastore.preferences.protobuf.b0.a aVar) {
            this();
        }
    }

    /* synthetic */ b0(androidx.datastore.preferences.protobuf.b0.a aVar) {
        this();
    }

    private int h(java.lang.Comparable comparable) {
        int i9;
        int size = this.f9442a.size();
        int i10 = size - 1;
        if (i10 >= 0) {
            int compareTo = comparable.compareTo(((androidx.datastore.preferences.protobuf.b0.d) this.f9442a.get(i10)).getKey());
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
            int compareTo2 = comparable.compareTo(((androidx.datastore.preferences.protobuf.b0.d) this.f9442a.get(i12)).getKey());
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

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        if (this.f9444c) {
            throw new java.lang.UnsupportedOperationException();
        }
    }

    private void k() {
        i();
        if (!this.f9442a.isEmpty() || (this.f9442a instanceof java.util.ArrayList)) {
            return;
        }
        this.f9442a = new java.util.ArrayList(16);
    }

    private java.util.SortedMap p() {
        i();
        if (this.f9443b.isEmpty() && !(this.f9443b instanceof java.util.TreeMap)) {
            java.util.TreeMap treeMap = new java.util.TreeMap();
            this.f9443b = treeMap;
            this.f9446e = treeMap.descendingMap();
        }
        return (java.util.SortedMap) this.f9443b;
    }

    static androidx.datastore.preferences.protobuf.b0 s() {
        return new androidx.datastore.preferences.protobuf.b0.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public java.lang.Object u(int i9) {
        i();
        java.lang.Object value = ((androidx.datastore.preferences.protobuf.b0.d) this.f9442a.remove(i9)).getValue();
        if (!this.f9443b.isEmpty()) {
            java.util.Iterator it = p().entrySet().iterator();
            this.f9442a.add(new androidx.datastore.preferences.protobuf.b0.d(this, (java.util.Map.Entry) it.next()));
            it.remove();
        }
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        i();
        if (!this.f9442a.isEmpty()) {
            this.f9442a.clear();
        }
        if (this.f9443b.isEmpty()) {
            return;
        }
        this.f9443b.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(java.lang.Object obj) {
        java.lang.Comparable comparable = (java.lang.Comparable) obj;
        return h(comparable) >= 0 || this.f9443b.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public java.util.Set entrySet() {
        if (this.f9445d == null) {
            this.f9445d = new androidx.datastore.preferences.protobuf.b0.f(this, null);
        }
        return this.f9445d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof androidx.datastore.preferences.protobuf.b0)) {
            return super.equals(obj);
        }
        androidx.datastore.preferences.protobuf.b0 b0Var = (androidx.datastore.preferences.protobuf.b0) obj;
        int size = size();
        if (size != b0Var.size()) {
            return false;
        }
        int m9 = m();
        if (m9 != b0Var.m()) {
            return entrySet().equals(b0Var.entrySet());
        }
        for (int i9 = 0; i9 < m9; i9++) {
            if (!l(i9).equals(b0Var.l(i9))) {
                return false;
            }
        }
        if (m9 != size) {
            return this.f9443b.equals(b0Var.f9443b);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public java.lang.Object get(java.lang.Object obj) {
        java.lang.Comparable comparable = (java.lang.Comparable) obj;
        int h9 = h(comparable);
        return h9 >= 0 ? ((androidx.datastore.preferences.protobuf.b0.d) this.f9442a.get(h9)).getValue() : this.f9443b.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int m9 = m();
        int i9 = 0;
        for (int i10 = 0; i10 < m9; i10++) {
            i9 += ((androidx.datastore.preferences.protobuf.b0.d) this.f9442a.get(i10)).hashCode();
        }
        return n() > 0 ? i9 + this.f9443b.hashCode() : i9;
    }

    java.util.Set j() {
        if (this.f9447f == null) {
            this.f9447f = new androidx.datastore.preferences.protobuf.b0.c(this, null);
        }
        return this.f9447f;
    }

    public java.util.Map.Entry l(int i9) {
        return (java.util.Map.Entry) this.f9442a.get(i9);
    }

    public int m() {
        return this.f9442a.size();
    }

    public int n() {
        return this.f9443b.size();
    }

    public java.lang.Iterable o() {
        return this.f9443b.isEmpty() ? java.util.Collections.EMPTY_SET : this.f9443b.entrySet();
    }

    public boolean q() {
        return this.f9444c;
    }

    public void r() {
        if (this.f9444c) {
            return;
        }
        this.f9443b = this.f9443b.isEmpty() ? java.util.Collections.EMPTY_MAP : j$.util.DesugarCollections.unmodifiableMap(this.f9443b);
        this.f9446e = this.f9446e.isEmpty() ? java.util.Collections.EMPTY_MAP : j$.util.DesugarCollections.unmodifiableMap(this.f9446e);
        this.f9444c = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public java.lang.Object remove(java.lang.Object obj) {
        i();
        java.lang.Comparable comparable = (java.lang.Comparable) obj;
        int h9 = h(comparable);
        if (h9 >= 0) {
            return u(h9);
        }
        if (this.f9443b.isEmpty()) {
            return null;
        }
        return this.f9443b.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f9442a.size() + this.f9443b.size();
    }

    public java.lang.Object t(java.lang.Comparable comparable, java.lang.Object obj) {
        i();
        int h9 = h(comparable);
        if (h9 >= 0) {
            return ((androidx.datastore.preferences.protobuf.b0.d) this.f9442a.get(h9)).setValue(obj);
        }
        k();
        int i9 = -(h9 + 1);
        if (i9 >= 16) {
            return p().put(comparable, obj);
        }
        if (this.f9442a.size() == 16) {
            androidx.datastore.preferences.protobuf.b0.d dVar = (androidx.datastore.preferences.protobuf.b0.d) this.f9442a.remove(15);
            p().put(dVar.getKey(), dVar.getValue());
        }
        this.f9442a.add(i9, new androidx.datastore.preferences.protobuf.b0.d(comparable, obj));
        return null;
    }

    private class b implements java.util.Iterator {

        /* renamed from: a, reason: collision with root package name */
        private int f9448a;

        /* renamed from: b, reason: collision with root package name */
        private java.util.Iterator f9449b;

        private b() {
            this.f9448a = androidx.datastore.preferences.protobuf.b0.this.f9442a.size();
        }

        private java.util.Iterator a() {
            if (this.f9449b == null) {
                this.f9449b = androidx.datastore.preferences.protobuf.b0.this.f9446e.entrySet().iterator();
            }
            return this.f9449b;
        }

        @Override // java.util.Iterator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public java.util.Map.Entry next() {
            if (a().hasNext()) {
                return (java.util.Map.Entry) a().next();
            }
            java.util.List list = androidx.datastore.preferences.protobuf.b0.this.f9442a;
            int i9 = this.f9448a - 1;
            this.f9448a = i9;
            return (java.util.Map.Entry) list.get(i9);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int i9 = this.f9448a;
            return (i9 > 0 && i9 <= androidx.datastore.preferences.protobuf.b0.this.f9442a.size()) || a().hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new java.lang.UnsupportedOperationException();
        }

        /* synthetic */ b(androidx.datastore.preferences.protobuf.b0 b0Var, androidx.datastore.preferences.protobuf.b0.a aVar) {
            this();
        }
    }

    private class e implements java.util.Iterator {

        /* renamed from: a, reason: collision with root package name */
        private int f9455a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f9456b;

        /* renamed from: c, reason: collision with root package name */
        private java.util.Iterator f9457c;

        private e() {
            this.f9455a = -1;
        }

        private java.util.Iterator a() {
            if (this.f9457c == null) {
                this.f9457c = androidx.datastore.preferences.protobuf.b0.this.f9443b.entrySet().iterator();
            }
            return this.f9457c;
        }

        @Override // java.util.Iterator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public java.util.Map.Entry next() {
            this.f9456b = true;
            int i9 = this.f9455a + 1;
            this.f9455a = i9;
            return i9 < androidx.datastore.preferences.protobuf.b0.this.f9442a.size() ? (java.util.Map.Entry) androidx.datastore.preferences.protobuf.b0.this.f9442a.get(this.f9455a) : (java.util.Map.Entry) a().next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f9455a + 1 < androidx.datastore.preferences.protobuf.b0.this.f9442a.size() || (!androidx.datastore.preferences.protobuf.b0.this.f9443b.isEmpty() && a().hasNext());
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f9456b) {
                throw new java.lang.IllegalStateException("remove() was called before next()");
            }
            this.f9456b = false;
            androidx.datastore.preferences.protobuf.b0.this.i();
            if (this.f9455a >= androidx.datastore.preferences.protobuf.b0.this.f9442a.size()) {
                a().remove();
                return;
            }
            androidx.datastore.preferences.protobuf.b0 b0Var = androidx.datastore.preferences.protobuf.b0.this;
            int i9 = this.f9455a;
            this.f9455a = i9 - 1;
            b0Var.u(i9);
        }

        /* synthetic */ e(androidx.datastore.preferences.protobuf.b0 b0Var, androidx.datastore.preferences.protobuf.b0.a aVar) {
            this();
        }
    }

    private b0() {
        this.f9442a = java.util.Collections.EMPTY_LIST;
        java.util.Map map = java.util.Collections.EMPTY_MAP;
        this.f9443b = map;
        this.f9446e = map;
    }
}
