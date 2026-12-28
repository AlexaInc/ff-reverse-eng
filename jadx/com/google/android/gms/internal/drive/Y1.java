package com.google.android.gms.internal.drive;

import java.util.ListIterator;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class Y1 implements ListIterator {

    /* renamed from: a, reason: collision with root package name */
    private ListIterator f13939a;

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ int f13940b;

    /* renamed from: c, reason: collision with root package name */
    private final /* synthetic */ X1 f13941c;

    Y1(X1 x12, int i5) {
        InterfaceC0833b1 interfaceC0833b1;
        this.f13941c = x12;
        this.f13940b = i5;
        interfaceC0833b1 = x12.f13923a;
        this.f13939a = interfaceC0833b1.listIterator(i5);
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f13939a.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f13939a.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final /* synthetic */ Object next() {
        return (String) this.f13939a.next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f13939a.nextIndex();
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ Object previous() {
        return (String) this.f13939a.previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f13939a.previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
