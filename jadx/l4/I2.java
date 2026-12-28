package l4;

import java.util.NoSuchElementException;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class I2 extends AbstractC2006d {

    /* renamed from: a, reason: collision with root package name */
    private final int f21051a;

    /* renamed from: b, reason: collision with root package name */
    private int f21052b;

    protected I2(int i5, int i6) {
        G1.b(i6, i5, "index");
        this.f21051a = i5;
        this.f21052b = i6;
    }

    protected abstract Object a(int i5);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f21052b < this.f21051a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f21052b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i5 = this.f21052b;
        this.f21052b = i5 + 1;
        return a(i5);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f21052b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i5 = this.f21052b - 1;
        this.f21052b = i5;
        return a(i5);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f21052b - 1;
    }
}
