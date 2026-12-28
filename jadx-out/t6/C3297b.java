package t6;

/* renamed from: t6.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C3297b {

    /* renamed from: f, reason: collision with root package name */
    private static final long f30825f = java.util.concurrent.TimeUnit.MINUTES.toMillis(5);

    /* renamed from: a, reason: collision with root package name */
    private final com.linecorp.linesdk.LineIdToken f30826a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f30827b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f30828c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.String f30829d;

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.String f30830e;

    /* renamed from: t6.b$b, reason: collision with other inner class name */
    public static final class C0384b {

        /* renamed from: a, reason: collision with root package name */
        private com.linecorp.linesdk.LineIdToken f30831a;

        /* renamed from: b, reason: collision with root package name */
        private java.lang.String f30832b;

        /* renamed from: c, reason: collision with root package name */
        private java.lang.String f30833c;

        /* renamed from: d, reason: collision with root package name */
        private java.lang.String f30834d;

        /* renamed from: e, reason: collision with root package name */
        private java.lang.String f30835e;

        public t6.C3297b f() {
            return new t6.C3297b(this);
        }

        public t6.C3297b.C0384b g(java.lang.String str) {
            this.f30834d = str;
            return this;
        }

        public t6.C3297b.C0384b h(java.lang.String str) {
            this.f30832b = str;
            return this;
        }

        public t6.C3297b.C0384b i(java.lang.String str) {
            this.f30835e = str;
            return this;
        }

        public t6.C3297b.C0384b j(java.lang.String str) {
            this.f30833c = str;
            return this;
        }

        public t6.C3297b.C0384b k(com.linecorp.linesdk.LineIdToken lineIdToken) {
            this.f30831a = lineIdToken;
            return this;
        }
    }

    private static void a(java.lang.String str, java.lang.Object obj, java.lang.Object obj2) {
        throw new java.lang.RuntimeException(str + " expected: " + obj + ", but received: " + obj2);
    }

    private void c() {
        java.lang.String i9 = this.f30826a.i();
        if (this.f30829d.equals(i9)) {
            return;
        }
        a("OpenId audience does not match.", this.f30829d, i9);
    }

    private void d() {
        java.lang.String n9 = this.f30826a.n();
        if (this.f30827b.equals(n9)) {
            return;
        }
        a("OpenId issuer does not match.", this.f30827b, n9);
    }

    private void e() {
        java.lang.String o9 = this.f30826a.o();
        java.lang.String str = this.f30830e;
        if (str == null && o9 == null) {
            return;
        }
        if (str == null || !str.equals(o9)) {
            a("OpenId nonce does not match.", this.f30830e, o9);
        }
    }

    private void f() {
        java.lang.String p9 = this.f30826a.p();
        java.lang.String str = this.f30828c;
        if (str == null || str.equals(p9)) {
            return;
        }
        a("OpenId subject does not match.", this.f30828c, p9);
    }

    private void g() {
        java.util.Date date = new java.util.Date();
        long time = this.f30826a.m().getTime();
        long time2 = date.getTime();
        long j9 = f30825f;
        if (time > time2 + j9) {
            throw new java.lang.RuntimeException("OpenId issuedAt is after current time: " + this.f30826a.m());
        }
        if (this.f30826a.l().getTime() >= date.getTime() - j9) {
            return;
        }
        throw new java.lang.RuntimeException("OpenId expiresAt is before current time: " + this.f30826a.l());
    }

    public void b() {
        d();
        f();
        c();
        e();
        g();
    }

    private C3297b(t6.C3297b.C0384b c0384b) {
        this.f30826a = c0384b.f30831a;
        this.f30827b = c0384b.f30832b;
        this.f30828c = c0384b.f30833c;
        this.f30829d = c0384b.f30834d;
        this.f30830e = c0384b.f30835e;
    }
}
