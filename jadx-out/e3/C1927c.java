package e3;

/* renamed from: e3.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1927c {

    /* renamed from: c, reason: collision with root package name */
    private static final e3.C1927c f23506c = new e3.C1927c.a().a();

    /* renamed from: a, reason: collision with root package name */
    private final long f23507a;

    /* renamed from: b, reason: collision with root package name */
    private final e3.C1927c.b f23508b;

    /* renamed from: e3.c$a */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private long f23509a = 0;

        /* renamed from: b, reason: collision with root package name */
        private e3.C1927c.b f23510b = e3.C1927c.b.REASON_UNKNOWN;

        a() {
        }

        public e3.C1927c a() {
            return new e3.C1927c(this.f23509a, this.f23510b);
        }

        public e3.C1927c.a b(long j9) {
            this.f23509a = j9;
            return this;
        }

        public e3.C1927c.a c(e3.C1927c.b bVar) {
            this.f23510b = bVar;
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
        private final int f23519a;

        b(int i9) {
            this.f23519a = i9;
        }

        @Override // J5.c
        public int getNumber() {
            return this.f23519a;
        }
    }

    C1927c(long j9, e3.C1927c.b bVar) {
        this.f23507a = j9;
        this.f23508b = bVar;
    }

    public static e3.C1927c.a c() {
        return new e3.C1927c.a();
    }

    public long a() {
        return this.f23507a;
    }

    public e3.C1927c.b b() {
        return this.f23508b;
    }
}
