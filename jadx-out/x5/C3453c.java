package x5;

/* renamed from: x5.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
final class C3453c extends x5.F.a {

    /* renamed from: a, reason: collision with root package name */
    private final int f32482a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f32483b;

    /* renamed from: c, reason: collision with root package name */
    private final int f32484c;

    /* renamed from: d, reason: collision with root package name */
    private final int f32485d;

    /* renamed from: e, reason: collision with root package name */
    private final long f32486e;

    /* renamed from: f, reason: collision with root package name */
    private final long f32487f;

    /* renamed from: g, reason: collision with root package name */
    private final long f32488g;

    /* renamed from: h, reason: collision with root package name */
    private final java.lang.String f32489h;

    /* renamed from: i, reason: collision with root package name */
    private final java.util.List f32490i;

    /* renamed from: x5.c$b */
    static final class b extends x5.F.a.b {

        /* renamed from: a, reason: collision with root package name */
        private int f32491a;

        /* renamed from: b, reason: collision with root package name */
        private java.lang.String f32492b;

        /* renamed from: c, reason: collision with root package name */
        private int f32493c;

        /* renamed from: d, reason: collision with root package name */
        private int f32494d;

        /* renamed from: e, reason: collision with root package name */
        private long f32495e;

        /* renamed from: f, reason: collision with root package name */
        private long f32496f;

        /* renamed from: g, reason: collision with root package name */
        private long f32497g;

        /* renamed from: h, reason: collision with root package name */
        private java.lang.String f32498h;

        /* renamed from: i, reason: collision with root package name */
        private java.util.List f32499i;

        /* renamed from: j, reason: collision with root package name */
        private byte f32500j;

        b() {
        }

        @Override // x5.F.a.b
        public x5.F.a a() {
            java.lang.String str;
            if (this.f32500j == 63 && (str = this.f32492b) != null) {
                return new x5.C3453c(this.f32491a, str, this.f32493c, this.f32494d, this.f32495e, this.f32496f, this.f32497g, this.f32498h, this.f32499i);
            }
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            if ((this.f32500j & 1) == 0) {
                sb.append(" pid");
            }
            if (this.f32492b == null) {
                sb.append(" processName");
            }
            if ((this.f32500j & 2) == 0) {
                sb.append(" reasonCode");
            }
            if ((this.f32500j & 4) == 0) {
                sb.append(" importance");
            }
            if ((this.f32500j & 8) == 0) {
                sb.append(" pss");
            }
            if ((this.f32500j & 16) == 0) {
                sb.append(" rss");
            }
            if ((this.f32500j & 32) == 0) {
                sb.append(" timestamp");
            }
            throw new java.lang.IllegalStateException("Missing required properties:" + ((java.lang.Object) sb));
        }

        @Override // x5.F.a.b
        public x5.F.a.b b(java.util.List list) {
            this.f32499i = list;
            return this;
        }

        @Override // x5.F.a.b
        public x5.F.a.b c(int i9) {
            this.f32494d = i9;
            this.f32500j = (byte) (this.f32500j | 4);
            return this;
        }

        @Override // x5.F.a.b
        public x5.F.a.b d(int i9) {
            this.f32491a = i9;
            this.f32500j = (byte) (this.f32500j | 1);
            return this;
        }

        @Override // x5.F.a.b
        public x5.F.a.b e(java.lang.String str) {
            if (str == null) {
                throw new java.lang.NullPointerException("Null processName");
            }
            this.f32492b = str;
            return this;
        }

        @Override // x5.F.a.b
        public x5.F.a.b f(long j9) {
            this.f32495e = j9;
            this.f32500j = (byte) (this.f32500j | 8);
            return this;
        }

        @Override // x5.F.a.b
        public x5.F.a.b g(int i9) {
            this.f32493c = i9;
            this.f32500j = (byte) (this.f32500j | 2);
            return this;
        }

        @Override // x5.F.a.b
        public x5.F.a.b h(long j9) {
            this.f32496f = j9;
            this.f32500j = (byte) (this.f32500j | 16);
            return this;
        }

        @Override // x5.F.a.b
        public x5.F.a.b i(long j9) {
            this.f32497g = j9;
            this.f32500j = (byte) (this.f32500j | 32);
            return this;
        }

        @Override // x5.F.a.b
        public x5.F.a.b j(java.lang.String str) {
            this.f32498h = str;
            return this;
        }
    }

    @Override // x5.F.a
    public java.util.List b() {
        return this.f32490i;
    }

    @Override // x5.F.a
    public int c() {
        return this.f32485d;
    }

    @Override // x5.F.a
    public int d() {
        return this.f32482a;
    }

    @Override // x5.F.a
    public java.lang.String e() {
        return this.f32483b;
    }

    public boolean equals(java.lang.Object obj) {
        java.lang.String str;
        java.util.List list;
        if (obj == this) {
            return true;
        }
        if (obj instanceof x5.F.a) {
            x5.F.a aVar = (x5.F.a) obj;
            if (this.f32482a == aVar.d() && this.f32483b.equals(aVar.e()) && this.f32484c == aVar.g() && this.f32485d == aVar.c() && this.f32486e == aVar.f() && this.f32487f == aVar.h() && this.f32488g == aVar.i() && ((str = this.f32489h) != null ? str.equals(aVar.j()) : aVar.j() == null) && ((list = this.f32490i) != null ? list.equals(aVar.b()) : aVar.b() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // x5.F.a
    public long f() {
        return this.f32486e;
    }

    @Override // x5.F.a
    public int g() {
        return this.f32484c;
    }

    @Override // x5.F.a
    public long h() {
        return this.f32487f;
    }

    public int hashCode() {
        int hashCode = (((((((this.f32482a ^ 1000003) * 1000003) ^ this.f32483b.hashCode()) * 1000003) ^ this.f32484c) * 1000003) ^ this.f32485d) * 1000003;
        long j9 = this.f32486e;
        int i9 = (hashCode ^ ((int) (j9 ^ (j9 >>> 32)))) * 1000003;
        long j10 = this.f32487f;
        int i10 = (i9 ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f32488g;
        int i11 = (i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        java.lang.String str = this.f32489h;
        int hashCode2 = (i11 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        java.util.List list = this.f32490i;
        return hashCode2 ^ (list != null ? list.hashCode() : 0);
    }

    @Override // x5.F.a
    public long i() {
        return this.f32488g;
    }

    @Override // x5.F.a
    public java.lang.String j() {
        return this.f32489h;
    }

    public java.lang.String toString() {
        return "ApplicationExitInfo{pid=" + this.f32482a + ", processName=" + this.f32483b + ", reasonCode=" + this.f32484c + ", importance=" + this.f32485d + ", pss=" + this.f32486e + ", rss=" + this.f32487f + ", timestamp=" + this.f32488g + ", traceFile=" + this.f32489h + ", buildIdMappingForArch=" + this.f32490i + "}";
    }

    private C3453c(int i9, java.lang.String str, int i10, int i11, long j9, long j10, long j11, java.lang.String str2, java.util.List list) {
        this.f32482a = i9;
        this.f32483b = str;
        this.f32484c = i10;
        this.f32485d = i11;
        this.f32486e = j9;
        this.f32487f = j10;
        this.f32488g = j11;
        this.f32489h = str2;
        this.f32490i = list;
    }
}
