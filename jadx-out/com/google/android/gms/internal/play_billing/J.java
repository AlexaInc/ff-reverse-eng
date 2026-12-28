package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class J extends com.google.android.gms.internal.play_billing.G implements j$.util.List, java.util.List, java.util.RandomAccess {

    /* renamed from: b, reason: collision with root package name */
    private static final com.google.android.gms.internal.play_billing.AbstractC1487a0 f18304b = new com.google.android.gms.internal.play_billing.H(com.google.android.gms.internal.play_billing.S.f18488f, 0);

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f18305c = 0;

    J() {
    }

    static com.google.android.gms.internal.play_billing.J j(java.lang.Object[] objArr, int i9) {
        return i9 == 0 ? com.google.android.gms.internal.play_billing.S.f18488f : new com.google.android.gms.internal.play_billing.S(objArr, i9);
    }

    public static com.google.android.gms.internal.play_billing.J k(java.util.Collection collection) {
        if (!(collection instanceof com.google.android.gms.internal.play_billing.G)) {
            java.lang.Object[] array = collection.toArray();
            int length = array.length;
            com.google.android.gms.internal.play_billing.P.a(array, length);
            return j(array, length);
        }
        com.google.android.gms.internal.play_billing.J e9 = ((com.google.android.gms.internal.play_billing.G) collection).e();
        if (!e9.f()) {
            return e9;
        }
        java.lang.Object[] array2 = e9.toArray();
        return j(array2, array2.length);
    }

    public static com.google.android.gms.internal.play_billing.J l() {
        return com.google.android.gms.internal.play_billing.S.f18488f;
    }

    public static com.google.android.gms.internal.play_billing.J m(java.lang.Object obj) {
        java.lang.Object[] objArr = {"inapp"};
        com.google.android.gms.internal.play_billing.P.a(objArr, 1);
        return j(objArr, 1);
    }

    public static com.google.android.gms.internal.play_billing.J n(java.lang.Object obj, java.lang.Object obj2) {
        java.lang.Object[] objArr = {"subs", "inapp"};
        com.google.android.gms.internal.play_billing.P.a(objArr, 2);
        return j(objArr, 2);
    }

    @Override // java.util.List
    public final void add(int i9, java.lang.Object obj) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i9, java.util.Collection collection) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.play_billing.G
    int b(java.lang.Object[] objArr, int i9) {
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            objArr[i10] = get(i10);
        }
        return size;
    }

    @Override // com.google.android.gms.internal.play_billing.G, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(java.lang.Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // com.google.android.gms.internal.play_billing.G
    public final com.google.android.gms.internal.play_billing.J e() {
        return this;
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
                if (!com.google.android.gms.internal.play_billing.AbstractC1586v.a(get(i9), list.get(i9))) {
                    return false;
                }
            }
            return true;
        }
        java.util.Iterator it = iterator();
        java.util.Iterator it2 = list.iterator();
        while (it.hasNext()) {
            if (!it2.hasNext() || !com.google.android.gms.internal.play_billing.AbstractC1586v.a(it.next(), it2.next())) {
                return false;
            }
        }
        return !it2.hasNext();
    }

    @Override // java.util.List
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public com.google.android.gms.internal.play_billing.J subList(int i9, int i10) {
        com.google.android.gms.internal.play_billing.AbstractC1590w.d(i9, i10, size());
        int i11 = i10 - i9;
        return i11 == size() ? this : i11 == 0 ? com.google.android.gms.internal.play_billing.S.f18488f : new com.google.android.gms.internal.play_billing.I(this, i9, i11);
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
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public final com.google.android.gms.internal.play_billing.AbstractC1487a0 listIterator(int i9) {
        com.google.android.gms.internal.play_billing.AbstractC1590w.b(i9, size(), "index");
        return isEmpty() ? f18304b : new com.google.android.gms.internal.play_billing.H(this, i9);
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
