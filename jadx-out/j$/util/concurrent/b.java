package j$.util.concurrent;

/* loaded from: /home/user/ff_apk/classes2.dex */
public abstract class b implements java.util.Collection, java.io.Serializable {
    private static final long serialVersionUID = 7249069246763182397L;

    /* renamed from: a, reason: collision with root package name */
    public final j$.util.concurrent.ConcurrentHashMap f25357a;

    @Override // java.util.Collection
    public abstract boolean contains(java.lang.Object obj);

    @Override // java.util.Collection, java.lang.Iterable
    public abstract java.util.Iterator iterator();

    @Override // java.util.Collection
    public abstract boolean remove(java.lang.Object obj);

    public b(j$.util.concurrent.ConcurrentHashMap concurrentHashMap) {
        this.f25357a = concurrentHashMap;
    }

    @Override // java.util.Collection
    public final void clear() {
        this.f25357a.clear();
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f25357a.size();
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f25357a.isEmpty();
    }

    @Override // java.util.Collection
    public final java.lang.Object[] toArray() {
        long j9 = this.f25357a.j();
        if (j9 < 0) {
            j9 = 0;
        }
        if (j9 > 2147483639) {
            throw new java.lang.OutOfMemoryError("Required array size too large");
        }
        int i9 = (int) j9;
        java.lang.Object[] objArr = new java.lang.Object[i9];
        java.util.Iterator it = iterator();
        int i10 = 0;
        while (it.hasNext()) {
            java.lang.Object next = it.next();
            if (i10 == i9) {
                if (i9 >= 2147483639) {
                    throw new java.lang.OutOfMemoryError("Required array size too large");
                }
                int i11 = i9 < 1073741819 ? (i9 >>> 1) + 1 + i9 : 2147483639;
                objArr = java.util.Arrays.copyOf(objArr, i11);
                i9 = i11;
            }
            objArr[i10] = next;
            i10++;
        }
        return i10 == i9 ? objArr : java.util.Arrays.copyOf(objArr, i10);
    }

    @Override // java.util.Collection
    public final java.lang.Object[] toArray(java.lang.Object[] objArr) {
        long j9 = this.f25357a.j();
        if (j9 < 0) {
            j9 = 0;
        }
        if (j9 > 2147483639) {
            throw new java.lang.OutOfMemoryError("Required array size too large");
        }
        int i9 = (int) j9;
        java.lang.Object[] objArr2 = objArr.length >= i9 ? objArr : (java.lang.Object[]) java.lang.reflect.Array.newInstance(objArr.getClass().getComponentType(), i9);
        int length = objArr2.length;
        java.util.Iterator it = iterator();
        int i10 = 0;
        while (it.hasNext()) {
            java.lang.Object next = it.next();
            if (i10 == length) {
                if (length >= 2147483639) {
                    throw new java.lang.OutOfMemoryError("Required array size too large");
                }
                int i11 = length < 1073741819 ? (length >>> 1) + 1 + length : 2147483639;
                objArr2 = java.util.Arrays.copyOf(objArr2, i11);
                length = i11;
            }
            objArr2[i10] = next;
            i10++;
        }
        if (objArr != objArr2 || i10 >= length) {
            return i10 == length ? objArr2 : java.util.Arrays.copyOf(objArr2, i10);
        }
        objArr2[i10] = null;
        return objArr2;
    }

    public final java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder("[");
        java.util.Iterator it = iterator();
        if (it.hasNext()) {
            while (true) {
                java.lang.Object next = it.next();
                if (next == this) {
                    next = "(this Collection)";
                }
                sb.append(next);
                if (!it.hasNext()) {
                    break;
                }
                sb.append(", ");
            }
        }
        sb.append(']');
        return sb.toString();
    }

    @Override // java.util.Collection
    public final boolean containsAll(java.util.Collection collection) {
        if (collection == this) {
            return true;
        }
        for (java.lang.Object obj : collection) {
            if (obj == null || !contains(obj)) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public boolean removeAll(java.util.Collection collection) {
        collection.getClass();
        j$.util.concurrent.l[] lVarArr = this.f25357a.f25342a;
        boolean z9 = false;
        if (lVarArr == null) {
            return false;
        }
        if ((collection instanceof java.util.Set) && collection.size() > lVarArr.length) {
            java.util.Iterator it = iterator();
            while (it.hasNext()) {
                if (collection.contains(it.next())) {
                    it.remove();
                    z9 = true;
                }
            }
            return z9;
        }
        java.util.Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            z9 |= remove(it2.next());
        }
        return z9;
    }

    @Override // java.util.Collection
    public final boolean retainAll(java.util.Collection collection) {
        collection.getClass();
        java.util.Iterator it = iterator();
        boolean z9 = false;
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                it.remove();
                z9 = true;
            }
        }
        return z9;
    }
}
