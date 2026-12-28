package i4;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class j extends i4.q {

    /* renamed from: a, reason: collision with root package name */
    private final int f24896a;

    /* renamed from: b, reason: collision with root package name */
    private int f24897b;

    protected j(int i9, int i10) {
        i4.h.b(i10, i9, "index");
        this.f24896a = i9;
        this.f24897b = i10;
    }

    protected abstract java.lang.Object a(int i9);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f24897b < this.f24896a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f24897b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final java.lang.Object next() {
        if (!hasNext()) {
            throw new java.util.NoSuchElementException();
        }
        int i9 = this.f24897b;
        this.f24897b = i9 + 1;
        return a(i9);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f24897b;
    }

    @Override // java.util.ListIterator
    public final java.lang.Object previous() {
        if (!hasPrevious()) {
            throw new java.util.NoSuchElementException();
        }
        int i9 = this.f24897b - 1;
        this.f24897b = i9;
        return a(i9);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f24897b - 1;
    }
}
