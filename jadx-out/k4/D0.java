package k4;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class D0 implements java.util.Iterator {

    /* renamed from: a, reason: collision with root package name */
    final java.util.Iterator f26243a;

    D0(java.util.Iterator it) {
        it.getClass();
        this.f26243a = it;
    }

    abstract java.lang.Object a(java.lang.Object obj);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f26243a.hasNext();
    }

    @Override // java.util.Iterator
    public final java.lang.Object next() {
        return a(this.f26243a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f26243a.remove();
    }
}
