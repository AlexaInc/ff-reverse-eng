package com.google.common.collect;

/* loaded from: /home/user/ff_apk/classes.dex */
class t extends com.google.common.collect.i {

    /* renamed from: e, reason: collision with root package name */
    static final com.google.common.collect.i f21409e = new com.google.common.collect.t(new java.lang.Object[0], 0);

    /* renamed from: c, reason: collision with root package name */
    final transient java.lang.Object[] f21410c;

    /* renamed from: d, reason: collision with root package name */
    private final transient int f21411d;

    t(java.lang.Object[] objArr, int i9) {
        this.f21410c = objArr;
        this.f21411d = i9;
    }

    @Override // com.google.common.collect.i, com.google.common.collect.h
    int b(java.lang.Object[] objArr, int i9) {
        java.lang.System.arraycopy(this.f21410c, 0, objArr, i9, this.f21411d);
        return i9 + this.f21411d;
    }

    @Override // com.google.common.collect.h
    java.lang.Object[] c() {
        return this.f21410c;
    }

    @Override // com.google.common.collect.h
    int d() {
        return this.f21411d;
    }

    @Override // com.google.common.collect.h
    int e() {
        return 0;
    }

    @Override // java.util.List
    public java.lang.Object get(int i9) {
        X4.h.f(i9, this.f21411d);
        java.lang.Object obj = this.f21410c[i9];
        j$.util.Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f21411d;
    }
}
