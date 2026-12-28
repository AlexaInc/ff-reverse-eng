package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class X1 extends java.util.AbstractList implements com.google.android.gms.internal.drive.InterfaceC1193b1, java.util.RandomAccess {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.internal.drive.InterfaceC1193b1 f17006a;

    public X1(com.google.android.gms.internal.drive.InterfaceC1193b1 interfaceC1193b1) {
        this.f17006a = interfaceC1193b1;
    }

    @Override // com.google.android.gms.internal.drive.InterfaceC1193b1
    public final java.lang.Object V1(int i9) {
        return this.f17006a.V1(i9);
    }

    @Override // com.google.android.gms.internal.drive.InterfaceC1193b1
    public final com.google.android.gms.internal.drive.InterfaceC1193b1 Y1() {
        return this;
    }

    @Override // com.google.android.gms.internal.drive.InterfaceC1193b1
    public final java.util.List Z() {
        return this.f17006a.Z();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ java.lang.Object get(int i9) {
        return (java.lang.String) this.f17006a.get(i9);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final java.util.Iterator iterator() {
        return new com.google.android.gms.internal.drive.Z1(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final java.util.ListIterator listIterator(int i9) {
        return new com.google.android.gms.internal.drive.Y1(this, i9);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f17006a.size();
    }
}
