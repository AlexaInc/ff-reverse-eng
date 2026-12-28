package y;

/* renamed from: y.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class C3465a extends y.i implements j$.util.Map, java.util.Map {

    /* renamed from: d, reason: collision with root package name */
    y.C3465a.C0426a f32818d;

    /* renamed from: e, reason: collision with root package name */
    y.C3465a.c f32819e;

    /* renamed from: f, reason: collision with root package name */
    y.C3465a.e f32820f;

    /* renamed from: y.a$a, reason: collision with other inner class name */
    final class C0426a extends java.util.AbstractSet {
        C0426a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public java.util.Iterator iterator() {
            return y.C3465a.this.new d();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return y.C3465a.this.size();
        }
    }

    /* renamed from: y.a$b */
    final class b extends y.e {
        b() {
            super(y.C3465a.this.size());
        }

        @Override // y.e
        protected java.lang.Object a(int i9) {
            return y.C3465a.this.h(i9);
        }

        @Override // y.e
        protected void b(int i9) {
            y.C3465a.this.j(i9);
        }
    }

    /* renamed from: y.a$d */
    final class d implements java.util.Iterator, java.util.Map.Entry {

        /* renamed from: a, reason: collision with root package name */
        int f32824a;

        /* renamed from: b, reason: collision with root package name */
        int f32825b = -1;

        /* renamed from: c, reason: collision with root package name */
        boolean f32826c;

        d() {
            this.f32824a = y.C3465a.this.size() - 1;
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public java.util.Map.Entry next() {
            if (!hasNext()) {
                throw new java.util.NoSuchElementException();
            }
            this.f32825b++;
            this.f32826c = true;
            return this;
        }

        @Override // java.util.Map.Entry
        public boolean equals(java.lang.Object obj) {
            if (!this.f32826c) {
                throw new java.lang.IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            if (!(obj instanceof java.util.Map.Entry)) {
                return false;
            }
            java.util.Map.Entry entry = (java.util.Map.Entry) obj;
            return z.AbstractC3490a.c(entry.getKey(), y.C3465a.this.h(this.f32825b)) && z.AbstractC3490a.c(entry.getValue(), y.C3465a.this.l(this.f32825b));
        }

        @Override // java.util.Map.Entry
        public java.lang.Object getKey() {
            if (this.f32826c) {
                return y.C3465a.this.h(this.f32825b);
            }
            throw new java.lang.IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Map.Entry
        public java.lang.Object getValue() {
            if (this.f32826c) {
                return y.C3465a.this.l(this.f32825b);
            }
            throw new java.lang.IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f32825b < this.f32824a;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            if (!this.f32826c) {
                throw new java.lang.IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            java.lang.Object h9 = y.C3465a.this.h(this.f32825b);
            java.lang.Object l9 = y.C3465a.this.l(this.f32825b);
            return (h9 == null ? 0 : h9.hashCode()) ^ (l9 != null ? l9.hashCode() : 0);
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f32826c) {
                throw new java.lang.IllegalStateException();
            }
            y.C3465a.this.j(this.f32825b);
            this.f32825b--;
            this.f32824a--;
            this.f32826c = false;
        }

        @Override // java.util.Map.Entry
        public java.lang.Object setValue(java.lang.Object obj) {
            if (this.f32826c) {
                return y.C3465a.this.k(this.f32825b, obj);
            }
            throw new java.lang.IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        public java.lang.String toString() {
            return getKey() + "=" + getValue();
        }
    }

    /* renamed from: y.a$f */
    final class f extends y.e {
        f() {
            super(y.C3465a.this.size());
        }

        @Override // y.e
        protected java.lang.Object a(int i9) {
            return y.C3465a.this.l(i9);
        }

        @Override // y.e
        protected void b(int i9) {
            y.C3465a.this.j(i9);
        }
    }

    public C3465a() {
    }

    static boolean n(java.util.Set set, java.lang.Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof java.util.Set) {
            java.util.Set set2 = (java.util.Set) obj;
            try {
                if (set.size() == set2.size()) {
                    if (set.containsAll(set2)) {
                        return true;
                    }
                }
            } catch (java.lang.ClassCastException | java.lang.NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // j$.util.Map, java.util.Map
    public /* synthetic */ java.lang.Object compute(java.lang.Object obj, java.util.function.BiFunction biFunction) {
        return j$.util.Map.CC.$default$compute(this, obj, biFunction);
    }

    @Override // j$.util.Map, java.util.Map
    public /* synthetic */ java.lang.Object computeIfAbsent(java.lang.Object obj, java.util.function.Function function) {
        return j$.util.Map.CC.$default$computeIfAbsent(this, obj, function);
    }

    @Override // j$.util.Map, java.util.Map
    public /* synthetic */ java.lang.Object computeIfPresent(java.lang.Object obj, java.util.function.BiFunction biFunction) {
        return j$.util.Map.CC.$default$computeIfPresent(this, obj, biFunction);
    }

    @Override // y.i, java.util.Map
    public boolean containsKey(java.lang.Object obj) {
        return super.containsKey(obj);
    }

    @Override // y.i, java.util.Map
    public boolean containsValue(java.lang.Object obj) {
        return super.containsValue(obj);
    }

    @Override // java.util.Map
    public java.util.Set entrySet() {
        y.C3465a.C0426a c0426a = this.f32818d;
        if (c0426a != null) {
            return c0426a;
        }
        y.C3465a.C0426a c0426a2 = new y.C3465a.C0426a();
        this.f32818d = c0426a2;
        return c0426a2;
    }

    @Override // j$.util.Map, java.util.Map
    public /* synthetic */ void forEach(java.util.function.BiConsumer biConsumer) {
        j$.util.Map.CC.$default$forEach(this, biConsumer);
    }

    @Override // y.i, java.util.Map
    public java.lang.Object get(java.lang.Object obj) {
        return super.get(obj);
    }

    @Override // java.util.Map
    public java.util.Set keySet() {
        y.C3465a.c cVar = this.f32819e;
        if (cVar != null) {
            return cVar;
        }
        y.C3465a.c cVar2 = new y.C3465a.c();
        this.f32819e = cVar2;
        return cVar2;
    }

    public boolean m(java.util.Collection collection) {
        java.util.Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // j$.util.Map, java.util.Map
    public /* synthetic */ java.lang.Object merge(java.lang.Object obj, java.lang.Object obj2, java.util.function.BiFunction biFunction) {
        return j$.util.Map.CC.$default$merge(this, obj, obj2, biFunction);
    }

    public boolean o(java.util.Collection collection) {
        int size = size();
        java.util.Iterator it = collection.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
        return size != size();
    }

    public boolean p(java.util.Collection collection) {
        int size = size();
        for (int size2 = size() - 1; size2 >= 0; size2--) {
            if (!collection.contains(h(size2))) {
                j(size2);
            }
        }
        return size != size();
    }

    @Override // java.util.Map
    public void putAll(java.util.Map map) {
        d(size() + map.size());
        for (java.util.Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // y.i, java.util.Map
    public java.lang.Object remove(java.lang.Object obj) {
        return super.remove(obj);
    }

    @Override // j$.util.Map, java.util.Map
    public /* synthetic */ void replaceAll(java.util.function.BiFunction biFunction) {
        j$.util.Map.CC.$default$replaceAll(this, biFunction);
    }

    @Override // java.util.Map
    public java.util.Collection values() {
        y.C3465a.e eVar = this.f32820f;
        if (eVar != null) {
            return eVar;
        }
        y.C3465a.e eVar2 = new y.C3465a.e();
        this.f32820f = eVar2;
        return eVar2;
    }

    public C3465a(int i9) {
        super(i9);
    }

    /* renamed from: y.a$c */
    final class c implements java.util.Set {
        c() {
        }

        @Override // java.util.Set, java.util.Collection
        public boolean add(java.lang.Object obj) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean addAll(java.util.Collection collection) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public void clear() {
            y.C3465a.this.clear();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(java.lang.Object obj) {
            return y.C3465a.this.containsKey(obj);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(java.util.Collection collection) {
            return y.C3465a.this.m(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean equals(java.lang.Object obj) {
            return y.C3465a.n(this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int i9 = 0;
            for (int size = y.C3465a.this.size() - 1; size >= 0; size--) {
                java.lang.Object h9 = y.C3465a.this.h(size);
                i9 += h9 == null ? 0 : h9.hashCode();
            }
            return i9;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            return y.C3465a.this.isEmpty();
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public java.util.Iterator iterator() {
            return y.C3465a.this.new b();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(java.lang.Object obj) {
            int f9 = y.C3465a.this.f(obj);
            if (f9 < 0) {
                return false;
            }
            y.C3465a.this.j(f9);
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(java.util.Collection collection) {
            return y.C3465a.this.o(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(java.util.Collection collection) {
            return y.C3465a.this.p(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public int size() {
            return y.C3465a.this.size();
        }

        @Override // java.util.Set, java.util.Collection
        public java.lang.Object[] toArray() {
            int size = y.C3465a.this.size();
            java.lang.Object[] objArr = new java.lang.Object[size];
            for (int i9 = 0; i9 < size; i9++) {
                objArr[i9] = y.C3465a.this.h(i9);
            }
            return objArr;
        }

        @Override // java.util.Set, java.util.Collection
        public java.lang.Object[] toArray(java.lang.Object[] objArr) {
            int size = size();
            if (objArr.length < size) {
                objArr = (java.lang.Object[]) java.lang.reflect.Array.newInstance(objArr.getClass().getComponentType(), size);
            }
            for (int i9 = 0; i9 < size; i9++) {
                objArr[i9] = y.C3465a.this.h(i9);
            }
            if (objArr.length > size) {
                objArr[size] = null;
            }
            return objArr;
        }
    }

    /* renamed from: y.a$e */
    final class e implements java.util.Collection {
        e() {
        }

        @Override // java.util.Collection
        public boolean add(java.lang.Object obj) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public boolean addAll(java.util.Collection collection) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public void clear() {
            y.C3465a.this.clear();
        }

        @Override // java.util.Collection
        public boolean contains(java.lang.Object obj) {
            return y.C3465a.this.c(obj) >= 0;
        }

        @Override // java.util.Collection
        public boolean containsAll(java.util.Collection collection) {
            java.util.Iterator it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return y.C3465a.this.isEmpty();
        }

        @Override // java.util.Collection, java.lang.Iterable
        public java.util.Iterator iterator() {
            return y.C3465a.this.new f();
        }

        @Override // java.util.Collection
        public boolean remove(java.lang.Object obj) {
            int c9 = y.C3465a.this.c(obj);
            if (c9 < 0) {
                return false;
            }
            y.C3465a.this.j(c9);
            return true;
        }

        @Override // java.util.Collection
        public boolean removeAll(java.util.Collection collection) {
            int size = y.C3465a.this.size();
            int i9 = 0;
            boolean z9 = false;
            while (i9 < size) {
                if (collection.contains(y.C3465a.this.l(i9))) {
                    y.C3465a.this.j(i9);
                    i9--;
                    size--;
                    z9 = true;
                }
                i9++;
            }
            return z9;
        }

        @Override // java.util.Collection
        public boolean retainAll(java.util.Collection collection) {
            int size = y.C3465a.this.size();
            int i9 = 0;
            boolean z9 = false;
            while (i9 < size) {
                if (!collection.contains(y.C3465a.this.l(i9))) {
                    y.C3465a.this.j(i9);
                    i9--;
                    size--;
                    z9 = true;
                }
                i9++;
            }
            return z9;
        }

        @Override // java.util.Collection
        public int size() {
            return y.C3465a.this.size();
        }

        @Override // java.util.Collection
        public java.lang.Object[] toArray() {
            int size = y.C3465a.this.size();
            java.lang.Object[] objArr = new java.lang.Object[size];
            for (int i9 = 0; i9 < size; i9++) {
                objArr[i9] = y.C3465a.this.l(i9);
            }
            return objArr;
        }

        @Override // java.util.Collection
        public java.lang.Object[] toArray(java.lang.Object[] objArr) {
            int size = size();
            if (objArr.length < size) {
                objArr = (java.lang.Object[]) java.lang.reflect.Array.newInstance(objArr.getClass().getComponentType(), size);
            }
            for (int i9 = 0; i9 < size; i9++) {
                objArr[i9] = y.C3465a.this.l(i9);
            }
            if (objArr.length > size) {
                objArr[size] = null;
            }
            return objArr;
        }
    }

    public C3465a(y.i iVar) {
        super(iVar);
    }
}
