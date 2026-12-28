package h4;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class H0 extends h4.S0 {

    /* renamed from: a, reason: collision with root package name */
    private final int f24371a;

    /* renamed from: b, reason: collision with root package name */
    private int f24372b;

    protected H0(int i9, int i10) {
        h4.D0.b(i10, i9, "index");
        this.f24371a = i9;
        this.f24372b = i10;
    }

    protected abstract java.lang.Object a(int i9);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f24372b < this.f24371a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f24372b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final java.lang.Object next() {
        if (!hasNext()) {
            throw new java.util.NoSuchElementException();
        }
        int i9 = this.f24372b;
        this.f24372b = i9 + 1;
        return a(i9);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f24372b;
    }

    @Override // java.util.ListIterator
    public final java.lang.Object previous() {
        if (!hasPrevious()) {
            throw new java.util.NoSuchElementException();
        }
        int i9 = this.f24372b - 1;
        this.f24372b = i9;
        return a(i9);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f24372b - 1;
    }
}
