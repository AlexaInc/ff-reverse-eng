package g4;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class q extends g4.n implements java.util.List, java.util.RandomAccess {

    /* renamed from: b, reason: collision with root package name */
    private static final g4.x f24166b = new g4.o(g4.t.f24171f, 0);

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f24167c = 0;

    q() {
    }

    static g4.q g(java.lang.Object[] objArr, int i9) {
        return i9 == 0 ? g4.t.f24171f : new g4.t(objArr, i9);
    }

    @Override // java.util.List
    public final void add(int i9, java.lang.Object obj) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i9, java.util.Collection collection) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // g4.n
    int b(java.lang.Object[] objArr, int i9) {
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            objArr[i10] = get(i10);
        }
        return size;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(java.lang.Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof java.util.List)) {
            return false;
        }
        java.util.List list = (java.util.List) obj;
        int size = size();
        if (size != list.size()) {
            return false;
        }
        if (list instanceof java.util.RandomAccess) {
            for (int i9 = 0; i9 < size; i9++) {
                if (!g4.AbstractC2000i.a(get(i9), list.get(i9))) {
                    return false;
                }
            }
            return true;
        }
        java.util.Iterator it = iterator();
        java.util.Iterator it2 = list.iterator();
        while (it.hasNext()) {
            if (!it2.hasNext() || !g4.AbstractC2000i.a(it.next(), it2.next())) {
                return false;
            }
        }
        return !it2.hasNext();
    }

    @Override // java.util.List
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public g4.q subList(int i9, int i10) {
        g4.j.e(i9, i10, size());
        int i11 = i10 - i9;
        return i11 == size() ? this : i11 == 0 ? g4.t.f24171f : new g4.p(this, i9, i11);
    }

    @Override // java.util.List
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public final g4.x listIterator(int i9) {
        g4.j.b(i9, size(), "index");
        return isEmpty() ? f24166b : new g4.o(this, i9);
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int i9 = 1;
        for (int i10 = 0; i10 < size; i10++) {
            i9 = (i9 * 31) + get(i10).hashCode();
        }
        return i9;
    }

    @Override // java.util.List
    public final int indexOf(java.lang.Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i9 = 0; i9 < size; i9++) {
            if (obj.equals(get(i9))) {
                return i9;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final /* synthetic */ java.util.Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(java.lang.Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final /* synthetic */ java.util.ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final java.lang.Object remove(int i9) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.List
    public final java.lang.Object set(int i9, java.lang.Object obj) {
        throw new java.lang.UnsupportedOperationException();
    }
}
