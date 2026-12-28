package com.google.common.collect;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class v extends k {

    /* renamed from: h, reason: collision with root package name */
    private static final Object[] f18343h;

    /* renamed from: i, reason: collision with root package name */
    static final v f18344i;

    /* renamed from: c, reason: collision with root package name */
    final transient Object[] f18345c;

    /* renamed from: d, reason: collision with root package name */
    private final transient int f18346d;

    /* renamed from: e, reason: collision with root package name */
    final transient Object[] f18347e;

    /* renamed from: f, reason: collision with root package name */
    private final transient int f18348f;

    /* renamed from: g, reason: collision with root package name */
    private final transient int f18349g;

    static {
        Object[] objArr = new Object[0];
        f18343h = objArr;
        f18344i = new v(objArr, 0, objArr, 0, 0);
    }

    v(Object[] objArr, int i5, Object[] objArr2, int i6, int i7) {
        this.f18345c = objArr;
        this.f18346d = i5;
        this.f18347e = objArr2;
        this.f18348f = i6;
        this.f18349g = i7;
    }

    @Override // com.google.common.collect.h
    int b(Object[] objArr, int i5) {
        System.arraycopy(this.f18345c, 0, objArr, i5, this.f18349g);
        return i5 + this.f18349g;
    }

    @Override // com.google.common.collect.h
    Object[] c() {
        return this.f18345c;
    }

    @Override // com.google.common.collect.h, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        Object[] objArr = this.f18347e;
        if (obj == null || objArr.length == 0) {
            return false;
        }
        int b5 = g.b(obj);
        while (true) {
            int i5 = b5 & this.f18348f;
            Object obj2 = objArr[i5];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            b5 = i5 + 1;
        }
    }

    @Override // com.google.common.collect.h
    int d() {
        return this.f18349g;
    }

    @Override // com.google.common.collect.h
    int e() {
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: f */
    public z iterator() {
        return g().iterator();
    }

    @Override // com.google.common.collect.k, java.util.Collection, java.util.Set
    public int hashCode() {
        return this.f18346d;
    }

    @Override // com.google.common.collect.k
    i l() {
        return i.h(this.f18345c, this.f18349g);
    }

    @Override // com.google.common.collect.k
    boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f18349g;
    }
}
