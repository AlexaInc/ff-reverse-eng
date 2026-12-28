package k4;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class D extends java.util.AbstractCollection {

    /* renamed from: a, reason: collision with root package name */
    final java.lang.Object f26238a;

    /* renamed from: b, reason: collision with root package name */
    java.util.Collection f26239b;

    /* renamed from: c, reason: collision with root package name */
    final k4.D f26240c;

    /* renamed from: d, reason: collision with root package name */
    final java.util.Collection f26241d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ k4.G f26242e;

    D(k4.G g9, java.lang.Object obj, java.util.Collection collection, k4.D d9) {
        this.f26242e = g9;
        this.f26238a = obj;
        this.f26239b = collection;
        this.f26240c = d9;
        this.f26241d = d9 == null ? null : d9.f26239b;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(java.lang.Object obj) {
        int i9;
        zzb();
        boolean isEmpty = this.f26239b.isEmpty();
        boolean add = this.f26239b.add(obj);
        if (add) {
            k4.G g9 = this.f26242e;
            i9 = g9.f26391d;
            g9.f26391d = i9 + 1;
            if (isEmpty) {
                b();
                return true;
            }
        }
        return add;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(java.util.Collection collection) {
        int i9;
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean addAll = this.f26239b.addAll(collection);
        if (!addAll) {
            return addAll;
        }
        int size2 = this.f26239b.size();
        k4.G g9 = this.f26242e;
        i9 = g9.f26391d;
        g9.f26391d = i9 + (size2 - size);
        if (size != 0) {
            return addAll;
        }
        b();
        return true;
    }

    final void b() {
        java.util.Map map;
        k4.D d9 = this.f26240c;
        if (d9 != null) {
            d9.b();
            return;
        }
        k4.G g9 = this.f26242e;
        java.lang.Object obj = this.f26238a;
        map = g9.f26390c;
        map.put(obj, this.f26239b);
    }

    final void c() {
        java.util.Map map;
        k4.D d9 = this.f26240c;
        if (d9 != null) {
            d9.c();
        } else if (this.f26239b.isEmpty()) {
            k4.G g9 = this.f26242e;
            java.lang.Object obj = this.f26238a;
            map = g9.f26390c;
            map.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        int i9;
        int size = size();
        if (size == 0) {
            return;
        }
        this.f26239b.clear();
        k4.G g9 = this.f26242e;
        i9 = g9.f26391d;
        g9.f26391d = i9 - size;
        c();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(java.lang.Object obj) {
        zzb();
        return this.f26239b.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean containsAll(java.util.Collection collection) {
        zzb();
        return this.f26239b.containsAll(collection);
    }

    @Override // java.util.Collection
    public final boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        zzb();
        return this.f26239b.equals(obj);
    }

    @Override // java.util.Collection
    public final int hashCode() {
        zzb();
        return this.f26239b.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final java.util.Iterator iterator() {
        zzb();
        return new k4.C(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(java.lang.Object obj) {
        int i9;
        zzb();
        boolean remove = this.f26239b.remove(obj);
        if (remove) {
            k4.G g9 = this.f26242e;
            i9 = g9.f26391d;
            g9.f26391d = i9 - 1;
            c();
        }
        return remove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(java.util.Collection collection) {
        int i9;
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean removeAll = this.f26239b.removeAll(collection);
        if (removeAll) {
            int size2 = this.f26239b.size();
            k4.G g9 = this.f26242e;
            int i10 = size2 - size;
            i9 = g9.f26391d;
            g9.f26391d = i9 + i10;
            c();
        }
        return removeAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(java.util.Collection collection) {
        int i9;
        collection.getClass();
        int size = size();
        boolean retainAll = this.f26239b.retainAll(collection);
        if (retainAll) {
            int size2 = this.f26239b.size();
            k4.G g9 = this.f26242e;
            int i10 = size2 - size;
            i9 = g9.f26391d;
            g9.f26391d = i9 + i10;
            c();
        }
        return retainAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        zzb();
        return this.f26239b.size();
    }

    @Override // java.util.AbstractCollection
    public final java.lang.String toString() {
        zzb();
        return this.f26239b.toString();
    }

    final void zzb() {
        java.util.Map map;
        k4.D d9 = this.f26240c;
        if (d9 != null) {
            d9.zzb();
            k4.D d10 = this.f26240c;
            if (d10.f26239b != this.f26241d) {
                throw new java.util.ConcurrentModificationException();
            }
            return;
        }
        if (this.f26239b.isEmpty()) {
            k4.G g9 = this.f26242e;
            java.lang.Object obj = this.f26238a;
            map = g9.f26390c;
            java.util.Collection collection = (java.util.Collection) map.get(obj);
            if (collection != null) {
                this.f26239b = collection;
            }
        }
    }
}
