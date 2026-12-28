package k4;

/* loaded from: /home/user/ff_apk/classes.dex */
final class U extends java.util.AbstractSet {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ k4.X f26884a;

    U(k4.X x9) {
        this.f26884a = x9;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f26884a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(java.lang.Object obj) {
        return this.f26884a.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final java.util.Iterator iterator() {
        k4.X x9 = this.f26884a;
        java.util.Map q9 = x9.q();
        return q9 != null ? q9.keySet().iterator() : new k4.M(x9);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(java.lang.Object obj) {
        java.lang.Object D9;
        java.lang.Object obj2;
        java.util.Map q9 = this.f26884a.q();
        if (q9 != null) {
            return q9.keySet().remove(obj);
        }
        D9 = this.f26884a.D(obj);
        obj2 = k4.X.f26911j;
        return D9 != obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f26884a.size();
    }
}
