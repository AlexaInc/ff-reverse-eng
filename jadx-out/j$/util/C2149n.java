package j$.util;

/* renamed from: j$.util.n, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public class C2149n extends j$.util.C2147l implements java.util.List, j$.util.List {
    private static final long serialVersionUID = -283967356065247728L;

    /* renamed from: b, reason: collision with root package name */
    public final java.util.List f25456b;

    public C2149n(java.util.List list) {
        super(list);
        this.f25456b = list;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(java.lang.Object obj) {
        return obj == this || this.f25456b.equals(obj);
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        return this.f25456b.hashCode();
    }

    @Override // java.util.List
    public final java.lang.Object get(int i9) {
        return this.f25456b.get(i9);
    }

    @Override // java.util.List
    public final java.lang.Object set(int i9, java.lang.Object obj) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.List
    public final void add(int i9, java.lang.Object obj) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.List
    public final java.lang.Object remove(int i9) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.List
    public final int indexOf(java.lang.Object obj) {
        return this.f25456b.indexOf(obj);
    }

    @Override // java.util.List
    public final int lastIndexOf(java.lang.Object obj) {
        return this.f25456b.lastIndexOf(obj);
    }

    @Override // java.util.List
    public final boolean addAll(int i9, java.util.Collection collection) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.List, j$.util.List
    public final void replaceAll(java.util.function.UnaryOperator unaryOperator) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.List, j$.util.List
    public final void sort(java.util.Comparator comparator) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.List
    public final java.util.ListIterator listIterator() {
        return new j$.util.C2148m(this, 0);
    }

    @Override // java.util.List
    public final java.util.ListIterator listIterator(int i9) {
        return new j$.util.C2148m(this, i9);
    }

    @Override // java.util.List
    public java.util.List subList(int i9, int i10) {
        return new j$.util.C2149n(this.f25456b.subList(i9, i10));
    }

    private java.lang.Object readResolve() {
        java.util.List list = this.f25456b;
        return list instanceof java.util.RandomAccess ? new j$.util.C2282t(list) : this;
    }
}
