package i4;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class o extends n {

    /* renamed from: e, reason: collision with root package name */
    static final n f19372e = new o(new Object[0], 0);

    /* renamed from: c, reason: collision with root package name */
    final transient Object[] f19373c;

    /* renamed from: d, reason: collision with root package name */
    private final transient int f19374d;

    o(Object[] objArr, int i5) {
        this.f19373c = objArr;
        this.f19374d = i5;
    }

    @Override // i4.k
    final Object[] b() {
        return this.f19373c;
    }

    @Override // i4.k
    final int c() {
        return 0;
    }

    @Override // i4.k
    final int d() {
        return this.f19374d;
    }

    @Override // i4.k
    final boolean f() {
        return false;
    }

    @Override // i4.n, i4.k
    final int g(Object[] objArr, int i5) {
        System.arraycopy(this.f19373c, 0, objArr, 0, this.f19374d);
        return this.f19374d;
    }

    @Override // java.util.List
    public final Object get(int i5) {
        h.a(i5, this.f19374d, "index");
        return this.f19373c[i5];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f19374d;
    }
}
