package com.google.android.gms.internal.play_billing;

import java.util.Iterator;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class V extends N {

    /* renamed from: c, reason: collision with root package name */
    private final transient M f15423c;

    /* renamed from: d, reason: collision with root package name */
    private final transient J f15424d;

    V(M m5, J j5) {
        this.f15423c = m5;
        this.f15424d = j5;
    }

    @Override // com.google.android.gms.internal.play_billing.G
    final int b(Object[] objArr, int i5) {
        return this.f15424d.b(objArr, 0);
    }

    @Override // com.google.android.gms.internal.play_billing.G, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f15423c.get(obj) != null;
    }

    @Override // com.google.android.gms.internal.play_billing.N, com.google.android.gms.internal.play_billing.G
    public final J e() {
        return this.f15424d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.f15424d.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f15423c.size();
    }
}
