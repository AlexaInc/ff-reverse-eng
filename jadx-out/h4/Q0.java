package h4;

/* loaded from: /home/user/ff_apk/classes.dex */
final class Q0 extends h4.P0 {

    /* renamed from: f, reason: collision with root package name */
    static final h4.P0 f24410f = new h4.Q0(new java.lang.Object[0], 0);

    /* renamed from: d, reason: collision with root package name */
    final transient java.lang.Object[] f24411d;

    /* renamed from: e, reason: collision with root package name */
    private final transient int f24412e;

    Q0(java.lang.Object[] objArr, int i9) {
        this.f24411d = objArr;
        this.f24412e = i9;
    }

    @Override // h4.P0, h4.L0
    final int b(java.lang.Object[] objArr, int i9) {
        java.lang.System.arraycopy(this.f24411d, 0, objArr, 0, this.f24412e);
        return this.f24412e;
    }

    @Override // h4.L0
    final int c() {
        return this.f24412e;
    }

    @Override // h4.L0
    final int d() {
        return 0;
    }

    @Override // h4.L0
    final java.lang.Object[] e() {
        return this.f24411d;
    }

    @Override // java.util.List
    public final java.lang.Object get(int i9) {
        h4.D0.a(i9, this.f24412e, "index");
        java.lang.Object obj = this.f24411d[i9];
        j$.util.Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f24412e;
    }
}
