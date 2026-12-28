package e3;

/* renamed from: e3.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1925a {

    /* renamed from: e, reason: collision with root package name */
    private static final e3.C1925a f23494e = new e3.C1925a.C0298a().b();

    /* renamed from: a, reason: collision with root package name */
    private final e3.C1930f f23495a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.List f23496b;

    /* renamed from: c, reason: collision with root package name */
    private final e3.C1926b f23497c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.String f23498d;

    /* renamed from: e3.a$a, reason: collision with other inner class name */
    public static final class C0298a {

        /* renamed from: a, reason: collision with root package name */
        private e3.C1930f f23499a = null;

        /* renamed from: b, reason: collision with root package name */
        private java.util.List f23500b = new java.util.ArrayList();

        /* renamed from: c, reason: collision with root package name */
        private e3.C1926b f23501c = null;

        /* renamed from: d, reason: collision with root package name */
        private java.lang.String f23502d = "";

        C0298a() {
        }

        public e3.C1925a.C0298a a(e3.C1928d c1928d) {
            this.f23500b.add(c1928d);
            return this;
        }

        public e3.C1925a b() {
            return new e3.C1925a(this.f23499a, j$.util.DesugarCollections.unmodifiableList(this.f23500b), this.f23501c, this.f23502d);
        }

        public e3.C1925a.C0298a c(java.lang.String str) {
            this.f23502d = str;
            return this;
        }

        public e3.C1925a.C0298a d(e3.C1926b c1926b) {
            this.f23501c = c1926b;
            return this;
        }

        public e3.C1925a.C0298a e(e3.C1930f c1930f) {
            this.f23499a = c1930f;
            return this;
        }
    }

    C1925a(e3.C1930f c1930f, java.util.List list, e3.C1926b c1926b, java.lang.String str) {
        this.f23495a = c1930f;
        this.f23496b = list;
        this.f23497c = c1926b;
        this.f23498d = str;
    }

    public static e3.C1925a.C0298a e() {
        return new e3.C1925a.C0298a();
    }

    public java.lang.String a() {
        return this.f23498d;
    }

    public e3.C1926b b() {
        return this.f23497c;
    }

    public java.util.List c() {
        return this.f23496b;
    }

    public e3.C1930f d() {
        return this.f23495a;
    }

    public byte[] f() {
        return b3.m.a(this);
    }
}
