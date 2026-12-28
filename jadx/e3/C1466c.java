package e3;

/* renamed from: e3.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1466c {

    /* renamed from: c, reason: collision with root package name */
    private static final C1466c f18461c = new a().a();

    /* renamed from: a, reason: collision with root package name */
    private final long f18462a;

    /* renamed from: b, reason: collision with root package name */
    private final b f18463b;

    /* renamed from: e3.c$a */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private long f18464a = 0;

        /* renamed from: b, reason: collision with root package name */
        private b f18465b = b.REASON_UNKNOWN;

        a() {
        }

        public C1466c a() {
            return new C1466c(this.f18464a, this.f18465b);
        }

        public a b(long j5) {
            this.f18464a = j5;
            return this;
        }

        public a c(b bVar) {
            this.f18465b = bVar;
            return this;
        }
    }

    /* renamed from: e3.c$b */
    public enum b implements J5.c {
        REASON_UNKNOWN(0),
        MESSAGE_TOO_OLD(1),
        CACHE_FULL(2),
        PAYLOAD_TOO_BIG(3),
        MAX_RETRIES_REACHED(4),
        INVALID_PAYLOD(5),
        SERVER_ERROR(6);


        /* renamed from: a, reason: collision with root package name */
        private final int f18474a;

        b(int i5) {
            this.f18474a = i5;
        }

        public int getNumber() {
            return this.f18474a;
        }
    }

    C1466c(long j5, b bVar) {
        this.f18462a = j5;
        this.f18463b = bVar;
    }

    public static a c() {
        return new a();
    }

    public long a() {
        return this.f18462a;
    }

    public b b() {
        return this.f18463b;
    }
}
