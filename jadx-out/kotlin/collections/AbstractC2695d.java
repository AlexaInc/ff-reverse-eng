package kotlin.collections;

/* renamed from: kotlin.collections.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC2695d extends kotlin.collections.AbstractC2693b implements java.util.List, H7.a {

    /* renamed from: a, reason: collision with root package name */
    @org.jetbrains.annotations.NotNull
    public static final kotlin.collections.AbstractC2695d.a f27342a = new kotlin.collections.AbstractC2695d.a(null);

    /* renamed from: kotlin.collections.d$a */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(int i9, int i10, int i11) {
            if (i9 < 0 || i10 > i11) {
                throw new java.lang.IndexOutOfBoundsException("startIndex: " + i9 + ", endIndex: " + i10 + ", size: " + i11);
            }
            if (i9 <= i10) {
                return;
            }
            throw new java.lang.IllegalArgumentException("startIndex: " + i9 + " > endIndex: " + i10);
        }

        public final void b(int i9, int i10) {
            if (i9 < 0 || i9 >= i10) {
                throw new java.lang.IndexOutOfBoundsException("index: " + i9 + ", size: " + i10);
            }
        }

        public final void c(int i9, int i10) {
            if (i9 < 0 || i9 > i10) {
                throw new java.lang.IndexOutOfBoundsException("index: " + i9 + ", size: " + i10);
            }
        }

        public final void d(int i9, int i10, int i11) {
            if (i9 < 0 || i10 > i11) {
                throw new java.lang.IndexOutOfBoundsException("fromIndex: " + i9 + ", toIndex: " + i10 + ", size: " + i11);
            }
            if (i9 <= i10) {
                return;
            }
            throw new java.lang.IllegalArgumentException("fromIndex: " + i9 + " > toIndex: " + i10);
        }

        public final int e(int i9, int i10) {
            int i11 = i9 + (i9 >> 1);
            if (i11 - i10 < 0) {
                i11 = i10;
            }
            if (i11 - 2147483639 <= 0) {
                return i11;
            }
            if (i10 > 2147483639) {
                return com.google.protobuf.Reader.READ_DONE;
            }
            return 2147483639;
        }

        public final boolean f(java.util.Collection c9, java.util.Collection other) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(c9, "c");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(other, "other");
            if (c9.size() != other.size()) {
                return false;
            }
            java.util.Iterator it = other.iterator();
            java.util.Iterator it2 = c9.iterator();
            while (it2.hasNext()) {
                if (!kotlin.jvm.internal.Intrinsics.a(it2.next(), it.next())) {
                    return false;
                }
            }
            return true;
        }

        public final int g(java.util.Collection c9) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(c9, "c");
            java.util.Iterator it = c9.iterator();
            int i9 = 1;
            while (it.hasNext()) {
                java.lang.Object next = it.next();
                i9 = (i9 * 31) + (next != null ? next.hashCode() : 0);
            }
            return i9;
        }

        private a() {
        }
    }

    /* renamed from: kotlin.collections.d$b */
    private class b implements java.util.Iterator, H7.a {

        /* renamed from: a, reason: collision with root package name */
        private int f27343a;

        public b() {
        }

        protected final int a() {
            return this.f27343a;
        }

        protected final void b(int i9) {
            this.f27343a = i9;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f27343a < kotlin.collections.AbstractC2695d.this.size();
        }

        @Override // java.util.Iterator
        public java.lang.Object next() {
            if (!hasNext()) {
                throw new java.util.NoSuchElementException();
            }
            kotlin.collections.AbstractC2695d abstractC2695d = kotlin.collections.AbstractC2695d.this;
            int i9 = this.f27343a;
            this.f27343a = i9 + 1;
            return abstractC2695d.get(i9);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new java.lang.UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* renamed from: kotlin.collections.d$c */
    private class c extends kotlin.collections.AbstractC2695d.b implements java.util.ListIterator, H7.a {
        public c(int i9) {
            super();
            kotlin.collections.AbstractC2695d.f27342a.c(i9, kotlin.collections.AbstractC2695d.this.size());
            b(i9);
        }

        @Override // java.util.ListIterator
        public void add(java.lang.Object obj) {
            throw new java.lang.UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return a() > 0;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return a();
        }

        @Override // java.util.ListIterator
        public java.lang.Object previous() {
            if (!hasPrevious()) {
                throw new java.util.NoSuchElementException();
            }
            kotlin.collections.AbstractC2695d abstractC2695d = kotlin.collections.AbstractC2695d.this;
            b(a() - 1);
            return abstractC2695d.get(a());
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return a() - 1;
        }

        @Override // java.util.ListIterator
        public void set(java.lang.Object obj) {
            throw new java.lang.UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* renamed from: kotlin.collections.d$d, reason: collision with other inner class name */
    private static final class C0342d extends kotlin.collections.AbstractC2695d implements java.util.RandomAccess {

        /* renamed from: b, reason: collision with root package name */
        private final kotlin.collections.AbstractC2695d f27346b;

        /* renamed from: c, reason: collision with root package name */
        private final int f27347c;

        /* renamed from: d, reason: collision with root package name */
        private int f27348d;

        public C0342d(kotlin.collections.AbstractC2695d list, int i9, int i10) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "list");
            this.f27346b = list;
            this.f27347c = i9;
            kotlin.collections.AbstractC2695d.f27342a.d(i9, i10, list.size());
            this.f27348d = i10 - i9;
        }

        @Override // kotlin.collections.AbstractC2693b
        public int c() {
            return this.f27348d;
        }

        @Override // kotlin.collections.AbstractC2695d, java.util.List
        public java.lang.Object get(int i9) {
            kotlin.collections.AbstractC2695d.f27342a.b(i9, this.f27348d);
            return this.f27346b.get(this.f27347c + i9);
        }
    }

    protected AbstractC2695d() {
    }

    @Override // java.util.List
    public void add(int i9, java.lang.Object obj) {
        throw new java.lang.UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public boolean addAll(int i9, java.util.Collection collection) {
        throw new java.lang.UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof java.util.List) {
            return f27342a.f(this, (java.util.Collection) obj);
        }
        return false;
    }

    @Override // java.util.List
    public abstract java.lang.Object get(int i9);

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        return f27342a.g(this);
    }

    @Override // java.util.List
    public int indexOf(java.lang.Object obj) {
        java.util.Iterator it = iterator();
        int i9 = 0;
        while (it.hasNext()) {
            if (kotlin.jvm.internal.Intrinsics.a(it.next(), obj)) {
                return i9;
            }
            i9++;
        }
        return -1;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.List
    public java.util.Iterator iterator() {
        return new kotlin.collections.AbstractC2695d.b();
    }

    @Override // java.util.List
    public int lastIndexOf(java.lang.Object obj) {
        java.util.ListIterator listIterator = listIterator(size());
        while (listIterator.hasPrevious()) {
            if (kotlin.jvm.internal.Intrinsics.a(listIterator.previous(), obj)) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    @Override // java.util.List
    public java.util.ListIterator listIterator() {
        return new kotlin.collections.AbstractC2695d.c(0);
    }

    @Override // java.util.List
    public java.lang.Object remove(int i9) {
        throw new java.lang.UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public java.lang.Object set(int i9, java.lang.Object obj) {
        throw new java.lang.UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public java.util.List subList(int i9, int i10) {
        return new kotlin.collections.AbstractC2695d.C0342d(this, i9, i10);
    }

    @Override // java.util.List
    public java.util.ListIterator listIterator(int i9) {
        return new kotlin.collections.AbstractC2695d.c(i9);
    }
}
