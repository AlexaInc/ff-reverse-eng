package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class D extends com.google.android.gms.internal.play_billing.AbstractC1487a0 {

    /* renamed from: a, reason: collision with root package name */
    private final int f18284a;

    /* renamed from: b, reason: collision with root package name */
    private int f18285b;

    protected D(int i9, int i10) {
        com.google.android.gms.internal.play_billing.AbstractC1590w.b(i10, i9, "index");
        this.f18284a = i9;
        this.f18285b = i10;
    }

    protected abstract java.lang.Object a(int i9);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f18285b < this.f18284a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f18285b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final java.lang.Object next() {
        if (!hasNext()) {
            throw new java.util.NoSuchElementException();
        }
        int i9 = this.f18285b;
        this.f18285b = i9 + 1;
        return a(i9);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f18285b;
    }

    @Override // java.util.ListIterator
    public final java.lang.Object previous() {
        if (!hasPrevious()) {
            throw new java.util.NoSuchElementException();
        }
        int i9 = this.f18285b - 1;
        this.f18285b = i9;
        return a(i9);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f18285b - 1;
    }
}
