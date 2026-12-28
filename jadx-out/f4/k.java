package f4;

/* loaded from: /home/user/ff_apk/classes.dex */
final class k extends f4.i {

    /* renamed from: f, reason: collision with root package name */
    static final f4.i f23887f = new f4.k(new java.lang.Object[0], 0);

    /* renamed from: d, reason: collision with root package name */
    final transient java.lang.Object[] f23888d;

    /* renamed from: e, reason: collision with root package name */
    private final transient int f23889e;

    k(java.lang.Object[] objArr, int i9) {
        this.f23888d = objArr;
        this.f23889e = i9;
    }

    @Override // f4.d
    final java.lang.Object[] b() {
        return this.f23888d;
    }

    @Override // f4.d
    final int c() {
        return 0;
    }

    @Override // f4.d
    final int d() {
        return this.f23889e;
    }

    @Override // f4.i, f4.d
    final int e(java.lang.Object[] objArr, int i9) {
        java.lang.Object[] objArr2 = this.f23888d;
        int i10 = this.f23889e;
        java.lang.System.arraycopy(objArr2, 0, objArr, 0, i10);
        return i10;
    }

    @Override // java.util.List
    public final java.lang.Object get(int i9) {
        f4.s.b(i9, this.f23889e, "index");
        java.lang.Object obj = this.f23888d[i9];
        j$.util.Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f23889e;
    }
}
