package g4;

/* loaded from: /home/user/ff_apk/classes.dex */
final class u extends g4.r {

    /* renamed from: h, reason: collision with root package name */
    private static final java.lang.Object[] f24174h;

    /* renamed from: i, reason: collision with root package name */
    static final g4.u f24175i;

    /* renamed from: c, reason: collision with root package name */
    final transient java.lang.Object[] f24176c;

    /* renamed from: d, reason: collision with root package name */
    private final transient int f24177d;

    /* renamed from: e, reason: collision with root package name */
    final transient java.lang.Object[] f24178e;

    /* renamed from: f, reason: collision with root package name */
    private final transient int f24179f;

    /* renamed from: g, reason: collision with root package name */
    private final transient int f24180g;

    static {
        java.lang.Object[] objArr = new java.lang.Object[0];
        f24174h = objArr;
        f24175i = new g4.u(objArr, 0, objArr, 0, 0);
    }

    u(java.lang.Object[] objArr, int i9, java.lang.Object[] objArr2, int i10, int i11) {
        this.f24176c = objArr;
        this.f24177d = i9;
        this.f24178e = objArr2;
        this.f24179f = i10;
        this.f24180g = i11;
    }

    @Override // g4.n
    final int b(java.lang.Object[] objArr, int i9) {
        java.lang.System.arraycopy(this.f24176c, 0, objArr, 0, this.f24180g);
        return this.f24180g;
    }

    @Override // g4.n
    final int c() {
        return this.f24180g;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(java.lang.Object obj) {
        java.lang.Object[] objArr = this.f24178e;
        if (obj == null || objArr.length == 0) {
            return false;
        }
        int a9 = g4.m.a(obj.hashCode());
        while (true) {
            int i9 = a9 & this.f24179f;
            java.lang.Object obj2 = objArr[i9];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            a9 = i9 + 1;
        }
    }

    @Override // g4.n
    final int d() {
        return 0;
    }

    @Override // g4.n
    final java.lang.Object[] e() {
        return this.f24176c;
    }

    @Override // g4.r
    final g4.q h() {
        return g4.q.g(this.f24176c, this.f24180g);
    }

    @Override // g4.r, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f24177d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ java.util.Iterator iterator() {
        return g().listIterator(0);
    }

    @Override // g4.r
    final boolean k() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f24180g;
    }
}
