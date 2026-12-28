package k4;

/* loaded from: /home/user/ff_apk/classes.dex */
class C implements java.util.Iterator {

    /* renamed from: a, reason: collision with root package name */
    final java.util.Iterator f26230a;

    /* renamed from: b, reason: collision with root package name */
    final java.util.Collection f26231b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ k4.D f26232c;

    C(k4.D d9, java.util.Iterator it) {
        this.f26232c = d9;
        this.f26231b = d9.f26239b;
        this.f26230a = it;
    }

    final void a() {
        this.f26232c.zzb();
        if (this.f26232c.f26239b != this.f26231b) {
            throw new java.util.ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        a();
        return this.f26230a.hasNext();
    }

    @Override // java.util.Iterator
    public final java.lang.Object next() {
        a();
        return this.f26230a.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i9;
        this.f26230a.remove();
        k4.G g9 = this.f26232c.f26242e;
        i9 = g9.f26391d;
        g9.f26391d = i9 - 1;
        this.f26232c.c();
    }

    C(k4.D d9) {
        this.f26232c = d9;
        java.util.Collection collection = d9.f26239b;
        this.f26231b = collection;
        this.f26230a = collection instanceof java.util.List ? ((java.util.List) collection).listIterator() : collection.iterator();
    }
}
