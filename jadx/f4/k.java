package f4;

import j$.util.Objects;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class k extends i {

    /* renamed from: f, reason: collision with root package name */
    static final i f18730f = new k(new Object[0], 0);

    /* renamed from: d, reason: collision with root package name */
    final transient Object[] f18731d;

    /* renamed from: e, reason: collision with root package name */
    private final transient int f18732e;

    k(Object[] objArr, int i5) {
        this.f18731d = objArr;
        this.f18732e = i5;
    }

    @Override // f4.d
    final Object[] b() {
        return this.f18731d;
    }

    @Override // f4.d
    final int c() {
        return 0;
    }

    @Override // f4.d
    final int d() {
        return this.f18732e;
    }

    @Override // f4.i, f4.d
    final int e(Object[] objArr, int i5) {
        Object[] objArr2 = this.f18731d;
        int i6 = this.f18732e;
        System.arraycopy(objArr2, 0, objArr, 0, i6);
        return i6;
    }

    @Override // java.util.List
    public final Object get(int i5) {
        s.b(i5, this.f18732e, "index");
        Object obj = this.f18731d[i5];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f18732e;
    }
}
