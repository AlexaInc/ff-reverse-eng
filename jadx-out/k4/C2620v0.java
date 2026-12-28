package k4;

/* renamed from: k4.v0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C2620v0 extends k4.AbstractC2467h0 {

    /* renamed from: f, reason: collision with root package name */
    static final k4.AbstractC2467h0 f27200f = new k4.C2620v0(new java.lang.Object[0], 0);

    /* renamed from: d, reason: collision with root package name */
    final transient java.lang.Object[] f27201d;

    /* renamed from: e, reason: collision with root package name */
    private final transient int f27202e;

    C2620v0(java.lang.Object[] objArr, int i9) {
        this.f27201d = objArr;
        this.f27202e = i9;
    }

    @Override // k4.AbstractC2467h0, k4.AbstractC2412c0
    final int b(java.lang.Object[] objArr, int i9) {
        java.lang.System.arraycopy(this.f27201d, 0, objArr, i9, this.f27202e);
        return i9 + this.f27202e;
    }

    @Override // k4.AbstractC2412c0
    final int c() {
        return this.f27202e;
    }

    @Override // k4.AbstractC2412c0
    final int d() {
        return 0;
    }

    @Override // k4.AbstractC2412c0
    final java.lang.Object[] e() {
        return this.f27201d;
    }

    @Override // java.util.List
    public final java.lang.Object get(int i9) {
        k4.r.a(i9, this.f27202e, "index");
        java.lang.Object obj = this.f27201d[i9];
        j$.util.Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f27202e;
    }
}
