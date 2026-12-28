package a3;

/* loaded from: /home/user/ff_apk/classes.dex */
final class j extends a3.t {

    /* renamed from: a, reason: collision with root package name */
    private final long f6680a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.Integer f6681b;

    /* renamed from: c, reason: collision with root package name */
    private final a3.p f6682c;

    /* renamed from: d, reason: collision with root package name */
    private final long f6683d;

    /* renamed from: e, reason: collision with root package name */
    private final byte[] f6684e;

    /* renamed from: f, reason: collision with root package name */
    private final java.lang.String f6685f;

    /* renamed from: g, reason: collision with root package name */
    private final long f6686g;

    /* renamed from: h, reason: collision with root package name */
    private final a3.w f6687h;

    /* renamed from: i, reason: collision with root package name */
    private final a3.q f6688i;

    static final class b extends a3.t.a {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.Long f6689a;

        /* renamed from: b, reason: collision with root package name */
        private java.lang.Integer f6690b;

        /* renamed from: c, reason: collision with root package name */
        private a3.p f6691c;

        /* renamed from: d, reason: collision with root package name */
        private java.lang.Long f6692d;

        /* renamed from: e, reason: collision with root package name */
        private byte[] f6693e;

        /* renamed from: f, reason: collision with root package name */
        private java.lang.String f6694f;

        /* renamed from: g, reason: collision with root package name */
        private java.lang.Long f6695g;

        /* renamed from: h, reason: collision with root package name */
        private a3.w f6696h;

        /* renamed from: i, reason: collision with root package name */
        private a3.q f6697i;

        b() {
        }

        @Override // a3.t.a
        public a3.t a() {
            java.lang.String str = "";
            if (this.f6689a == null) {
                str = " eventTimeMs";
            }
            if (this.f6692d == null) {
                str = str + " eventUptimeMs";
            }
            if (this.f6695g == null) {
                str = str + " timezoneOffsetSeconds";
            }
            if (str.isEmpty()) {
                return new a3.j(this.f6689a.longValue(), this.f6690b, this.f6691c, this.f6692d.longValue(), this.f6693e, this.f6694f, this.f6695g.longValue(), this.f6696h, this.f6697i);
            }
            throw new java.lang.IllegalStateException("Missing required properties:" + str);
        }

        @Override // a3.t.a
        public a3.t.a b(a3.p pVar) {
            this.f6691c = pVar;
            return this;
        }

        @Override // a3.t.a
        public a3.t.a c(java.lang.Integer num) {
            this.f6690b = num;
            return this;
        }

        @Override // a3.t.a
        public a3.t.a d(long j9) {
            this.f6689a = java.lang.Long.valueOf(j9);
            return this;
        }

        @Override // a3.t.a
        public a3.t.a e(long j9) {
            this.f6692d = java.lang.Long.valueOf(j9);
            return this;
        }

        @Override // a3.t.a
        public a3.t.a f(a3.q qVar) {
            this.f6697i = qVar;
            return this;
        }

        @Override // a3.t.a
        public a3.t.a g(a3.w wVar) {
            this.f6696h = wVar;
            return this;
        }

        @Override // a3.t.a
        a3.t.a h(byte[] bArr) {
            this.f6693e = bArr;
            return this;
        }

        @Override // a3.t.a
        a3.t.a i(java.lang.String str) {
            this.f6694f = str;
            return this;
        }

        @Override // a3.t.a
        public a3.t.a j(long j9) {
            this.f6695g = java.lang.Long.valueOf(j9);
            return this;
        }
    }

    @Override // a3.t
    public a3.p b() {
        return this.f6682c;
    }

    @Override // a3.t
    public java.lang.Integer c() {
        return this.f6681b;
    }

    @Override // a3.t
    public long d() {
        return this.f6680a;
    }

    @Override // a3.t
    public long e() {
        return this.f6683d;
    }

    public boolean equals(java.lang.Object obj) {
        java.lang.Integer num;
        a3.p pVar;
        java.lang.String str;
        a3.w wVar;
        a3.q qVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof a3.t) {
            a3.t tVar = (a3.t) obj;
            if (this.f6680a == tVar.d() && ((num = this.f6681b) != null ? num.equals(tVar.c()) : tVar.c() == null) && ((pVar = this.f6682c) != null ? pVar.equals(tVar.b()) : tVar.b() == null) && this.f6683d == tVar.e()) {
                if (java.util.Arrays.equals(this.f6684e, tVar instanceof a3.j ? ((a3.j) tVar).f6684e : tVar.h()) && ((str = this.f6685f) != null ? str.equals(tVar.i()) : tVar.i() == null) && this.f6686g == tVar.j() && ((wVar = this.f6687h) != null ? wVar.equals(tVar.g()) : tVar.g() == null) && ((qVar = this.f6688i) != null ? qVar.equals(tVar.f()) : tVar.f() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // a3.t
    public a3.q f() {
        return this.f6688i;
    }

    @Override // a3.t
    public a3.w g() {
        return this.f6687h;
    }

    @Override // a3.t
    public byte[] h() {
        return this.f6684e;
    }

    public int hashCode() {
        long j9 = this.f6680a;
        int i9 = (((int) (j9 ^ (j9 >>> 32))) ^ 1000003) * 1000003;
        java.lang.Integer num = this.f6681b;
        int hashCode = (i9 ^ (num == null ? 0 : num.hashCode())) * 1000003;
        a3.p pVar = this.f6682c;
        int hashCode2 = pVar == null ? 0 : pVar.hashCode();
        long j10 = this.f6683d;
        int hashCode3 = (((((hashCode ^ hashCode2) * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ java.util.Arrays.hashCode(this.f6684e)) * 1000003;
        java.lang.String str = this.f6685f;
        int hashCode4 = str == null ? 0 : str.hashCode();
        long j11 = this.f6686g;
        int i10 = (((hashCode3 ^ hashCode4) * 1000003) ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003;
        a3.w wVar = this.f6687h;
        int hashCode5 = (i10 ^ (wVar == null ? 0 : wVar.hashCode())) * 1000003;
        a3.q qVar = this.f6688i;
        return hashCode5 ^ (qVar != null ? qVar.hashCode() : 0);
    }

    @Override // a3.t
    public java.lang.String i() {
        return this.f6685f;
    }

    @Override // a3.t
    public long j() {
        return this.f6686g;
    }

    public java.lang.String toString() {
        return "LogEvent{eventTimeMs=" + this.f6680a + ", eventCode=" + this.f6681b + ", complianceData=" + this.f6682c + ", eventUptimeMs=" + this.f6683d + ", sourceExtension=" + java.util.Arrays.toString(this.f6684e) + ", sourceExtensionJsonProto3=" + this.f6685f + ", timezoneOffsetSeconds=" + this.f6686g + ", networkConnectionInfo=" + this.f6687h + ", experimentIds=" + this.f6688i + "}";
    }

    private j(long j9, java.lang.Integer num, a3.p pVar, long j10, byte[] bArr, java.lang.String str, long j11, a3.w wVar, a3.q qVar) {
        this.f6680a = j9;
        this.f6681b = num;
        this.f6682c = pVar;
        this.f6683d = j10;
        this.f6684e = bArr;
        this.f6685f = str;
        this.f6686g = j11;
        this.f6687h = wVar;
        this.f6688i = qVar;
    }
}
