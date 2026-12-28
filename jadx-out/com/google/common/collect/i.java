package com.google.common.collect;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class i extends com.google.common.collect.h implements java.util.List, java.util.RandomAccess {

    /* renamed from: b, reason: collision with root package name */
    private static final com.google.common.collect.A f21382b = new com.google.common.collect.i.b(com.google.common.collect.t.f21409e, 0);

    public static final class a extends com.google.common.collect.h.a {
        public a() {
            this(4);
        }

        public com.google.common.collect.i.a e(java.lang.Object... objArr) {
            super.b(objArr);
            return this;
        }

        public com.google.common.collect.i f() {
            this.f21381c = true;
            return com.google.common.collect.i.h(this.f21379a, this.f21380b);
        }

        a(int i9) {
            super(i9);
        }
    }

    static class b extends com.google.common.collect.AbstractC1810a {

        /* renamed from: c, reason: collision with root package name */
        private final com.google.common.collect.i f21383c;

        b(com.google.common.collect.i iVar, int i9) {
            super(iVar.size(), i9);
            this.f21383c = iVar;
        }

        @Override // com.google.common.collect.AbstractC1810a
        protected java.lang.Object a(int i9) {
            return this.f21383c.get(i9);
        }
    }

    static class c implements java.io.Serializable {
        private static final long serialVersionUID = 0;

        /* renamed from: a, reason: collision with root package name */
        final java.lang.Object[] f21384a;

        c(java.lang.Object[] objArr) {
            this.f21384a = objArr;
        }

        java.lang.Object readResolve() {
            return com.google.common.collect.i.k(this.f21384a);
        }
    }

    class d extends com.google.common.collect.i {

        /* renamed from: c, reason: collision with root package name */
        final transient int f21385c;

        /* renamed from: d, reason: collision with root package name */
        final transient int f21386d;

        d(int i9, int i10) {
            this.f21385c = i9;
            this.f21386d = i10;
        }

        @Override // com.google.common.collect.h
        java.lang.Object[] c() {
            return com.google.common.collect.i.this.c();
        }

        @Override // com.google.common.collect.h
        int d() {
            return com.google.common.collect.i.this.e() + this.f21385c + this.f21386d;
        }

        @Override // com.google.common.collect.h
        int e() {
            return com.google.common.collect.i.this.e() + this.f21385c;
        }

        @Override // java.util.List
        public java.lang.Object get(int i9) {
            X4.h.f(i9, this.f21386d);
            return com.google.common.collect.i.this.get(i9 + this.f21385c);
        }

        @Override // com.google.common.collect.i, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public /* bridge */ /* synthetic */ java.util.Iterator iterator() {
            return super.iterator();
        }

        @Override // com.google.common.collect.i, java.util.List
        public /* bridge */ /* synthetic */ java.util.ListIterator listIterator() {
            return super.listIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f21386d;
        }

        @Override // com.google.common.collect.i, java.util.List
        /* renamed from: t, reason: merged with bridge method [inline-methods] */
        public com.google.common.collect.i subList(int i9, int i10) {
            X4.h.l(i9, i10, this.f21386d);
            com.google.common.collect.i iVar = com.google.common.collect.i.this;
            int i11 = this.f21385c;
            return iVar.subList(i9 + i11, i10 + i11);
        }

        @Override // com.google.common.collect.i, java.util.List
        public /* bridge */ /* synthetic */ java.util.ListIterator listIterator(int i9) {
            return super.listIterator(i9);
        }
    }

    i() {
    }

    static com.google.common.collect.i g(java.lang.Object[] objArr) {
        return h(objArr, objArr.length);
    }

    static com.google.common.collect.i h(java.lang.Object[] objArr, int i9) {
        return i9 == 0 ? n() : new com.google.common.collect.t(objArr, i9);
    }

    private static com.google.common.collect.i j(java.lang.Object... objArr) {
        return g(com.google.common.collect.q.b(objArr));
    }

    public static com.google.common.collect.i k(java.lang.Object[] objArr) {
        return objArr.length == 0 ? n() : j((java.lang.Object[]) objArr.clone());
    }

    public static com.google.common.collect.i n() {
        return com.google.common.collect.t.f21409e;
    }

    public static com.google.common.collect.i p(java.lang.Object obj, java.lang.Object obj2) {
        return j(obj, obj2);
    }

    public static com.google.common.collect.i q(java.lang.Object obj, java.lang.Object obj2, java.lang.Object obj3) {
        return j(obj, obj2, obj3);
    }

    public static com.google.common.collect.i r(java.lang.Object obj, java.lang.Object obj2, java.lang.Object obj3, java.lang.Object obj4, java.lang.Object obj5, java.lang.Object obj6, java.lang.Object obj7) {
        return j(obj, obj2, obj3, obj4, obj5, obj6, obj7);
    }

    private void readObject(java.io.ObjectInputStream objectInputStream) throws java.io.InvalidObjectException {
        throw new java.io.InvalidObjectException("Use SerializedForm");
    }

    public static com.google.common.collect.i s(java.lang.Object obj, java.lang.Object obj2, java.lang.Object obj3, java.lang.Object obj4, java.lang.Object obj5, java.lang.Object obj6, java.lang.Object obj7, java.lang.Object obj8, java.lang.Object obj9, java.lang.Object obj10, java.lang.Object obj11, java.lang.Object obj12, java.lang.Object... objArr) {
        X4.h.e(objArr.length <= 2147483635, "the total number of elements must fit in an int");
        java.lang.Object[] objArr2 = new java.lang.Object[objArr.length + 12];
        objArr2[0] = obj;
        objArr2[1] = obj2;
        objArr2[2] = obj3;
        objArr2[3] = obj4;
        objArr2[4] = obj5;
        objArr2[5] = obj6;
        objArr2[6] = obj7;
        objArr2[7] = obj8;
        objArr2[8] = obj9;
        objArr2[9] = obj10;
        objArr2[10] = obj11;
        objArr2[11] = obj12;
        java.lang.System.arraycopy(objArr, 0, objArr2, 12, objArr.length);
        return j(objArr2);
    }

    @Override // java.util.List
    public final void add(int i9, java.lang.Object obj) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i9, java.util.Collection collection) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // com.google.common.collect.h
    int b(java.lang.Object[] objArr, int i9) {
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            objArr[i9 + i10] = get(i10);
        }
        return i9 + size;
    }

    @Override // com.google.common.collect.h, java.util.AbstractCollection, java.util.Collection
    public boolean contains(java.lang.Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(java.lang.Object obj) {
        return com.google.common.collect.m.a(this, obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public com.google.common.collect.z iterator() {
        return listIterator();
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        int size = size();
        int i9 = 1;
        for (int i10 = 0; i10 < size; i10++) {
            i9 = ~(~((i9 * 31) + get(i10).hashCode()));
        }
        return i9;
    }

    @Override // java.util.List
    public int indexOf(java.lang.Object obj) {
        if (obj == null) {
            return -1;
        }
        return com.google.common.collect.m.b(this, obj);
    }

    @Override // java.util.List
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public com.google.common.collect.A listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public int lastIndexOf(java.lang.Object obj) {
        if (obj == null) {
            return -1;
        }
        return com.google.common.collect.m.d(this, obj);
    }

    @Override // java.util.List
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public com.google.common.collect.A listIterator(int i9) {
        X4.h.j(i9, size());
        return isEmpty() ? f21382b : new com.google.common.collect.i.b(this, i9);
    }

    @Override // java.util.List
    public final java.lang.Object remove(int i9) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.List
    public final java.lang.Object set(int i9, java.lang.Object obj) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.List
    /* renamed from: t */
    public com.google.common.collect.i subList(int i9, int i10) {
        X4.h.l(i9, i10, size());
        int i11 = i10 - i9;
        return i11 == size() ? this : i11 == 0 ? n() : u(i9, i10);
    }

    com.google.common.collect.i u(int i9, int i10) {
        return new com.google.common.collect.i.d(i9, i10 - i9);
    }

    @Override // com.google.common.collect.h
    java.lang.Object writeReplace() {
        return new com.google.common.collect.i.c(toArray());
    }
}
