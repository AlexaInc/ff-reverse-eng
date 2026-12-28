package g4;

/* loaded from: /home/user/ff_apk/classes.dex */
final class v extends g4.r {

    /* renamed from: c, reason: collision with root package name */
    final transient java.lang.Object f24181c;

    v(java.lang.Object obj) {
        obj.getClass();
        this.f24181c = obj;
    }

    @Override // g4.n
    final int b(java.lang.Object[] objArr, int i9) {
        objArr[0] = this.f24181c;
        return 1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(java.lang.Object obj) {
        return this.f24181c.equals(obj);
    }

    @Override // g4.r, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f24181c.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ java.util.Iterator iterator() {
        return new g4.s(this.f24181c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final java.lang.String toString() {
        return "[" + this.f24181c.toString() + "]";
    }
}
