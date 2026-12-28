package g4;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class l extends g4.x {

    /* renamed from: a, reason: collision with root package name */
    private final int f24159a;

    /* renamed from: b, reason: collision with root package name */
    private int f24160b;

    protected l(int i9, int i10) {
        g4.j.b(i10, i9, "index");
        this.f24159a = i9;
        this.f24160b = i10;
    }

    protected abstract java.lang.Object a(int i9);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f24160b < this.f24159a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f24160b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final java.lang.Object next() {
        if (!hasNext()) {
            throw new java.util.NoSuchElementException();
        }
        int i9 = this.f24160b;
        this.f24160b = i9 + 1;
        return a(i9);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f24160b;
    }

    @Override // java.util.ListIterator
    public final java.lang.Object previous() {
        if (!hasPrevious()) {
            throw new java.util.NoSuchElementException();
        }
        int i9 = this.f24160b - 1;
        this.f24160b = i9;
        return a(i9);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f24160b - 1;
    }
}
