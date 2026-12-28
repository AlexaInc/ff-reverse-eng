package e3;

/* renamed from: e3.f, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1930f {

    /* renamed from: c, reason: collision with root package name */
    private static final e3.C1930f f23530c = new e3.C1930f.a().a();

    /* renamed from: a, reason: collision with root package name */
    private final long f23531a;

    /* renamed from: b, reason: collision with root package name */
    private final long f23532b;

    /* renamed from: e3.f$a */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private long f23533a = 0;

        /* renamed from: b, reason: collision with root package name */
        private long f23534b = 0;

        a() {
        }

        public e3.C1930f a() {
            return new e3.C1930f(this.f23533a, this.f23534b);
        }

        public e3.C1930f.a b(long j9) {
            this.f23534b = j9;
            return this;
        }

        public e3.C1930f.a c(long j9) {
            this.f23533a = j9;
            return this;
        }
    }

    C1930f(long j9, long j10) {
        this.f23531a = j9;
        this.f23532b = j10;
    }

    public static e3.C1930f.a c() {
        return new e3.C1930f.a();
    }

    public long a() {
        return this.f23532b;
    }

    public long b() {
        return this.f23531a;
    }
}
