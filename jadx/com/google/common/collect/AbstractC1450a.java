package com.google.common.collect;

import java.util.NoSuchElementException;

/* renamed from: com.google.common.collect.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class AbstractC1450a extends A {

    /* renamed from: a, reason: collision with root package name */
    private final int f18282a;

    /* renamed from: b, reason: collision with root package name */
    private int f18283b;

    protected AbstractC1450a(int i5, int i6) {
        X4.h.j(i6, i5);
        this.f18282a = i5;
        this.f18283b = i6;
    }

    protected abstract Object a(int i5);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f18283b < this.f18282a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f18283b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i5 = this.f18283b;
        this.f18283b = i5 + 1;
        return a(i5);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f18283b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i5 = this.f18283b - 1;
        this.f18283b = i5;
        return a(i5);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f18283b - 1;
    }
}
