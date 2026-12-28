package j4;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class W extends j4.AbstractC2356t {

    /* renamed from: a, reason: collision with root package name */
    private final int f26031a;

    /* renamed from: b, reason: collision with root package name */
    private int f26032b;

    protected W(int i9, int i10) {
        j4.U.b(i10, i9, "index");
        this.f26031a = i9;
        this.f26032b = i10;
    }

    protected abstract java.lang.Object a(int i9);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f26032b < this.f26031a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f26032b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final java.lang.Object next() {
        if (!hasNext()) {
            throw new java.util.NoSuchElementException();
        }
        int i9 = this.f26032b;
        this.f26032b = i9 + 1;
        return a(i9);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f26032b;
    }

    @Override // java.util.ListIterator
    public final java.lang.Object previous() {
        if (!hasPrevious()) {
            throw new java.util.NoSuchElementException();
        }
        int i9 = this.f26032b - 1;
        this.f26032b = i9;
        return a(i9);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f26032b - 1;
    }
}
