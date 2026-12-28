package com.google.common.collect;

import j$.util.Objects;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class t extends i {

    /* renamed from: e, reason: collision with root package name */
    static final i f18326e = new t(new Object[0], 0);

    /* renamed from: c, reason: collision with root package name */
    final transient Object[] f18327c;

    /* renamed from: d, reason: collision with root package name */
    private final transient int f18328d;

    t(Object[] objArr, int i5) {
        this.f18327c = objArr;
        this.f18328d = i5;
    }

    @Override // com.google.common.collect.i, com.google.common.collect.h
    int b(Object[] objArr, int i5) {
        System.arraycopy(this.f18327c, 0, objArr, i5, this.f18328d);
        return i5 + this.f18328d;
    }

    @Override // com.google.common.collect.h
    Object[] c() {
        return this.f18327c;
    }

    @Override // com.google.common.collect.h
    int d() {
        return this.f18328d;
    }

    @Override // com.google.common.collect.h
    int e() {
        return 0;
    }

    @Override // java.util.List
    public Object get(int i5) {
        X4.h.f(i5, this.f18328d);
        Object obj = this.f18327c[i5];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f18328d;
    }
}
