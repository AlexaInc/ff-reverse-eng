package com.google.common.collect;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class x extends k {

    /* renamed from: c, reason: collision with root package name */
    final transient Object f18355c;

    x(Object obj) {
        this.f18355c = X4.h.h(obj);
    }

    @Override // com.google.common.collect.h
    int b(Object[] objArr, int i5) {
        objArr[i5] = this.f18355c;
        return i5 + 1;
    }

    @Override // com.google.common.collect.h, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return this.f18355c.equals(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: f */
    public z iterator() {
        return l.b(this.f18355c);
    }

    @Override // com.google.common.collect.k, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f18355c.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        String obj = this.f18355c.toString();
        StringBuilder sb = new StringBuilder(String.valueOf(obj).length() + 2);
        sb.append('[');
        sb.append(obj);
        sb.append(']');
        return sb.toString();
    }
}
