package Q5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class a {

    /* renamed from: p, reason: collision with root package name */
    private static final Q5.a f3548p = new Q5.a.C0065a().a();

    /* renamed from: a, reason: collision with root package name */
    private final long f3549a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f3550b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f3551c;

    /* renamed from: d, reason: collision with root package name */
    private final Q5.a.c f3552d;

    /* renamed from: e, reason: collision with root package name */
    private final Q5.a.d f3553e;

    /* renamed from: f, reason: collision with root package name */
    private final java.lang.String f3554f;

    /* renamed from: g, reason: collision with root package name */
    private final java.lang.String f3555g;

    /* renamed from: h, reason: collision with root package name */
    private final int f3556h;

    /* renamed from: i, reason: collision with root package name */
    private final int f3557i;

    /* renamed from: j, reason: collision with root package name */
    private final java.lang.String f3558j;

    /* renamed from: k, reason: collision with root package name */
    private final long f3559k;

    /* renamed from: l, reason: collision with root package name */
    private final Q5.a.b f3560l;

    /* renamed from: m, reason: collision with root package name */
    private final java.lang.String f3561m;

    /* renamed from: n, reason: collision with root package name */
    private final long f3562n;

    /* renamed from: o, reason: collision with root package name */
    private final java.lang.String f3563o;

    /* renamed from: Q5.a$a, reason: collision with other inner class name */
    public static final class C0065a {

        /* renamed from: a, reason: collision with root package name */
        private long f3564a = 0;

        /* renamed from: b, reason: collision with root package name */
        private java.lang.String f3565b = "";

        /* renamed from: c, reason: collision with root package name */
        private java.lang.String f3566c = "";

        /* renamed from: d, reason: collision with root package name */
        private Q5.a.c f3567d = Q5.a.c.UNKNOWN;

        /* renamed from: e, reason: collision with root package name */
        private Q5.a.d f3568e = Q5.a.d.UNKNOWN_OS;

        /* renamed from: f, reason: collision with root package name */
        private java.lang.String f3569f = "";

        /* renamed from: g, reason: collision with root package name */
        private java.lang.String f3570g = "";

        /* renamed from: h, reason: collision with root package name */
        private int f3571h = 0;

        /* renamed from: i, reason: collision with root package name */
        private int f3572i = 0;

        /* renamed from: j, reason: collision with root package name */
        private java.lang.String f3573j = "";

        /* renamed from: k, reason: collision with root package name */
        private long f3574k = 0;

        /* renamed from: l, reason: collision with root package name */
        private Q5.a.b f3575l = Q5.a.b.UNKNOWN_EVENT;

        /* renamed from: m, reason: collision with root package name */
        private java.lang.String f3576m = "";

        /* renamed from: n, reason: collision with root package name */
        private long f3577n = 0;

        /* renamed from: o, reason: collision with root package name */
        private java.lang.String f3578o = "";

        C0065a() {
        }

        public Q5.a a() {
            return new Q5.a(this.f3564a, this.f3565b, this.f3566c, this.f3567d, this.f3568e, this.f3569f, this.f3570g, this.f3571h, this.f3572i, this.f3573j, this.f3574k, this.f3575l, this.f3576m, this.f3577n, this.f3578o);
        }

        public Q5.a.C0065a b(java.lang.String str) {
            this.f3576m = str;
            return this;
        }

        public Q5.a.C0065a c(java.lang.String str) {
            this.f3570g = str;
            return this;
        }

        public Q5.a.C0065a d(java.lang.String str) {
            this.f3578o = str;
            return this;
        }

        public Q5.a.C0065a e(Q5.a.b bVar) {
            this.f3575l = bVar;
            return this;
        }

        public Q5.a.C0065a f(java.lang.String str) {
            this.f3566c = str;
            return this;
        }

        public Q5.a.C0065a g(java.lang.String str) {
            this.f3565b = str;
            return this;
        }

        public Q5.a.C0065a h(Q5.a.c cVar) {
            this.f3567d = cVar;
            return this;
        }

        public Q5.a.C0065a i(java.lang.String str) {
            this.f3569f = str;
            return this;
        }

        public Q5.a.C0065a j(int i9) {
            this.f3571h = i9;
            return this;
        }

        public Q5.a.C0065a k(long j9) {
            this.f3564a = j9;
            return this;
        }

        public Q5.a.C0065a l(Q5.a.d dVar) {
            this.f3568e = dVar;
            return this;
        }

        public Q5.a.C0065a m(java.lang.String str) {
            this.f3573j = str;
            return this;
        }

        public Q5.a.C0065a n(int i9) {
            this.f3572i = i9;
            return this;
        }
    }

    public enum b implements J5.c {
        UNKNOWN_EVENT(0),
        MESSAGE_DELIVERED(1),
        MESSAGE_OPEN(2);


        /* renamed from: a, reason: collision with root package name */
        private final int f3583a;

        b(int i9) {
            this.f3583a = i9;
        }

        @Override // J5.c
        public int getNumber() {
            return this.f3583a;
        }
    }

    public enum c implements J5.c {
        UNKNOWN(0),
        DATA_MESSAGE(1),
        TOPIC(2),
        DISPLAY_NOTIFICATION(3);


        /* renamed from: a, reason: collision with root package name */
        private final int f3589a;

        c(int i9) {
            this.f3589a = i9;
        }

        @Override // J5.c
        public int getNumber() {
            return this.f3589a;
        }
    }

    public enum d implements J5.c {
        UNKNOWN_OS(0),
        ANDROID(1),
        IOS(2),
        WEB(3);


        /* renamed from: a, reason: collision with root package name */
        private final int f3595a;

        d(int i9) {
            this.f3595a = i9;
        }

        @Override // J5.c
        public int getNumber() {
            return this.f3595a;
        }
    }

    a(long j9, java.lang.String str, java.lang.String str2, Q5.a.c cVar, Q5.a.d dVar, java.lang.String str3, java.lang.String str4, int i9, int i10, java.lang.String str5, long j10, Q5.a.b bVar, java.lang.String str6, long j11, java.lang.String str7) {
        this.f3549a = j9;
        this.f3550b = str;
        this.f3551c = str2;
        this.f3552d = cVar;
        this.f3553e = dVar;
        this.f3554f = str3;
        this.f3555g = str4;
        this.f3556h = i9;
        this.f3557i = i10;
        this.f3558j = str5;
        this.f3559k = j10;
        this.f3560l = bVar;
        this.f3561m = str6;
        this.f3562n = j11;
        this.f3563o = str7;
    }

    public static Q5.a.C0065a p() {
        return new Q5.a.C0065a();
    }

    public java.lang.String a() {
        return this.f3561m;
    }

    public long b() {
        return this.f3559k;
    }

    public long c() {
        return this.f3562n;
    }

    public java.lang.String d() {
        return this.f3555g;
    }

    public java.lang.String e() {
        return this.f3563o;
    }

    public Q5.a.b f() {
        return this.f3560l;
    }

    public java.lang.String g() {
        return this.f3551c;
    }

    public java.lang.String h() {
        return this.f3550b;
    }

    public Q5.a.c i() {
        return this.f3552d;
    }

    public java.lang.String j() {
        return this.f3554f;
    }

    public int k() {
        return this.f3556h;
    }

    public long l() {
        return this.f3549a;
    }

    public Q5.a.d m() {
        return this.f3553e;
    }

    public java.lang.String n() {
        return this.f3558j;
    }

    public int o() {
        return this.f3557i;
    }
}
