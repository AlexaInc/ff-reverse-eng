package k4;

/* renamed from: k4.A, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C2387A extends k4.AbstractC2555p0 {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ k4.G f26212b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C2387A(k4.G g9, java.util.Map map) {
        super(map);
        this.f26212b = g9;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        k4.AbstractC2511l0.a(iterator());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(java.util.Collection collection) {
        return this.f27123a.keySet().containsAll(collection);
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public final boolean equals(java.lang.Object obj) {
        return this == obj || this.f27123a.keySet().equals(obj);
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f27123a.keySet().hashCode();
    }

    @Override // k4.AbstractC2555p0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final java.util.Iterator iterator() {
        return new k4.C2663z(this, this.f27123a.entrySet().iterator());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(java.lang.Object obj) {
        int i9;
        java.util.Collection collection = (java.util.Collection) this.f27123a.remove(obj);
        if (collection == null) {
            return false;
        }
        int size = collection.size();
        collection.clear();
        k4.G g9 = this.f26212b;
        i9 = g9.f26391d;
        g9.f26391d = i9 - size;
        return size > 0;
    }
}
