package e3;

/* renamed from: e3.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1465b {

    /* renamed from: b, reason: collision with root package name */
    private static final C1465b f18458b = new a().a();

    /* renamed from: a, reason: collision with root package name */
    private final C1468e f18459a;

    /* renamed from: e3.b$a */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private C1468e f18460a = null;

        a() {
        }

        public C1465b a() {
            return new C1465b(this.f18460a);
        }

        public a b(C1468e c1468e) {
            this.f18460a = c1468e;
            return this;
        }
    }

    C1465b(C1468e c1468e) {
        this.f18459a = c1468e;
    }

    public static a b() {
        return new a();
    }

    public C1468e a() {
        return this.f18459a;
    }
}
