package i4;

/* loaded from: /home/user/ff_apk/classes.dex */
final class o extends i4.n {

    /* renamed from: e, reason: collision with root package name */
    static final i4.n f24904e = new i4.o(new java.lang.Object[0], 0);

    /* renamed from: c, reason: collision with root package name */
    final transient java.lang.Object[] f24905c;

    /* renamed from: d, reason: collision with root package name */
    private final transient int f24906d;

    o(java.lang.Object[] objArr, int i9) {
        this.f24905c = objArr;
        this.f24906d = i9;
    }

    @Override // i4.k
    final java.lang.Object[] b() {
        return this.f24905c;
    }

    @Override // i4.k
    final int c() {
        return 0;
    }

    @Override // i4.k
    final int d() {
        return this.f24906d;
    }

    @Override // i4.k
    final boolean f() {
        return false;
    }

    @Override // i4.n, i4.k
    final int g(java.lang.Object[] objArr, int i9) {
        java.lang.System.arraycopy(this.f24905c, 0, objArr, 0, this.f24906d);
        return this.f24906d;
    }

    @Override // java.util.List
    public final java.lang.Object get(int i9) {
        i4.h.a(i9, this.f24906d, "index");
        return this.f24905c[i9];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f24906d;
    }
}
