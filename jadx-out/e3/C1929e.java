package e3;

/* renamed from: e3.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1929e {

    /* renamed from: c, reason: collision with root package name */
    private static final e3.C1929e f23525c = new e3.C1929e.a().a();

    /* renamed from: a, reason: collision with root package name */
    private final long f23526a;

    /* renamed from: b, reason: collision with root package name */
    private final long f23527b;

    /* renamed from: e3.e$a */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private long f23528a = 0;

        /* renamed from: b, reason: collision with root package name */
        private long f23529b = 0;

        a() {
        }

        public e3.C1929e a() {
            return new e3.C1929e(this.f23528a, this.f23529b);
        }

        public e3.C1929e.a b(long j9) {
            this.f23528a = j9;
            return this;
        }

        public e3.C1929e.a c(long j9) {
            this.f23529b = j9;
            return this;
        }
    }

    C1929e(long j9, long j10) {
        this.f23526a = j9;
        this.f23527b = j10;
    }

    public static e3.C1929e.a c() {
        return new e3.C1929e.a();
    }

    public long a() {
        return this.f23526a;
    }

    public long b() {
        return this.f23527b;
    }
}
