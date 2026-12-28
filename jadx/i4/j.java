package i4;

import java.util.NoSuchElementException;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class j extends q {

    /* renamed from: a, reason: collision with root package name */
    private final int f19364a;

    /* renamed from: b, reason: collision with root package name */
    private int f19365b;

    protected j(int i5, int i6) {
        h.b(i6, i5, "index");
        this.f19364a = i5;
        this.f19365b = i6;
    }

    protected abstract Object a(int i5);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f19365b < this.f19364a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f19365b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i5 = this.f19365b;
        this.f19365b = i5 + 1;
        return a(i5);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f19365b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i5 = this.f19365b - 1;
        this.f19365b = i5;
        return a(i5);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f19365b - 1;
    }
}
