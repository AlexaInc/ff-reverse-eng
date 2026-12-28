package com.google.android.gms.internal.drive;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class X1 extends AbstractList implements InterfaceC0833b1, RandomAccess {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC0833b1 f13923a;

    public X1(InterfaceC0833b1 interfaceC0833b1) {
        this.f13923a = interfaceC0833b1;
    }

    @Override // com.google.android.gms.internal.drive.InterfaceC0833b1
    public final Object V1(int i5) {
        return this.f13923a.V1(i5);
    }

    @Override // com.google.android.gms.internal.drive.InterfaceC0833b1
    public final InterfaceC0833b1 Y1() {
        return this;
    }

    @Override // com.google.android.gms.internal.drive.InterfaceC0833b1
    public final List Z() {
        return this.f13923a.Z();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i5) {
        return (String) this.f13923a.get(i5);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new Z1(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i5) {
        return new Y1(this, i5);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f13923a.size();
    }
}
