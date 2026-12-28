package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
final class Y1 implements java.util.ListIterator {

    /* renamed from: a, reason: collision with root package name */
    private java.util.ListIterator f17022a;

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ int f17023b;

    /* renamed from: c, reason: collision with root package name */
    private final /* synthetic */ com.google.android.gms.internal.drive.X1 f17024c;

    Y1(com.google.android.gms.internal.drive.X1 x12, int i9) {
        com.google.android.gms.internal.drive.InterfaceC1193b1 interfaceC1193b1;
        this.f17024c = x12;
        this.f17023b = i9;
        interfaceC1193b1 = x12.f17006a;
        this.f17022a = interfaceC1193b1.listIterator(i9);
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ void add(java.lang.Object obj) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f17022a.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f17022a.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final /* synthetic */ java.lang.Object next() {
        return (java.lang.String) this.f17022a.next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f17022a.nextIndex();
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ java.lang.Object previous() {
        return (java.lang.String) this.f17022a.previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f17022a.previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ void set(java.lang.Object obj) {
        throw new java.lang.UnsupportedOperationException();
    }
}
