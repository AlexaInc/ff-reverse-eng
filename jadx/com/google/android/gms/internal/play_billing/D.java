package com.google.android.gms.internal.play_billing;

import java.util.NoSuchElementException;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class D extends AbstractC1127a0 {

    /* renamed from: a, reason: collision with root package name */
    private final int f15201a;

    /* renamed from: b, reason: collision with root package name */
    private int f15202b;

    protected D(int i5, int i6) {
        AbstractC1230w.b(i6, i5, "index");
        this.f15201a = i5;
        this.f15202b = i6;
    }

    protected abstract Object a(int i5);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f15202b < this.f15201a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f15202b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i5 = this.f15202b;
        this.f15202b = i5 + 1;
        return a(i5);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f15202b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i5 = this.f15202b - 1;
        this.f15202b = i5;
        return a(i5);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f15202b - 1;
    }
}
