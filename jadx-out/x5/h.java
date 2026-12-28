package x5;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class h extends x5.F.e {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f32519a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f32520b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f32521c;

    /* renamed from: d, reason: collision with root package name */
    private final long f32522d;

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.Long f32523e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f32524f;

    /* renamed from: g, reason: collision with root package name */
    private final x5.F.e.a f32525g;

    /* renamed from: h, reason: collision with root package name */
    private final x5.F.e.f f32526h;

    /* renamed from: i, reason: collision with root package name */
    private final x5.F.e.AbstractC0422e f32527i;

    /* renamed from: j, reason: collision with root package name */
    private final x5.F.e.c f32528j;

    /* renamed from: k, reason: collision with root package name */
    private final java.util.List f32529k;

    /* renamed from: l, reason: collision with root package name */
    private final int f32530l;

    static final class b extends x5.F.e.b {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.String f32531a;

        /* renamed from: b, reason: collision with root package name */
        private java.lang.String f32532b;

        /* renamed from: c, reason: collision with root package name */
        private java.lang.String f32533c;

        /* renamed from: d, reason: collision with root package name */
        private long f32534d;

        /* renamed from: e, reason: collision with root package name */
        private java.lang.Long f32535e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f32536f;

        /* renamed from: g, reason: collision with root package name */
        private x5.F.e.a f32537g;

        /* renamed from: h, reason: collision with root package name */
        private x5.F.e.f f32538h;

        /* renamed from: i, reason: collision with root package name */
        private x5.F.e.AbstractC0422e f32539i;

        /* renamed from: j, reason: collision with root package name */
        private x5.F.e.c f32540j;

        /* renamed from: k, reason: collision with root package name */
        private java.util.List f32541k;

        /* renamed from: l, reason: collision with root package name */
        private int f32542l;

        /* renamed from: m, reason: collision with root package name */
        private byte f32543m;

        @Override // x5.F.e.b
        public x5.F.e a() {
            java.lang.String str;
            java.lang.String str2;
            x5.F.e.a aVar;
            if (this.f32543m == 7 && (str = this.f32531a) != null && (str2 = this.f32532b) != null && (aVar = this.f32537g) != null) {
                return new x5.h(str, str2, this.f32533c, this.f32534d, this.f32535e, this.f32536f, aVar, this.f32538h, this.f32539i, this.f32540j, this.f32541k, this.f32542l);
            }
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            if (this.f32531a == null) {
                sb.append(" generator");
            }
            if (this.f32532b == null) {
                sb.append(" identifier");
            }
            if ((this.f32543m & 1) == 0) {
                sb.append(" startedAt");
            }
            if ((this.f32543m & 2) == 0) {
                sb.append(" crashed");
            }
            if (this.f32537g == null) {
                sb.append(" app");
            }
            if ((this.f32543m & 4) == 0) {
                sb.append(" generatorType");
            }
            throw new java.lang.IllegalStateException("Missing required properties:" + ((java.lang.Object) sb));
        }

        @Override // x5.F.e.b
        public x5.F.e.b b(x5.F.e.a aVar) {
            if (aVar == null) {
                throw new java.lang.NullPointerException("Null app");
            }
            this.f32537g = aVar;
            return this;
        }

        @Override // x5.F.e.b
        public x5.F.e.b c(java.lang.String str) {
            this.f32533c = str;
            return this;
        }

        @Override // x5.F.e.b
        public x5.F.e.b d(boolean z9) {
            this.f32536f = z9;
            this.f32543m = (byte) (this.f32543m | 2);
            return this;
        }

        @Override // x5.F.e.b
        public x5.F.e.b e(x5.F.e.c cVar) {
            this.f32540j = cVar;
            return this;
        }

        @Override // x5.F.e.b
        public x5.F.e.b f(java.lang.Long l9) {
            this.f32535e = l9;
            return this;
        }

        @Override // x5.F.e.b
        public x5.F.e.b g(java.util.List list) {
            this.f32541k = list;
            return this;
        }

        @Override // x5.F.e.b
        public x5.F.e.b h(java.lang.String str) {
            if (str == null) {
                throw new java.lang.NullPointerException("Null generator");
            }
            this.f32531a = str;
            return this;
        }

        @Override // x5.F.e.b
        public x5.F.e.b i(int i9) {
            this.f32542l = i9;
            this.f32543m = (byte) (this.f32543m | 4);
            return this;
        }

        @Override // x5.F.e.b
        public x5.F.e.b j(java.lang.String str) {
            if (str == null) {
                throw new java.lang.NullPointerException("Null identifier");
            }
            this.f32532b = str;
            return this;
        }

        @Override // x5.F.e.b
        public x5.F.e.b l(x5.F.e.AbstractC0422e abstractC0422e) {
            this.f32539i = abstractC0422e;
            return this;
        }

        @Override // x5.F.e.b
        public x5.F.e.b m(long j9) {
            this.f32534d = j9;
            this.f32543m = (byte) (this.f32543m | 1);
            return this;
        }

        @Override // x5.F.e.b
        public x5.F.e.b n(x5.F.e.f fVar) {
            this.f32538h = fVar;
            return this;
        }

        b() {
        }

        private b(x5.F.e eVar) {
            this.f32531a = eVar.g();
            this.f32532b = eVar.i();
            this.f32533c = eVar.c();
            this.f32534d = eVar.l();
            this.f32535e = eVar.e();
            this.f32536f = eVar.n();
            this.f32537g = eVar.b();
            this.f32538h = eVar.m();
            this.f32539i = eVar.k();
            this.f32540j = eVar.d();
            this.f32541k = eVar.f();
            this.f32542l = eVar.h();
            this.f32543m = (byte) 7;
        }
    }

    @Override // x5.F.e
    public x5.F.e.a b() {
        return this.f32525g;
    }

    @Override // x5.F.e
    public java.lang.String c() {
        return this.f32521c;
    }

    @Override // x5.F.e
    public x5.F.e.c d() {
        return this.f32528j;
    }

    @Override // x5.F.e
    public java.lang.Long e() {
        return this.f32523e;
    }

    public boolean equals(java.lang.Object obj) {
        java.lang.String str;
        java.lang.Long l9;
        x5.F.e.f fVar;
        x5.F.e.AbstractC0422e abstractC0422e;
        x5.F.e.c cVar;
        java.util.List list;
        if (obj == this) {
            return true;
        }
        if (obj instanceof x5.F.e) {
            x5.F.e eVar = (x5.F.e) obj;
            if (this.f32519a.equals(eVar.g()) && this.f32520b.equals(eVar.i()) && ((str = this.f32521c) != null ? str.equals(eVar.c()) : eVar.c() == null) && this.f32522d == eVar.l() && ((l9 = this.f32523e) != null ? l9.equals(eVar.e()) : eVar.e() == null) && this.f32524f == eVar.n() && this.f32525g.equals(eVar.b()) && ((fVar = this.f32526h) != null ? fVar.equals(eVar.m()) : eVar.m() == null) && ((abstractC0422e = this.f32527i) != null ? abstractC0422e.equals(eVar.k()) : eVar.k() == null) && ((cVar = this.f32528j) != null ? cVar.equals(eVar.d()) : eVar.d() == null) && ((list = this.f32529k) != null ? list.equals(eVar.f()) : eVar.f() == null) && this.f32530l == eVar.h()) {
                return true;
            }
        }
        return false;
    }

    @Override // x5.F.e
    public java.util.List f() {
        return this.f32529k;
    }

    @Override // x5.F.e
    public java.lang.String g() {
        return this.f32519a;
    }

    @Override // x5.F.e
    public int h() {
        return this.f32530l;
    }

    public int hashCode() {
        int hashCode = (((this.f32519a.hashCode() ^ 1000003) * 1000003) ^ this.f32520b.hashCode()) * 1000003;
        java.lang.String str = this.f32521c;
        int hashCode2 = str == null ? 0 : str.hashCode();
        long j9 = this.f32522d;
        int i9 = (((hashCode ^ hashCode2) * 1000003) ^ ((int) (j9 ^ (j9 >>> 32)))) * 1000003;
        java.lang.Long l9 = this.f32523e;
        int hashCode3 = (((((i9 ^ (l9 == null ? 0 : l9.hashCode())) * 1000003) ^ (this.f32524f ? 1231 : 1237)) * 1000003) ^ this.f32525g.hashCode()) * 1000003;
        x5.F.e.f fVar = this.f32526h;
        int hashCode4 = (hashCode3 ^ (fVar == null ? 0 : fVar.hashCode())) * 1000003;
        x5.F.e.AbstractC0422e abstractC0422e = this.f32527i;
        int hashCode5 = (hashCode4 ^ (abstractC0422e == null ? 0 : abstractC0422e.hashCode())) * 1000003;
        x5.F.e.c cVar = this.f32528j;
        int hashCode6 = (hashCode5 ^ (cVar == null ? 0 : cVar.hashCode())) * 1000003;
        java.util.List list = this.f32529k;
        return ((hashCode6 ^ (list != null ? list.hashCode() : 0)) * 1000003) ^ this.f32530l;
    }

    @Override // x5.F.e
    public java.lang.String i() {
        return this.f32520b;
    }

    @Override // x5.F.e
    public x5.F.e.AbstractC0422e k() {
        return this.f32527i;
    }

    @Override // x5.F.e
    public long l() {
        return this.f32522d;
    }

    @Override // x5.F.e
    public x5.F.e.f m() {
        return this.f32526h;
    }

    @Override // x5.F.e
    public boolean n() {
        return this.f32524f;
    }

    @Override // x5.F.e
    public x5.F.e.b o() {
        return new x5.h.b(this);
    }

    public java.lang.String toString() {
        return "Session{generator=" + this.f32519a + ", identifier=" + this.f32520b + ", appQualitySessionId=" + this.f32521c + ", startedAt=" + this.f32522d + ", endedAt=" + this.f32523e + ", crashed=" + this.f32524f + ", app=" + this.f32525g + ", user=" + this.f32526h + ", os=" + this.f32527i + ", device=" + this.f32528j + ", events=" + this.f32529k + ", generatorType=" + this.f32530l + "}";
    }

    private h(java.lang.String str, java.lang.String str2, java.lang.String str3, long j9, java.lang.Long l9, boolean z9, x5.F.e.a aVar, x5.F.e.f fVar, x5.F.e.AbstractC0422e abstractC0422e, x5.F.e.c cVar, java.util.List list, int i9) {
        this.f32519a = str;
        this.f32520b = str2;
        this.f32521c = str3;
        this.f32522d = j9;
        this.f32523e = l9;
        this.f32524f = z9;
        this.f32525g = aVar;
        this.f32526h = fVar;
        this.f32527i = abstractC0422e;
        this.f32528j = cVar;
        this.f32529k = list;
        this.f32530l = i9;
    }
}
