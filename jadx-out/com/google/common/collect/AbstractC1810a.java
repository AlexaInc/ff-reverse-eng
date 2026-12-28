package com.google.common.collect;

/* renamed from: com.google.common.collect.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
abstract class AbstractC1810a extends com.google.common.collect.A {

    /* renamed from: a, reason: collision with root package name */
    private final int f21365a;

    /* renamed from: b, reason: collision with root package name */
    private int f21366b;

    protected AbstractC1810a(int i9, int i10) {
        X4.h.j(i10, i9);
        this.f21365a = i9;
        this.f21366b = i10;
    }

    protected abstract java.lang.Object a(int i9);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f21366b < this.f21365a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f21366b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final java.lang.Object next() {
        if (!hasNext()) {
            throw new java.util.NoSuchElementException();
        }
        int i9 = this.f21366b;
        this.f21366b = i9 + 1;
        return a(i9);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f21366b;
    }

    @Override // java.util.ListIterator
    public final java.lang.Object previous() {
        if (!hasPrevious()) {
            throw new java.util.NoSuchElementException();
        }
        int i9 = this.f21366b - 1;
        this.f21366b = i9;
        return a(i9);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f21366b - 1;
    }
}
