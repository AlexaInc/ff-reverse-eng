package com.google.common.collect;

/* loaded from: /home/user/ff_apk/classes.dex */
final class x extends com.google.common.collect.k {

    /* renamed from: c, reason: collision with root package name */
    final transient java.lang.Object f21438c;

    x(java.lang.Object obj) {
        this.f21438c = X4.h.h(obj);
    }

    @Override // com.google.common.collect.h
    int b(java.lang.Object[] objArr, int i9) {
        objArr[i9] = this.f21438c;
        return i9 + 1;
    }

    @Override // com.google.common.collect.h, java.util.AbstractCollection, java.util.Collection
    public boolean contains(java.lang.Object obj) {
        return this.f21438c.equals(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: f */
    public com.google.common.collect.z iterator() {
        return com.google.common.collect.l.b(this.f21438c);
    }

    @Override // com.google.common.collect.k, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f21438c.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public java.lang.String toString() {
        java.lang.String obj = this.f21438c.toString();
        java.lang.StringBuilder sb = new java.lang.StringBuilder(java.lang.String.valueOf(obj).length() + 2);
        sb.append('[');
        sb.append(obj);
        sb.append(']');
        return sb.toString();
    }
}
