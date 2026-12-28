package k4;

/* loaded from: /home/user/ff_apk/classes.dex */
final class W extends java.util.AbstractCollection {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ k4.X f26906a;

    W(k4.X x9) {
        this.f26906a = x9;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f26906a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final java.util.Iterator iterator() {
        k4.X x9 = this.f26906a;
        java.util.Map q9 = x9.q();
        return q9 != null ? q9.values().iterator() : new k4.P(x9);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f26906a.size();
    }
}
