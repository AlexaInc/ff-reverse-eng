package f4;

import java.util.NoSuchElementException;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class v extends m {

    /* renamed from: a, reason: collision with root package name */
    private final int f18735a;

    /* renamed from: b, reason: collision with root package name */
    private int f18736b;

    protected v(int i5, int i6) {
        s.c(i6, i5, "index");
        this.f18735a = i5;
        this.f18736b = i6;
    }

    protected abstract Object a(int i5);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f18736b < this.f18735a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f18736b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i5 = this.f18736b;
        this.f18736b = i5 + 1;
        return a(i5);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f18736b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i5 = this.f18736b - 1;
        this.f18736b = i5;
        return a(i5);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f18736b - 1;
    }
}
