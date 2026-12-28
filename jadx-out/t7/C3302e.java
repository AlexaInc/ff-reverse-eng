package t7;

/* renamed from: t7.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C3302e extends t7.AbstractC3298a {

    /* renamed from: a, reason: collision with root package name */
    private final t7.C3301d f30902a;

    public C3302e(t7.C3301d backing) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(backing, "backing");
        this.f30902a = backing;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean addAll(java.util.Collection elements) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(elements, "elements");
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // kotlin.collections.AbstractC2698g
    public int b() {
        return this.f30902a.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.f30902a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(java.util.Collection elements) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(elements, "elements");
        return this.f30902a.p(elements);
    }

    @Override // t7.AbstractC3298a
    public boolean d(java.util.Map.Entry element) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(element, "element");
        return this.f30902a.q(element);
    }

    @Override // t7.AbstractC3298a
    public boolean e(java.util.Map.Entry element) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(element, "element");
        return this.f30902a.L(element);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean add(java.util.Map.Entry element) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(element, "element");
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f30902a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public java.util.Iterator iterator() {
        return this.f30902a.u();
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(java.util.Collection elements) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(elements, "elements");
        this.f30902a.n();
        return super.removeAll(elements);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(java.util.Collection elements) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(elements, "elements");
        this.f30902a.n();
        return super.retainAll(elements);
    }
}
