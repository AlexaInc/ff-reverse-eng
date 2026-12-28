package com.google.common.collect;

/* loaded from: /home/user/ff_apk/classes.dex */
final class v extends com.google.common.collect.k {

    /* renamed from: h, reason: collision with root package name */
    private static final java.lang.Object[] f21426h;

    /* renamed from: i, reason: collision with root package name */
    static final com.google.common.collect.v f21427i;

    /* renamed from: c, reason: collision with root package name */
    final transient java.lang.Object[] f21428c;

    /* renamed from: d, reason: collision with root package name */
    private final transient int f21429d;

    /* renamed from: e, reason: collision with root package name */
    final transient java.lang.Object[] f21430e;

    /* renamed from: f, reason: collision with root package name */
    private final transient int f21431f;

    /* renamed from: g, reason: collision with root package name */
    private final transient int f21432g;

    static {
        java.lang.Object[] objArr = new java.lang.Object[0];
        f21426h = objArr;
        f21427i = new com.google.common.collect.v(objArr, 0, objArr, 0, 0);
    }

    v(java.lang.Object[] objArr, int i9, java.lang.Object[] objArr2, int i10, int i11) {
        this.f21428c = objArr;
        this.f21429d = i9;
        this.f21430e = objArr2;
        this.f21431f = i10;
        this.f21432g = i11;
    }

    @Override // com.google.common.collect.h
    int b(java.lang.Object[] objArr, int i9) {
        java.lang.System.arraycopy(this.f21428c, 0, objArr, i9, this.f21432g);
        return i9 + this.f21432g;
    }

    @Override // com.google.common.collect.h
    java.lang.Object[] c() {
        return this.f21428c;
    }

    @Override // com.google.common.collect.h, java.util.AbstractCollection, java.util.Collection
    public boolean contains(java.lang.Object obj) {
        java.lang.Object[] objArr = this.f21430e;
        if (obj == null || objArr.length == 0) {
            return false;
        }
        int b9 = com.google.common.collect.g.b(obj);
        while (true) {
            int i9 = b9 & this.f21431f;
            java.lang.Object obj2 = objArr[i9];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            b9 = i9 + 1;
        }
    }

    @Override // com.google.common.collect.h
    int d() {
        return this.f21432g;
    }

    @Override // com.google.common.collect.h
    int e() {
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: f */
    public com.google.common.collect.z iterator() {
        return g().iterator();
    }

    @Override // com.google.common.collect.k, java.util.Collection, java.util.Set
    public int hashCode() {
        return this.f21429d;
    }

    @Override // com.google.common.collect.k
    com.google.common.collect.i l() {
        return com.google.common.collect.i.h(this.f21428c, this.f21432g);
    }

    @Override // com.google.common.collect.k
    boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f21432g;
    }
}
