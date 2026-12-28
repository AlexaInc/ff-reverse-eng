package k4;

import java.util.NoSuchElementException;

/* renamed from: k4.u, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class AbstractC1908u extends F0 {

    /* renamed from: a, reason: collision with root package name */
    private final int f20541a;

    /* renamed from: b, reason: collision with root package name */
    private int f20542b;

    protected AbstractC1908u(int i5, int i6) {
        r.b(i6, i5, "index");
        this.f20541a = i5;
        this.f20542b = i6;
    }

    protected abstract Object a(int i5);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f20542b < this.f20541a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f20542b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i5 = this.f20542b;
        this.f20542b = i5 + 1;
        return a(i5);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f20542b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i5 = this.f20542b - 1;
        this.f20542b = i5;
        return a(i5);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f20542b - 1;
    }
}
