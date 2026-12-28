package e3;

/* renamed from: e3.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1928d {

    /* renamed from: c, reason: collision with root package name */
    private static final e3.C1928d f23520c = new e3.C1928d.a().a();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f23521a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.List f23522b;

    /* renamed from: e3.d$a */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.String f23523a = "";

        /* renamed from: b, reason: collision with root package name */
        private java.util.List f23524b = new java.util.ArrayList();

        a() {
        }

        public e3.C1928d a() {
            return new e3.C1928d(this.f23523a, j$.util.DesugarCollections.unmodifiableList(this.f23524b));
        }

        public e3.C1928d.a b(java.util.List list) {
            this.f23524b = list;
            return this;
        }

        public e3.C1928d.a c(java.lang.String str) {
            this.f23523a = str;
            return this;
        }
    }

    C1928d(java.lang.String str, java.util.List list) {
        this.f23521a = str;
        this.f23522b = list;
    }

    public static e3.C1928d.a c() {
        return new e3.C1928d.a();
    }

    public java.util.List a() {
        return this.f23522b;
    }

    public java.lang.String b() {
        return this.f23521a;
    }
}
