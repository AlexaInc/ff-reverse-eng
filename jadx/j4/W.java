package j4;

import java.util.NoSuchElementException;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class W extends AbstractC1667t {

    /* renamed from: a, reason: collision with root package name */
    private final int f19512a;

    /* renamed from: b, reason: collision with root package name */
    private int f19513b;

    protected W(int i5, int i6) {
        U.b(i6, i5, "index");
        this.f19512a = i5;
        this.f19513b = i6;
    }

    protected abstract Object a(int i5);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f19513b < this.f19512a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f19513b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i5 = this.f19513b;
        this.f19513b = i5 + 1;
        return a(i5);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f19513b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i5 = this.f19513b - 1;
        this.f19513b = i5;
        return a(i5);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f19513b - 1;
    }
}
