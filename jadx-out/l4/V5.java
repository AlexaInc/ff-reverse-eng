package l4;

/* loaded from: /home/user/ff_apk/classes.dex */
final class V5 extends l4.Q5 {

    /* renamed from: c, reason: collision with root package name */
    private final transient l4.P5 f28035c;

    /* renamed from: d, reason: collision with root package name */
    private final transient l4.N5 f28036d;

    V5(l4.P5 p52, l4.N5 n52) {
        this.f28035c = p52;
        this.f28036d = n52;
    }

    @Override // l4.M4
    final int b(java.lang.Object[] objArr, int i9) {
        return this.f28036d.b(objArr, 0);
    }

    @Override // l4.M4, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(java.lang.Object obj) {
        return this.f28035c.get(obj) != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ java.util.Iterator iterator() {
        return this.f28036d.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f28035c.size();
    }
}
