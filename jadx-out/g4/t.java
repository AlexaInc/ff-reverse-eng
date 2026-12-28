package g4;

/* loaded from: /home/user/ff_apk/classes.dex */
final class t extends g4.q {

    /* renamed from: f, reason: collision with root package name */
    static final g4.q f24171f = new g4.t(new java.lang.Object[0], 0);

    /* renamed from: d, reason: collision with root package name */
    final transient java.lang.Object[] f24172d;

    /* renamed from: e, reason: collision with root package name */
    private final transient int f24173e;

    t(java.lang.Object[] objArr, int i9) {
        this.f24172d = objArr;
        this.f24173e = i9;
    }

    @Override // g4.q, g4.n
    final int b(java.lang.Object[] objArr, int i9) {
        java.lang.System.arraycopy(this.f24172d, 0, objArr, 0, this.f24173e);
        return this.f24173e;
    }

    @Override // g4.n
    final int c() {
        return this.f24173e;
    }

    @Override // g4.n
    final int d() {
        return 0;
    }

    @Override // g4.n
    final java.lang.Object[] e() {
        return this.f24172d;
    }

    @Override // java.util.List
    public final java.lang.Object get(int i9) {
        g4.j.a(i9, this.f24173e, "index");
        java.lang.Object obj = this.f24172d[i9];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f24173e;
    }
}
