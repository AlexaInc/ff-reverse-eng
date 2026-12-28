package f4;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class v extends f4.m {

    /* renamed from: a, reason: collision with root package name */
    private final int f23892a;

    /* renamed from: b, reason: collision with root package name */
    private int f23893b;

    protected v(int i9, int i10) {
        f4.s.c(i10, i9, "index");
        this.f23892a = i9;
        this.f23893b = i10;
    }

    protected abstract java.lang.Object a(int i9);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f23893b < this.f23892a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f23893b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final java.lang.Object next() {
        if (!hasNext()) {
            throw new java.util.NoSuchElementException();
        }
        int i9 = this.f23893b;
        this.f23893b = i9 + 1;
        return a(i9);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f23893b;
    }

    @Override // java.util.ListIterator
    public final java.lang.Object previous() {
        if (!hasPrevious()) {
            throw new java.util.NoSuchElementException();
        }
        int i9 = this.f23893b - 1;
        this.f23893b = i9;
        return a(i9);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f23893b - 1;
    }
}
