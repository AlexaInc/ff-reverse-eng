package j4;

/* renamed from: j4.l, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C2349l extends j4.AbstractC2343f {

    /* renamed from: f, reason: collision with root package name */
    static final j4.AbstractC2343f f26050f = new j4.C2349l(new java.lang.Object[0], 0);

    /* renamed from: d, reason: collision with root package name */
    final transient java.lang.Object[] f26051d;

    /* renamed from: e, reason: collision with root package name */
    private final transient int f26052e;

    C2349l(java.lang.Object[] objArr, int i9) {
        this.f26051d = objArr;
        this.f26052e = i9;
    }

    @Override // j4.AbstractC2343f, j4.AbstractC2340c
    final int b(java.lang.Object[] objArr, int i9) {
        java.lang.System.arraycopy(this.f26051d, 0, objArr, 0, this.f26052e);
        return this.f26052e;
    }

    @Override // j4.AbstractC2340c
    final int c() {
        return this.f26052e;
    }

    @Override // j4.AbstractC2340c
    final int d() {
        return 0;
    }

    @Override // j4.AbstractC2340c
    final java.lang.Object[] e() {
        return this.f26051d;
    }

    @Override // java.util.List
    public final java.lang.Object get(int i9) {
        j4.U.a(i9, this.f26052e, "index");
        java.lang.Object obj = this.f26051d[i9];
        j$.util.Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f26052e;
    }
}
