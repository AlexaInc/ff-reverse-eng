package l4;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class I2 extends l4.AbstractC2739d {

    /* renamed from: a, reason: collision with root package name */
    private final int f27866a;

    /* renamed from: b, reason: collision with root package name */
    private int f27867b;

    protected I2(int i9, int i10) {
        l4.G1.b(i10, i9, "index");
        this.f27866a = i9;
        this.f27867b = i10;
    }

    protected abstract java.lang.Object a(int i9);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f27867b < this.f27866a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f27867b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final java.lang.Object next() {
        if (!hasNext()) {
            throw new java.util.NoSuchElementException();
        }
        int i9 = this.f27867b;
        this.f27867b = i9 + 1;
        return a(i9);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f27867b;
    }

    @Override // java.util.ListIterator
    public final java.lang.Object previous() {
        if (!hasPrevious()) {
            throw new java.util.NoSuchElementException();
        }
        int i9 = this.f27867b - 1;
        this.f27867b = i9;
        return a(i9);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f27867b - 1;
    }
}
