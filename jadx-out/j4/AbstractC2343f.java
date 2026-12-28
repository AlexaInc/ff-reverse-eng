package j4;

/* renamed from: j4.f, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC2343f extends j4.AbstractC2340c implements j$.util.List, java.util.List, java.util.RandomAccess {

    /* renamed from: b, reason: collision with root package name */
    private static final j4.AbstractC2356t f26038b = new j4.C2341d(j4.C2349l.f26050f, 0);

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f26039c = 0;

    AbstractC2343f() {
    }

    static j4.AbstractC2343f g(java.lang.Object[] objArr, int i9) {
        return i9 == 0 ? j4.C2349l.f26050f : new j4.C2349l(objArr, i9);
    }

    public static j4.AbstractC2343f h(java.lang.Object obj) {
        java.lang.Object[] objArr = {obj};
        j4.AbstractC2348k.a(objArr, 1);
        return g(objArr, 1);
    }

    public static j4.AbstractC2343f j(java.lang.Object obj, java.lang.Object obj2, java.lang.Object obj3, java.lang.Object obj4, java.lang.Object obj5, java.lang.Object obj6, java.lang.Object obj7, java.lang.Object obj8, java.lang.Object obj9) {
        java.lang.Object[] objArr = {obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9};
        j4.AbstractC2348k.a(objArr, 9);
        return g(objArr, 9);
    }

    @Override // java.util.List
    public final void add(int i9, java.lang.Object obj) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i9, java.util.Collection collection) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // j4.AbstractC2340c
    int b(java.lang.Object[] objArr, int i9) {
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            objArr[i10] = get(i10);
        }
        return size;
    }

    @Override // j4.AbstractC2340c, java.util.AbstractCollection, java.util.Collection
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
                if (!j4.AbstractC2330C.a(get(i9), list.get(i9))) {
                    return false;
                }
            }
            return true;
        }
        java.util.Iterator it = iterator();
        java.util.Iterator it2 = list.iterator();
        while (it.hasNext()) {
            if (!it2.hasNext() || !j4.AbstractC2330C.a(it.next(), it2.next())) {
                return false;
            }
        }
        return !it2.hasNext();
    }

    @Override // java.util.List
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public j4.AbstractC2343f subList(int i9, int i10) {
        j4.U.c(i9, i10, size());
        int i11 = i10 - i9;
        return i11 == size() ? this : i11 == 0 ? j4.C2349l.f26050f : new j4.C2342e(this, i9, i11);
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
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public final j4.AbstractC2356t listIterator(int i9) {
        j4.U.b(i9, size(), "index");
        return isEmpty() ? f26038b : new j4.C2341d(this, i9);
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

    @Override // j$.util.List, java.util.List
    public /* synthetic */ void replaceAll(java.util.function.UnaryOperator unaryOperator) {
        j$.util.List.CC.$default$replaceAll(this, unaryOperator);
    }

    @Override // java.util.List
    public final java.lang.Object set(int i9, java.lang.Object obj) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // j$.util.List, java.util.List
    public /* synthetic */ void sort(java.util.Comparator comparator) {
        j$.util.List.CC.$default$sort(this, comparator);
    }
}
