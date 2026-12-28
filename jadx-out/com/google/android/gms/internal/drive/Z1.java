package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
final class Z1 implements java.util.Iterator {

    /* renamed from: a, reason: collision with root package name */
    private java.util.Iterator f17026a;

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ com.google.android.gms.internal.drive.X1 f17027b;

    Z1(com.google.android.gms.internal.drive.X1 x12) {
        com.google.android.gms.internal.drive.InterfaceC1193b1 interfaceC1193b1;
        this.f17027b = x12;
        interfaceC1193b1 = x12.f17006a;
        this.f17026a = interfaceC1193b1.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f17026a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ java.lang.Object next() {
        return (java.lang.String) this.f17026a.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new java.lang.UnsupportedOperationException();
    }
}
