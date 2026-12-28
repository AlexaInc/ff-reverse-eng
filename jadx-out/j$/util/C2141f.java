package j$.util;

/* renamed from: j$.util.f, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public class C2141f implements java.util.Collection, java.io.Serializable, j$.util.Collection {
    private static final long serialVersionUID = 3053995032091335093L;

    /* renamed from: a, reason: collision with root package name */
    public final java.util.Collection f25413a;

    /* renamed from: b, reason: collision with root package name */
    public final java.lang.Object f25414b;

    @Override // java.util.Collection, j$.util.Collection
    public final /* synthetic */ java.lang.Object[] toArray(java.util.function.IntFunction intFunction) {
        java.lang.Object[] array;
        array = toArray((java.lang.Object[]) intFunction.apply(0));
        return array;
    }

    public C2141f(java.util.Collection collection) {
        this.f25413a = (java.util.Collection) j$.util.Objects.requireNonNull(collection);
        this.f25414b = this;
    }

    public C2141f(java.util.Collection collection, java.lang.Object obj) {
        this.f25413a = (java.util.Collection) j$.util.Objects.requireNonNull(collection);
        this.f25414b = j$.util.Objects.requireNonNull(obj);
    }

    @Override // java.util.Collection
    public final int size() {
        int size;
        synchronized (this.f25414b) {
            size = this.f25413a.size();
        }
        return size;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        boolean isEmpty;
        synchronized (this.f25414b) {
            isEmpty = this.f25413a.isEmpty();
        }
        return isEmpty;
    }

    @Override // java.util.Collection
    public final boolean contains(java.lang.Object obj) {
        boolean contains;
        synchronized (this.f25414b) {
            contains = this.f25413a.contains(obj);
        }
        return contains;
    }

    @Override // java.util.Collection
    public final java.lang.Object[] toArray() {
        java.lang.Object[] array;
        synchronized (this.f25414b) {
            array = this.f25413a.toArray();
        }
        return array;
    }

    @Override // java.util.Collection
    public final java.lang.Object[] toArray(java.lang.Object[] objArr) {
        java.lang.Object[] array;
        synchronized (this.f25414b) {
            array = this.f25413a.toArray(objArr);
        }
        return array;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final java.util.Iterator iterator() {
        return this.f25413a.iterator();
    }

    @Override // java.util.Collection
    public final boolean add(java.lang.Object obj) {
        boolean add;
        synchronized (this.f25414b) {
            add = this.f25413a.add(obj);
        }
        return add;
    }

    @Override // java.util.Collection
    public final boolean remove(java.lang.Object obj) {
        boolean remove;
        synchronized (this.f25414b) {
            remove = this.f25413a.remove(obj);
        }
        return remove;
    }

    @Override // java.util.Collection
    public final boolean containsAll(java.util.Collection collection) {
        boolean containsAll;
        synchronized (this.f25414b) {
            containsAll = this.f25413a.containsAll(collection);
        }
        return containsAll;
    }

    @Override // java.util.Collection
    public final boolean addAll(java.util.Collection collection) {
        boolean addAll;
        synchronized (this.f25414b) {
            addAll = this.f25413a.addAll(collection);
        }
        return addAll;
    }

    @Override // java.util.Collection
    public final boolean removeAll(java.util.Collection collection) {
        boolean removeAll;
        synchronized (this.f25414b) {
            removeAll = this.f25413a.removeAll(collection);
        }
        return removeAll;
    }

    @Override // java.util.Collection
    public final boolean retainAll(java.util.Collection collection) {
        boolean retainAll;
        synchronized (this.f25414b) {
            retainAll = this.f25413a.retainAll(collection);
        }
        return retainAll;
    }

    @Override // java.util.Collection
    public final void clear() {
        synchronized (this.f25414b) {
            this.f25413a.clear();
        }
    }

    public final java.lang.String toString() {
        java.lang.String obj;
        synchronized (this.f25414b) {
            obj = this.f25413a.toString();
        }
        return obj;
    }

    @Override // java.lang.Iterable, j$.util.Collection
    public final void forEach(java.util.function.Consumer consumer) {
        synchronized (this.f25414b) {
            j$.com.android.tools.r8.a.J(this.f25413a, consumer);
        }
    }

    @Override // java.util.Collection, j$.util.Collection
    public final boolean removeIf(java.util.function.Predicate predicate) {
        boolean removeIf;
        synchronized (this.f25414b) {
            java.util.Collection collection = this.f25413a;
            removeIf = collection instanceof j$.util.Collection ? ((j$.util.Collection) collection).removeIf(predicate) : j$.util.Collection.CC.$default$removeIf(collection, predicate);
        }
        return removeIf;
    }

    @Override // java.util.Collection, java.lang.Iterable, j$.util.Collection
    public final j$.util.Spliterator spliterator() {
        return j$.com.android.tools.r8.a.c0(this.f25413a);
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final java.util.Spliterator spliterator() {
        return j$.util.Spliterator.Wrapper.convert(j$.com.android.tools.r8.a.c0(this.f25413a));
    }

    @Override // java.util.Collection, j$.util.Collection
    public final j$.util.stream.Stream stream() {
        return j$.com.android.tools.r8.a.d0(this.f25413a);
    }

    @Override // java.util.Collection
    public final java.util.stream.Stream stream() {
        return j$.util.stream.Stream.Wrapper.convert(j$.com.android.tools.r8.a.d0(this.f25413a));
    }

    @Override // java.util.Collection, j$.util.Collection
    public final j$.util.stream.Stream parallelStream() {
        return j$.com.android.tools.r8.a.Z(this.f25413a);
    }

    @Override // java.util.Collection
    public final java.util.stream.Stream parallelStream() {
        return j$.util.stream.Stream.Wrapper.convert(j$.com.android.tools.r8.a.Z(this.f25413a));
    }

    private void writeObject(java.io.ObjectOutputStream objectOutputStream) {
        synchronized (this.f25414b) {
            objectOutputStream.defaultWriteObject();
        }
    }
}
