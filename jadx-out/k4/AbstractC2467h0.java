package k4;

/* renamed from: k4.h0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC2467h0 extends k4.AbstractC2412c0 implements j$.util.List, java.util.List, java.util.RandomAccess {

    /* renamed from: b, reason: collision with root package name */
    private static final k4.F0 f27054b = new k4.C2445f0(k4.C2620v0.f27200f, 0);

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f27055c = 0;

    AbstractC2467h0() {
    }

    static k4.AbstractC2467h0 g(java.lang.Object[] objArr, int i9) {
        return i9 == 0 ? k4.C2620v0.f27200f : new k4.C2620v0(objArr, i9);
    }

    public static k4.AbstractC2467h0 h(java.lang.Object obj, java.lang.Object obj2) {
        java.lang.Object[] objArr = {obj, obj2};
        k4.AbstractC2609u0.a(objArr, 2);
        return g(objArr, 2);
    }

    @Override // java.util.List
    public final void add(int i9, java.lang.Object obj) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i9, java.util.Collection collection) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // k4.AbstractC2412c0
    int b(java.lang.Object[] objArr, int i9) {
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            objArr[i9 + i10] = get(i10);
        }
        return i9 + size;
    }

    @Override // k4.AbstractC2412c0, java.util.AbstractCollection, java.util.Collection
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
                if (!k4.AbstractC2554p.a(get(i9), list.get(i9))) {
                    return false;
                }
            }
            return true;
        }
        java.util.Iterator it = iterator();
        java.util.Iterator it2 = list.iterator();
        while (it.hasNext()) {
            if (!it2.hasNext() || !k4.AbstractC2554p.a(it.next(), it2.next())) {
                return false;
            }
        }
        return !it2.hasNext();
    }

    @Override // java.util.List
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public k4.AbstractC2467h0 subList(int i9, int i10) {
        k4.r.d(i9, i10, size());
        int i11 = i10 - i9;
        return i11 == size() ? this : i11 == 0 ? k4.C2620v0.f27200f : new k4.C2456g0(this, i9, i11);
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
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public final k4.F0 listIterator(int i9) {
        k4.r.b(i9, size(), "index");
        return isEmpty() ? f27054b : new k4.C2445f0(this, i9);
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
