package e3;

/* renamed from: e3.f, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1469f {

    /* renamed from: c, reason: collision with root package name */
    private static final C1469f f18485c = new a().a();

    /* renamed from: a, reason: collision with root package name */
    private final long f18486a;

    /* renamed from: b, reason: collision with root package name */
    private final long f18487b;

    /* renamed from: e3.f$a */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private long f18488a = 0;

        /* renamed from: b, reason: collision with root package name */
        private long f18489b = 0;

        a() {
        }

        public C1469f a() {
            return new C1469f(this.f18488a, this.f18489b);
        }

        public a b(long j5) {
            this.f18489b = j5;
            return this;
        }

        public a c(long j5) {
            this.f18488a = j5;
            return this;
        }
    }

    C1469f(long j5, long j6) {
        this.f18486a = j5;
        this.f18487b = j6;
    }

    public static a c() {
        return new a();
    }

    public long a() {
        return this.f18487b;
    }

    public long b() {
        return this.f18486a;
    }
}
