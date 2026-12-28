package l4;

/* loaded from: /home/user/ff_apk/classes.dex */
final class S5 extends l4.N5 {

    /* renamed from: e, reason: collision with root package name */
    static final l4.N5 f28001e = new l4.S5(new java.lang.Object[0], 0);

    /* renamed from: c, reason: collision with root package name */
    final transient java.lang.Object[] f28002c;

    /* renamed from: d, reason: collision with root package name */
    private final transient int f28003d;

    S5(java.lang.Object[] objArr, int i9) {
        this.f28002c = objArr;
        this.f28003d = i9;
    }

    @Override // l4.N5, l4.M4
    final int b(java.lang.Object[] objArr, int i9) {
        java.lang.System.arraycopy(this.f28002c, 0, objArr, 0, this.f28003d);
        return this.f28003d;
    }

    @Override // l4.M4
    final int c() {
        return this.f28003d;
    }

    @Override // l4.M4
    final int d() {
        return 0;
    }

    @Override // l4.M4
    final java.lang.Object[] e() {
        return this.f28002c;
    }

    @Override // java.util.List
    public final java.lang.Object get(int i9) {
        l4.G1.a(i9, this.f28003d, "index");
        java.lang.Object obj = this.f28002c[i9];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f28003d;
    }
}
