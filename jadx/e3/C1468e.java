package e3;

/* renamed from: e3.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1468e {

    /* renamed from: c, reason: collision with root package name */
    private static final C1468e f18480c = new a().a();

    /* renamed from: a, reason: collision with root package name */
    private final long f18481a;

    /* renamed from: b, reason: collision with root package name */
    private final long f18482b;

    /* renamed from: e3.e$a */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private long f18483a = 0;

        /* renamed from: b, reason: collision with root package name */
        private long f18484b = 0;

        a() {
        }

        public C1468e a() {
            return new C1468e(this.f18483a, this.f18484b);
        }

        public a b(long j5) {
            this.f18483a = j5;
            return this;
        }

        public a c(long j5) {
            this.f18484b = j5;
            return this;
        }
    }

    C1468e(long j5, long j6) {
        this.f18481a = j5;
        this.f18482b = j6;
    }

    public static a c() {
        return new a();
    }

    public long a() {
        return this.f18481a;
    }

    public long b() {
        return this.f18482b;
    }
}
