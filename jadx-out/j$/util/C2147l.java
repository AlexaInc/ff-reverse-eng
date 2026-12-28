package j$.util;

/* renamed from: j$.util.l, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public class C2147l implements java.util.Collection, java.io.Serializable, j$.util.Collection {
    private static final long serialVersionUID = 1820017752578914078L;

    /* renamed from: a, reason: collision with root package name */
    public final java.util.Collection f25454a;

    @Override // java.util.Collection
    public final /* synthetic */ java.util.stream.Stream parallelStream() {
        return j$.util.stream.Stream.Wrapper.convert(parallelStream());
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final /* synthetic */ java.util.Spliterator spliterator() {
        return j$.util.Spliterator.Wrapper.convert(spliterator());
    }

    @Override // java.util.Collection
    public final /* synthetic */ java.util.stream.Stream stream() {
        return j$.util.stream.Stream.Wrapper.convert(stream());
    }

    @Override // java.util.Collection, j$.util.Collection
    public final /* synthetic */ java.lang.Object[] toArray(java.util.function.IntFunction intFunction) {
        java.lang.Object[] array;
        array = toArray((java.lang.Object[]) intFunction.apply(0));
        return array;
    }

    public C2147l(java.util.Collection collection) {
        collection.getClass();
        this.f25454a = collection;
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f25454a.size();
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f25454a.isEmpty();
    }

    @Override // java.util.Collection
    public boolean contains(java.lang.Object obj) {
        return this.f25454a.contains(obj);
    }

    @Override // java.util.Collection
    public java.lang.Object[] toArray() {
        return this.f25454a.toArray();
    }

    @Override // java.util.Collection
    public java.lang.Object[] toArray(java.lang.Object[] objArr) {
        return this.f25454a.toArray(objArr);
    }

    public final java.lang.String toString() {
        return this.f25454a.toString();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public java.util.Iterator iterator() {
        return new j$.util.C2146k(this);
    }

    @Override // java.util.Collection
    public final boolean add(java.lang.Object obj) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean remove(java.lang.Object obj) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public boolean containsAll(java.util.Collection collection) {
        return this.f25454a.containsAll(collection);
    }

    @Override // java.util.Collection
    public final boolean addAll(java.util.Collection collection) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean removeAll(java.util.Collection collection) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean retainAll(java.util.Collection collection) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final void clear() {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.lang.Iterable, j$.util.Collection
    public void forEach(java.util.function.Consumer consumer) {
        j$.com.android.tools.r8.a.J(this.f25454a, consumer);
    }

    @Override // java.util.Collection, j$.util.Collection
    public final boolean removeIf(java.util.function.Predicate predicate) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.Collection, java.lang.Iterable, j$.util.Collection
    public j$.util.Spliterator spliterator() {
        return j$.com.android.tools.r8.a.c0(this.f25454a);
    }

    @Override // java.util.Collection, j$.util.Collection
    public j$.util.stream.Stream stream() {
        return j$.com.android.tools.r8.a.d0(this.f25454a);
    }

    @Override // java.util.Collection, j$.util.Collection
    public j$.util.stream.Stream parallelStream() {
        return j$.com.android.tools.r8.a.Z(this.f25454a);
    }
}
