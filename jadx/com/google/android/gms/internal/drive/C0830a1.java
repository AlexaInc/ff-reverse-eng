package com.google.android.gms.internal.drive;

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* renamed from: com.google.android.gms.internal.drive.a1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0830a1 extends AbstractC0865m0 implements InterfaceC0833b1, RandomAccess {

    /* renamed from: c, reason: collision with root package name */
    private static final C0830a1 f13951c;

    /* renamed from: d, reason: collision with root package name */
    private static final InterfaceC0833b1 f13952d;

    /* renamed from: b, reason: collision with root package name */
    private final List f13953b;

    static {
        C0830a1 c0830a1 = new C0830a1();
        f13951c = c0830a1;
        c0830a1.A1();
        f13952d = c0830a1;
    }

    public C0830a1() {
        this(10);
    }

    private static String c(Object obj) {
        return obj instanceof String ? (String) obj : obj instanceof AbstractC0874p0 ? ((AbstractC0874p0) obj).j() : U0.g((byte[]) obj);
    }

    @Override // com.google.android.gms.internal.drive.InterfaceC0833b1
    public final Object V1(int i5) {
        return this.f13953b.get(i5);
    }

    @Override // com.google.android.gms.internal.drive.InterfaceC0833b1
    public final InterfaceC0833b1 Y1() {
        return g1() ? new X1(this) : this;
    }

    @Override // com.google.android.gms.internal.drive.InterfaceC0833b1
    public final List Z() {
        return DesugarCollections.unmodifiableList(this.f13953b);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i5, Object obj) {
        b();
        this.f13953b.add(i5, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.drive.AbstractC0865m0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(size(), collection);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        b();
        this.f13953b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.drive.AbstractC0865m0, java.util.AbstractList, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.android.gms.internal.drive.AbstractC0865m0, com.google.android.gms.internal.drive.V0
    public final /* bridge */ /* synthetic */ boolean g1() {
        return super.g1();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i5) {
        Object obj = this.f13953b.get(i5);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof AbstractC0874p0) {
            AbstractC0874p0 abstractC0874p0 = (AbstractC0874p0) obj;
            String j5 = abstractC0874p0.j();
            if (abstractC0874p0.k()) {
                this.f13953b.set(i5, j5);
            }
            return j5;
        }
        byte[] bArr = (byte[]) obj;
        String g5 = U0.g(bArr);
        if (U0.e(bArr)) {
            this.f13953b.set(i5, g5);
        }
        return g5;
    }

    @Override // com.google.android.gms.internal.drive.AbstractC0865m0, java.util.AbstractList, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.android.gms.internal.drive.AbstractC0865m0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean remove(Object obj) {
        return super.remove(obj);
    }

    @Override // com.google.android.gms.internal.drive.AbstractC0865m0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean removeAll(Collection collection) {
        return super.removeAll(collection);
    }

    @Override // com.google.android.gms.internal.drive.AbstractC0865m0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean retainAll(Collection collection) {
        return super.retainAll(collection);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i5, Object obj) {
        b();
        return c(this.f13953b.set(i5, (String) obj));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f13953b.size();
    }

    @Override // com.google.android.gms.internal.drive.V0
    public final /* synthetic */ V0 w1(int i5) {
        if (i5 < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i5);
        arrayList.addAll(this.f13953b);
        return new C0830a1(arrayList);
    }

    public C0830a1(int i5) {
        this(new ArrayList(i5));
    }

    @Override // com.google.android.gms.internal.drive.AbstractC0865m0, java.util.AbstractList, java.util.List
    public final boolean addAll(int i5, Collection collection) {
        b();
        if (collection instanceof InterfaceC0833b1) {
            collection = ((InterfaceC0833b1) collection).Z();
        }
        boolean addAll = this.f13953b.addAll(i5, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i5) {
        b();
        Object remove = this.f13953b.remove(i5);
        ((AbstractList) this).modCount++;
        return c(remove);
    }

    private C0830a1(ArrayList arrayList) {
        this.f13953b = arrayList;
    }
}
