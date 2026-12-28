package g4;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class t extends q {

    /* renamed from: f, reason: collision with root package name */
    static final q f18971f = new t(new Object[0], 0);

    /* renamed from: d, reason: collision with root package name */
    final transient Object[] f18972d;

    /* renamed from: e, reason: collision with root package name */
    private final transient int f18973e;

    t(Object[] objArr, int i5) {
        this.f18972d = objArr;
        this.f18973e = i5;
    }

    @Override // g4.q, g4.n
    final int b(Object[] objArr, int i5) {
        System.arraycopy(this.f18972d, 0, objArr, 0, this.f18973e);
        return this.f18973e;
    }

    @Override // g4.n
    final int c() {
        return this.f18973e;
    }

    @Override // g4.n
    final int d() {
        return 0;
    }

    @Override // g4.n
    final Object[] e() {
        return this.f18972d;
    }

    @Override // java.util.List
    public final Object get(int i5) {
        j.a(i5, this.f18973e, "index");
        Object obj = this.f18972d[i5];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f18973e;
    }
}
