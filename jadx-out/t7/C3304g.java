package t7;

/* renamed from: t7.g, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C3304g extends kotlin.collections.AbstractC2696e implements java.util.Collection, H7.a {

    /* renamed from: a, reason: collision with root package name */
    private final t7.C3301d f30904a;

    public C3304g(t7.C3301d backing) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(backing, "backing");
        this.f30904a = backing;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean add(java.lang.Object obj) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean addAll(java.util.Collection elements) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(elements, "elements");
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // kotlin.collections.AbstractC2696e
    public int b() {
        return this.f30904a.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        this.f30904a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(java.lang.Object obj) {
        return this.f30904a.containsValue(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return this.f30904a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public java.util.Iterator iterator() {
        return this.f30904a.R();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(java.lang.Object obj) {
        return this.f30904a.P(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(java.util.Collection elements) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(elements, "elements");
        this.f30904a.n();
        return super.removeAll(elements);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(java.util.Collection elements) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(elements, "elements");
        this.f30904a.n();
        return super.retainAll(elements);
    }
}
