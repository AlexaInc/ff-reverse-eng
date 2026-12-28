package com.google.android.gms.internal.drive;

import java.util.Iterator;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class Z1 implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    private Iterator f13943a;

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ X1 f13944b;

    Z1(X1 x12) {
        InterfaceC0833b1 interfaceC0833b1;
        this.f13944b = x12;
        interfaceC0833b1 = x12.f13923a;
        this.f13943a = interfaceC0833b1.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f13943a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        return (String) this.f13943a.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
