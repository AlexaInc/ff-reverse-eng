package kotlin.collections;

/* renamed from: kotlin.collections.h, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
final class C2699h implements java.util.Collection, H7.a {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Object[] f27349a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f27350b;

    public C2699h(java.lang.Object[] values, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(values, "values");
        this.f27349a = values;
        this.f27350b = z9;
    }

    @Override // java.util.Collection
    public boolean add(java.lang.Object obj) {
        throw new java.lang.UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(java.util.Collection collection) {
        throw new java.lang.UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public int b() {
        return this.f27349a.length;
    }

    @Override // java.util.Collection
    public void clear() {
        throw new java.lang.UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean contains(java.lang.Object obj) {
        return kotlin.collections.C2705n.w(this.f27349a, obj);
    }

    @Override // java.util.Collection
    public boolean containsAll(java.util.Collection elements) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(elements, "elements");
        if (elements.isEmpty()) {
            return true;
        }
        java.util.Iterator it = elements.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return this.f27349a.length == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public java.util.Iterator iterator() {
        return G7.AbstractC0492c.a(this.f27349a);
    }

    @Override // java.util.Collection
    public boolean remove(java.lang.Object obj) {
        throw new java.lang.UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean removeAll(java.util.Collection collection) {
        throw new java.lang.UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean retainAll(java.util.Collection collection) {
        throw new java.lang.UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ int size() {
        return b();
    }

    @Override // java.util.Collection
    public java.lang.Object[] toArray(java.lang.Object[] array) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(array, "array");
        return G7.AbstractC0496g.b(this, array);
    }

    @Override // java.util.Collection
    public final java.lang.Object[] toArray() {
        return kotlin.collections.q.b(this.f27349a, this.f27350b);
    }
}
