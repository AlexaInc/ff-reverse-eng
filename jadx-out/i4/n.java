package i4;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class n extends i4.k implements java.util.List, java.util.RandomAccess {

    /* renamed from: b, reason: collision with root package name */
    private static final i4.q f24903b = new i4.l(i4.o.f24904e, 0);

    n() {
    }

    public static i4.n j() {
        return i4.o.f24904e;
    }

    public static i4.n k(java.util.Collection collection) {
        if (collection instanceof i4.k) {
            i4.n e9 = ((i4.k) collection).e();
            if (!e9.f()) {
                return e9;
            }
            java.lang.Object[] array = e9.toArray();
            return l(array, array.length);
        }
        java.lang.Object[] array2 = collection.toArray();
        int length = array2.length;
        for (int i9 = 0; i9 < length; i9++) {
            if (array2[i9] == null) {
                java.lang.StringBuilder sb = new java.lang.StringBuilder(20);
                sb.append("at index ");
                sb.append(i9);
                throw new java.lang.NullPointerException(sb.toString());
            }
        }
        return l(array2, length);
    }

    static i4.n l(java.lang.Object[] objArr, int i9) {
        return i9 == 0 ? i4.o.f24904e : new i4.o(objArr, i9);
    }

    @Override // java.util.List
    public final void add(int i9, java.lang.Object obj) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i9, java.util.Collection collection) {
        throw new java.lang.UnsupportedOperationException();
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
                if (!i4.g.a(get(i9), list.get(i9))) {
                    return false;
                }
            }
            return true;
        }
        java.util.Iterator it = iterator();
        java.util.Iterator it2 = list.iterator();
        while (it.hasNext()) {
            if (!it2.hasNext() || !i4.g.a(it.next(), it2.next())) {
                return false;
            }
        }
        return !it2.hasNext();
    }

    @Override // i4.k
    int g(java.lang.Object[] objArr, int i9) {
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            objArr[i10] = get(i10);
        }
        return size;
    }

    @Override // java.util.List
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public i4.n subList(int i9, int i10) {
        i4.h.c(i9, i10, size());
        int i11 = i10 - i9;
        return i11 == size() ? this : i11 == 0 ? i4.o.f24904e : new i4.m(this, i9, i11);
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
    public final /* bridge */ /* synthetic */ java.util.Iterator iterator() {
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
    public final /* bridge */ /* synthetic */ java.util.ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final i4.q listIterator(int i9) {
        i4.h.b(i9, size(), "index");
        return isEmpty() ? f24903b : new i4.l(this, i9);
    }

    @Override // java.util.List
    public final java.lang.Object remove(int i9) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.List
    public final java.lang.Object set(int i9, java.lang.Object obj) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // i4.k
    public final i4.n e() {
        return this;
    }
}
