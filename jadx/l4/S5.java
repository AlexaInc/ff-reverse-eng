package l4;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class S5 extends N5 {

    /* renamed from: e, reason: collision with root package name */
    static final N5 f21186e = new S5(new Object[0], 0);

    /* renamed from: c, reason: collision with root package name */
    final transient Object[] f21187c;

    /* renamed from: d, reason: collision with root package name */
    private final transient int f21188d;

    S5(Object[] objArr, int i5) {
        this.f21187c = objArr;
        this.f21188d = i5;
    }

    @Override // l4.N5, l4.M4
    final int b(Object[] objArr, int i5) {
        System.arraycopy(this.f21187c, 0, objArr, 0, this.f21188d);
        return this.f21188d;
    }

    @Override // l4.M4
    final int c() {
        return this.f21188d;
    }

    @Override // l4.M4
    final int d() {
        return 0;
    }

    @Override // l4.M4
    final Object[] e() {
        return this.f21187c;
    }

    @Override // java.util.List
    public final Object get(int i5) {
        G1.a(i5, this.f21188d, "index");
        Object obj = this.f21187c[i5];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f21188d;
    }
}
