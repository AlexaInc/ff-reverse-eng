package t7;

/* renamed from: t7.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C3299b extends kotlin.collections.AbstractC2697f implements java.util.List, java.util.RandomAccess, java.io.Serializable, H7.b {

    /* renamed from: d, reason: collision with root package name */
    @org.jetbrains.annotations.NotNull
    private static final t7.C3299b.C0387b f30862d = new t7.C3299b.C0387b(null);

    /* renamed from: e, reason: collision with root package name */
    private static final t7.C3299b f30863e;

    /* renamed from: a, reason: collision with root package name */
    private java.lang.Object[] f30864a;

    /* renamed from: b, reason: collision with root package name */
    private int f30865b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f30866c;

    /* renamed from: t7.b$a */
    public static final class a extends kotlin.collections.AbstractC2697f implements java.util.List, java.util.RandomAccess, java.io.Serializable, H7.b {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.Object[] f30867a;

        /* renamed from: b, reason: collision with root package name */
        private final int f30868b;

        /* renamed from: c, reason: collision with root package name */
        private int f30869c;

        /* renamed from: d, reason: collision with root package name */
        private final t7.C3299b.a f30870d;

        /* renamed from: e, reason: collision with root package name */
        private final t7.C3299b f30871e;

        /* renamed from: t7.b$a$a, reason: collision with other inner class name */
        private static final class C0386a implements java.util.ListIterator, H7.a {

            /* renamed from: a, reason: collision with root package name */
            private final t7.C3299b.a f30872a;

            /* renamed from: b, reason: collision with root package name */
            private int f30873b;

            /* renamed from: c, reason: collision with root package name */
            private int f30874c;

            /* renamed from: d, reason: collision with root package name */
            private int f30875d;

            public C0386a(t7.C3299b.a list, int i9) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "list");
                this.f30872a = list;
                this.f30873b = i9;
                this.f30874c = -1;
                this.f30875d = ((java.util.AbstractList) list).modCount;
            }

            private final void a() {
                if (((java.util.AbstractList) this.f30872a.f30871e).modCount != this.f30875d) {
                    throw new java.util.ConcurrentModificationException();
                }
            }

            @Override // java.util.ListIterator
            public void add(java.lang.Object obj) {
                a();
                t7.C3299b.a aVar = this.f30872a;
                int i9 = this.f30873b;
                this.f30873b = i9 + 1;
                aVar.add(i9, obj);
                this.f30874c = -1;
                this.f30875d = ((java.util.AbstractList) this.f30872a).modCount;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public boolean hasNext() {
                return this.f30873b < this.f30872a.f30869c;
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return this.f30873b > 0;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public java.lang.Object next() {
                a();
                if (this.f30873b >= this.f30872a.f30869c) {
                    throw new java.util.NoSuchElementException();
                }
                int i9 = this.f30873b;
                this.f30873b = i9 + 1;
                this.f30874c = i9;
                return this.f30872a.f30867a[this.f30872a.f30868b + this.f30874c];
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return this.f30873b;
            }

            @Override // java.util.ListIterator
            public java.lang.Object previous() {
                a();
                int i9 = this.f30873b;
                if (i9 <= 0) {
                    throw new java.util.NoSuchElementException();
                }
                int i10 = i9 - 1;
                this.f30873b = i10;
                this.f30874c = i10;
                return this.f30872a.f30867a[this.f30872a.f30868b + this.f30874c];
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return this.f30873b - 1;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public void remove() {
                a();
                int i9 = this.f30874c;
                if (i9 == -1) {
                    throw new java.lang.IllegalStateException("Call next() or previous() before removing element from the iterator.");
                }
                this.f30872a.remove(i9);
                this.f30873b = this.f30874c;
                this.f30874c = -1;
                this.f30875d = ((java.util.AbstractList) this.f30872a).modCount;
            }

            @Override // java.util.ListIterator
            public void set(java.lang.Object obj) {
                a();
                int i9 = this.f30874c;
                if (i9 == -1) {
                    throw new java.lang.IllegalStateException("Call next() or previous() before replacing element from the iterator.");
                }
                this.f30872a.set(i9, obj);
            }
        }

        public a(java.lang.Object[] backing, int i9, int i10, t7.C3299b.a aVar, t7.C3299b root) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(backing, "backing");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(root, "root");
            this.f30867a = backing;
            this.f30868b = i9;
            this.f30869c = i10;
            this.f30870d = aVar;
            this.f30871e = root;
            ((java.util.AbstractList) this).modCount = ((java.util.AbstractList) root).modCount;
        }

        private final void j(int i9, java.util.Collection collection, int i10) {
            q();
            t7.C3299b.a aVar = this.f30870d;
            if (aVar != null) {
                aVar.j(i9, collection, i10);
            } else {
                this.f30871e.n(i9, collection, i10);
            }
            this.f30867a = this.f30871e.f30864a;
            this.f30869c += i10;
        }

        private final void k(int i9, java.lang.Object obj) {
            q();
            t7.C3299b.a aVar = this.f30870d;
            if (aVar != null) {
                aVar.k(i9, obj);
            } else {
                this.f30871e.p(i9, obj);
            }
            this.f30867a = this.f30871e.f30864a;
            this.f30869c++;
        }

        private final void l() {
            if (((java.util.AbstractList) this.f30871e).modCount != ((java.util.AbstractList) this).modCount) {
                throw new java.util.ConcurrentModificationException();
            }
        }

        private final void m() {
            if (p()) {
                throw new java.lang.UnsupportedOperationException();
            }
        }

        private final boolean n(java.util.List list) {
            boolean h9;
            h9 = t7.AbstractC3300c.h(this.f30867a, this.f30868b, this.f30869c, list);
            return h9;
        }

        private final boolean p() {
            return this.f30871e.f30866c;
        }

        private final void q() {
            ((java.util.AbstractList) this).modCount++;
        }

        private final java.lang.Object r(int i9) {
            q();
            t7.C3299b.a aVar = this.f30870d;
            this.f30869c--;
            return aVar != null ? aVar.r(i9) : this.f30871e.x(i9);
        }

        private final void s(int i9, int i10) {
            if (i10 > 0) {
                q();
            }
            t7.C3299b.a aVar = this.f30870d;
            if (aVar != null) {
                aVar.s(i9, i10);
            } else {
                this.f30871e.y(i9, i10);
            }
            this.f30869c -= i10;
        }

        private final int t(int i9, int i10, java.util.Collection collection, boolean z9) {
            t7.C3299b.a aVar = this.f30870d;
            int t9 = aVar != null ? aVar.t(i9, i10, collection, z9) : this.f30871e.z(i9, i10, collection, z9);
            if (t9 > 0) {
                q();
            }
            this.f30869c -= t9;
            return t9;
        }

        private final java.lang.Object writeReplace() {
            if (p()) {
                return new t7.C3305h(this, 0);
            }
            throw new java.io.NotSerializableException("The list cannot be serialized while it is being built.");
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean add(java.lang.Object obj) {
            m();
            l();
            k(this.f30868b + this.f30869c, obj);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean addAll(java.util.Collection elements) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(elements, "elements");
            m();
            l();
            int size = elements.size();
            j(this.f30868b + this.f30869c, elements, size);
            return size > 0;
        }

        @Override // kotlin.collections.AbstractC2697f
        public int b() {
            l();
            return this.f30869c;
        }

        @Override // kotlin.collections.AbstractC2697f
        public java.lang.Object c(int i9) {
            m();
            l();
            kotlin.collections.AbstractC2695d.f27342a.b(i9, this.f30869c);
            return r(this.f30868b + i9);
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            m();
            l();
            s(this.f30868b, this.f30869c);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(java.lang.Object obj) {
            l();
            if (obj != this) {
                return (obj instanceof java.util.List) && n((java.util.List) obj);
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.List
        public java.lang.Object get(int i9) {
            l();
            kotlin.collections.AbstractC2695d.f27342a.b(i9, this.f30869c);
            return this.f30867a[this.f30868b + i9];
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int i9;
            l();
            i9 = t7.AbstractC3300c.i(this.f30867a, this.f30868b, this.f30869c);
            return i9;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(java.lang.Object obj) {
            l();
            for (int i9 = 0; i9 < this.f30869c; i9++) {
                if (kotlin.jvm.internal.Intrinsics.a(this.f30867a[this.f30868b + i9], obj)) {
                    return i9;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            l();
            return this.f30869c == 0;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public java.util.Iterator iterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(java.lang.Object obj) {
            l();
            for (int i9 = this.f30869c - 1; i9 >= 0; i9--) {
                if (kotlin.jvm.internal.Intrinsics.a(this.f30867a[this.f30868b + i9], obj)) {
                    return i9;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public java.util.ListIterator listIterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean remove(java.lang.Object obj) {
            m();
            l();
            int indexOf = indexOf(obj);
            if (indexOf >= 0) {
                remove(indexOf);
            }
            return indexOf >= 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean removeAll(java.util.Collection elements) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(elements, "elements");
            m();
            l();
            return t(this.f30868b, this.f30869c, elements, false) > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean retainAll(java.util.Collection elements) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(elements, "elements");
            m();
            l();
            return t(this.f30868b, this.f30869c, elements, true) > 0;
        }

        @Override // java.util.AbstractList, java.util.List
        public java.lang.Object set(int i9, java.lang.Object obj) {
            m();
            l();
            kotlin.collections.AbstractC2695d.f27342a.b(i9, this.f30869c);
            java.lang.Object[] objArr = this.f30867a;
            int i10 = this.f30868b;
            java.lang.Object obj2 = objArr[i10 + i9];
            objArr[i10 + i9] = obj;
            return obj2;
        }

        @Override // java.util.AbstractList, java.util.List
        public java.util.List subList(int i9, int i10) {
            kotlin.collections.AbstractC2695d.f27342a.d(i9, i10, this.f30869c);
            return new t7.C3299b.a(this.f30867a, this.f30868b + i9, i10 - i9, this, this.f30871e);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public java.lang.Object[] toArray(java.lang.Object[] array) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(array, "array");
            l();
            int length = array.length;
            int i9 = this.f30869c;
            if (length >= i9) {
                java.lang.Object[] objArr = this.f30867a;
                int i10 = this.f30868b;
                kotlin.collections.AbstractC2701j.i(objArr, array, 0, i10, i9 + i10);
                return kotlin.collections.CollectionsKt.f(this.f30869c, array);
            }
            java.lang.Object[] objArr2 = this.f30867a;
            int i11 = this.f30868b;
            java.lang.Object[] copyOfRange = java.util.Arrays.copyOfRange(objArr2, i11, i9 + i11, array.getClass());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(copyOfRange, "copyOfRange(...)");
            return copyOfRange;
        }

        @Override // java.util.AbstractCollection
        public java.lang.String toString() {
            java.lang.String j9;
            l();
            j9 = t7.AbstractC3300c.j(this.f30867a, this.f30868b, this.f30869c, this);
            return j9;
        }

        @Override // java.util.AbstractList, java.util.List
        public java.util.ListIterator listIterator(int i9) {
            l();
            kotlin.collections.AbstractC2695d.f27342a.c(i9, this.f30869c);
            return new t7.C3299b.a.C0386a(this, i9);
        }

        @Override // java.util.AbstractList, java.util.List
        public void add(int i9, java.lang.Object obj) {
            m();
            l();
            kotlin.collections.AbstractC2695d.f27342a.c(i9, this.f30869c);
            k(this.f30868b + i9, obj);
        }

        @Override // java.util.AbstractList, java.util.List
        public boolean addAll(int i9, java.util.Collection elements) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(elements, "elements");
            m();
            l();
            kotlin.collections.AbstractC2695d.f27342a.c(i9, this.f30869c);
            int size = elements.size();
            j(this.f30868b + i9, elements, size);
            return size > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public java.lang.Object[] toArray() {
            l();
            java.lang.Object[] objArr = this.f30867a;
            int i9 = this.f30868b;
            return kotlin.collections.AbstractC2701j.n(objArr, i9, this.f30869c + i9);
        }
    }

    /* renamed from: t7.b$b, reason: collision with other inner class name */
    private static final class C0387b {
        public /* synthetic */ C0387b(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0387b() {
        }
    }

    /* renamed from: t7.b$c */
    private static final class c implements java.util.ListIterator, H7.a {

        /* renamed from: a, reason: collision with root package name */
        private final t7.C3299b f30876a;

        /* renamed from: b, reason: collision with root package name */
        private int f30877b;

        /* renamed from: c, reason: collision with root package name */
        private int f30878c;

        /* renamed from: d, reason: collision with root package name */
        private int f30879d;

        public c(t7.C3299b list, int i9) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "list");
            this.f30876a = list;
            this.f30877b = i9;
            this.f30878c = -1;
            this.f30879d = ((java.util.AbstractList) list).modCount;
        }

        private final void a() {
            if (((java.util.AbstractList) this.f30876a).modCount != this.f30879d) {
                throw new java.util.ConcurrentModificationException();
            }
        }

        @Override // java.util.ListIterator
        public void add(java.lang.Object obj) {
            a();
            t7.C3299b c3299b = this.f30876a;
            int i9 = this.f30877b;
            this.f30877b = i9 + 1;
            c3299b.add(i9, obj);
            this.f30878c = -1;
            this.f30879d = ((java.util.AbstractList) this.f30876a).modCount;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f30877b < this.f30876a.f30865b;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f30877b > 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public java.lang.Object next() {
            a();
            if (this.f30877b >= this.f30876a.f30865b) {
                throw new java.util.NoSuchElementException();
            }
            int i9 = this.f30877b;
            this.f30877b = i9 + 1;
            this.f30878c = i9;
            return this.f30876a.f30864a[this.f30878c];
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f30877b;
        }

        @Override // java.util.ListIterator
        public java.lang.Object previous() {
            a();
            int i9 = this.f30877b;
            if (i9 <= 0) {
                throw new java.util.NoSuchElementException();
            }
            int i10 = i9 - 1;
            this.f30877b = i10;
            this.f30878c = i10;
            return this.f30876a.f30864a[this.f30878c];
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f30877b - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            a();
            int i9 = this.f30878c;
            if (i9 == -1) {
                throw new java.lang.IllegalStateException("Call next() or previous() before removing element from the iterator.");
            }
            this.f30876a.remove(i9);
            this.f30877b = this.f30878c;
            this.f30878c = -1;
            this.f30879d = ((java.util.AbstractList) this.f30876a).modCount;
        }

        @Override // java.util.ListIterator
        public void set(java.lang.Object obj) {
            a();
            int i9 = this.f30878c;
            if (i9 == -1) {
                throw new java.lang.IllegalStateException("Call next() or previous() before replacing element from the iterator.");
            }
            this.f30876a.set(i9, obj);
        }
    }

    static {
        t7.C3299b c3299b = new t7.C3299b(0);
        c3299b.f30866c = true;
        f30863e = c3299b;
    }

    public C3299b() {
        this(0, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n(int i9, java.util.Collection collection, int i10) {
        w();
        v(i9, i10);
        java.util.Iterator it = collection.iterator();
        for (int i11 = 0; i11 < i10; i11++) {
            this.f30864a[i9 + i11] = it.next();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p(int i9, java.lang.Object obj) {
        w();
        v(i9, 1);
        this.f30864a[i9] = obj;
    }

    private final void r() {
        if (this.f30866c) {
            throw new java.lang.UnsupportedOperationException();
        }
    }

    private final boolean s(java.util.List list) {
        boolean h9;
        h9 = t7.AbstractC3300c.h(this.f30864a, 0, this.f30865b, list);
        return h9;
    }

    private final void t(int i9) {
        if (i9 < 0) {
            throw new java.lang.OutOfMemoryError();
        }
        java.lang.Object[] objArr = this.f30864a;
        if (i9 > objArr.length) {
            this.f30864a = t7.AbstractC3300c.e(this.f30864a, kotlin.collections.AbstractC2695d.f27342a.e(objArr.length, i9));
        }
    }

    private final void u(int i9) {
        t(this.f30865b + i9);
    }

    private final void v(int i9, int i10) {
        u(i10);
        java.lang.Object[] objArr = this.f30864a;
        kotlin.collections.AbstractC2701j.i(objArr, objArr, i9 + i10, i9, this.f30865b);
        this.f30865b += i10;
    }

    private final void w() {
        ((java.util.AbstractList) this).modCount++;
    }

    private final java.lang.Object writeReplace() {
        if (this.f30866c) {
            return new t7.C3305h(this, 0);
        }
        throw new java.io.NotSerializableException("The list cannot be serialized while it is being built.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final java.lang.Object x(int i9) {
        w();
        java.lang.Object[] objArr = this.f30864a;
        java.lang.Object obj = objArr[i9];
        kotlin.collections.AbstractC2701j.i(objArr, objArr, i9, i9 + 1, this.f30865b);
        t7.AbstractC3300c.f(this.f30864a, this.f30865b - 1);
        this.f30865b--;
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y(int i9, int i10) {
        if (i10 > 0) {
            w();
        }
        java.lang.Object[] objArr = this.f30864a;
        kotlin.collections.AbstractC2701j.i(objArr, objArr, i9, i9 + i10, this.f30865b);
        java.lang.Object[] objArr2 = this.f30864a;
        int i11 = this.f30865b;
        t7.AbstractC3300c.g(objArr2, i11 - i10, i11);
        this.f30865b -= i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int z(int i9, int i10, java.util.Collection collection, boolean z9) {
        int i11 = 0;
        int i12 = 0;
        while (i11 < i10) {
            int i13 = i9 + i11;
            if (collection.contains(this.f30864a[i13]) == z9) {
                java.lang.Object[] objArr = this.f30864a;
                i11++;
                objArr[i12 + i9] = objArr[i13];
                i12++;
            } else {
                i11++;
            }
        }
        int i14 = i10 - i12;
        java.lang.Object[] objArr2 = this.f30864a;
        kotlin.collections.AbstractC2701j.i(objArr2, objArr2, i9 + i12, i10 + i9, this.f30865b);
        java.lang.Object[] objArr3 = this.f30864a;
        int i15 = this.f30865b;
        t7.AbstractC3300c.g(objArr3, i15 - i14, i15);
        if (i14 > 0) {
            w();
        }
        this.f30865b -= i14;
        return i14;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(java.lang.Object obj) {
        r();
        p(this.f30865b, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(java.util.Collection elements) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(elements, "elements");
        r();
        int size = elements.size();
        n(this.f30865b, elements, size);
        return size > 0;
    }

    @Override // kotlin.collections.AbstractC2697f
    public int b() {
        return this.f30865b;
    }

    @Override // kotlin.collections.AbstractC2697f
    public java.lang.Object c(int i9) {
        r();
        kotlin.collections.AbstractC2695d.f27342a.b(i9, this.f30865b);
        return x(i9);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        r();
        y(0, this.f30865b);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(java.lang.Object obj) {
        if (obj != this) {
            return (obj instanceof java.util.List) && s((java.util.List) obj);
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public java.lang.Object get(int i9) {
        kotlin.collections.AbstractC2695d.f27342a.b(i9, this.f30865b);
        return this.f30864a[i9];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int i9;
        i9 = t7.AbstractC3300c.i(this.f30864a, 0, this.f30865b);
        return i9;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(java.lang.Object obj) {
        for (int i9 = 0; i9 < this.f30865b; i9++) {
            if (kotlin.jvm.internal.Intrinsics.a(this.f30864a[i9], obj)) {
                return i9;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return this.f30865b == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public java.util.Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(java.lang.Object obj) {
        for (int i9 = this.f30865b - 1; i9 >= 0; i9--) {
            if (kotlin.jvm.internal.Intrinsics.a(this.f30864a[i9], obj)) {
                return i9;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public java.util.ListIterator listIterator() {
        return listIterator(0);
    }

    public final java.util.List q() {
        r();
        this.f30866c = true;
        return this.f30865b > 0 ? this : f30863e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(java.lang.Object obj) {
        r();
        int indexOf = indexOf(obj);
        if (indexOf >= 0) {
            remove(indexOf);
        }
        return indexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(java.util.Collection elements) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(elements, "elements");
        r();
        return z(0, this.f30865b, elements, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(java.util.Collection elements) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(elements, "elements");
        r();
        return z(0, this.f30865b, elements, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public java.lang.Object set(int i9, java.lang.Object obj) {
        r();
        kotlin.collections.AbstractC2695d.f27342a.b(i9, this.f30865b);
        java.lang.Object[] objArr = this.f30864a;
        java.lang.Object obj2 = objArr[i9];
        objArr[i9] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public java.util.List subList(int i9, int i10) {
        kotlin.collections.AbstractC2695d.f27342a.d(i9, i10, this.f30865b);
        return new t7.C3299b.a(this.f30864a, i9, i10 - i9, null, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public java.lang.Object[] toArray(java.lang.Object[] array) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(array, "array");
        int length = array.length;
        int i9 = this.f30865b;
        if (length >= i9) {
            kotlin.collections.AbstractC2701j.i(this.f30864a, array, 0, 0, i9);
            return kotlin.collections.CollectionsKt.f(this.f30865b, array);
        }
        java.lang.Object[] copyOfRange = java.util.Arrays.copyOfRange(this.f30864a, 0, i9, array.getClass());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(copyOfRange, "copyOfRange(...)");
        return copyOfRange;
    }

    @Override // java.util.AbstractCollection
    public java.lang.String toString() {
        java.lang.String j9;
        j9 = t7.AbstractC3300c.j(this.f30864a, 0, this.f30865b, this);
        return j9;
    }

    public C3299b(int i9) {
        this.f30864a = t7.AbstractC3300c.d(i9);
    }

    @Override // java.util.AbstractList, java.util.List
    public java.util.ListIterator listIterator(int i9) {
        kotlin.collections.AbstractC2695d.f27342a.c(i9, this.f30865b);
        return new t7.C3299b.c(this, i9);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i9, java.lang.Object obj) {
        r();
        kotlin.collections.AbstractC2695d.f27342a.c(i9, this.f30865b);
        p(i9, obj);
    }

    public /* synthetic */ C3299b(int i9, int i10, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 10 : i9);
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i9, java.util.Collection elements) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(elements, "elements");
        r();
        kotlin.collections.AbstractC2695d.f27342a.c(i9, this.f30865b);
        int size = elements.size();
        n(i9, elements, size);
        return size > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public java.lang.Object[] toArray() {
        return kotlin.collections.AbstractC2701j.n(this.f30864a, 0, this.f30865b);
    }
}
