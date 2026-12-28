package x5;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class u extends x5.F.e.d.c {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Double f32667a;

    /* renamed from: b, reason: collision with root package name */
    private final int f32668b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f32669c;

    /* renamed from: d, reason: collision with root package name */
    private final int f32670d;

    /* renamed from: e, reason: collision with root package name */
    private final long f32671e;

    /* renamed from: f, reason: collision with root package name */
    private final long f32672f;

    static final class b extends x5.F.e.d.c.a {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.Double f32673a;

        /* renamed from: b, reason: collision with root package name */
        private int f32674b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f32675c;

        /* renamed from: d, reason: collision with root package name */
        private int f32676d;

        /* renamed from: e, reason: collision with root package name */
        private long f32677e;

        /* renamed from: f, reason: collision with root package name */
        private long f32678f;

        /* renamed from: g, reason: collision with root package name */
        private byte f32679g;

        b() {
        }

        @Override // x5.F.e.d.c.a
        public x5.F.e.d.c a() {
            if (this.f32679g == 31) {
                return new x5.u(this.f32673a, this.f32674b, this.f32675c, this.f32676d, this.f32677e, this.f32678f);
            }
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            if ((this.f32679g & 1) == 0) {
                sb.append(" batteryVelocity");
            }
            if ((this.f32679g & 2) == 0) {
                sb.append(" proximityOn");
            }
            if ((this.f32679g & 4) == 0) {
                sb.append(" orientation");
            }
            if ((this.f32679g & 8) == 0) {
                sb.append(" ramUsed");
            }
            if ((this.f32679g & 16) == 0) {
                sb.append(" diskUsed");
            }
            throw new java.lang.IllegalStateException("Missing required properties:" + ((java.lang.Object) sb));
        }

        @Override // x5.F.e.d.c.a
        public x5.F.e.d.c.a b(java.lang.Double d9) {
            this.f32673a = d9;
            return this;
        }

        @Override // x5.F.e.d.c.a
        public x5.F.e.d.c.a c(int i9) {
            this.f32674b = i9;
            this.f32679g = (byte) (this.f32679g | 1);
            return this;
        }

        @Override // x5.F.e.d.c.a
        public x5.F.e.d.c.a d(long j9) {
            this.f32678f = j9;
            this.f32679g = (byte) (this.f32679g | 16);
            return this;
        }

        @Override // x5.F.e.d.c.a
        public x5.F.e.d.c.a e(int i9) {
            this.f32676d = i9;
            this.f32679g = (byte) (this.f32679g | 4);
            return this;
        }

        @Override // x5.F.e.d.c.a
        public x5.F.e.d.c.a f(boolean z9) {
            this.f32675c = z9;
            this.f32679g = (byte) (this.f32679g | 2);
            return this;
        }

        @Override // x5.F.e.d.c.a
        public x5.F.e.d.c.a g(long j9) {
            this.f32677e = j9;
            this.f32679g = (byte) (this.f32679g | 8);
            return this;
        }
    }

    @Override // x5.F.e.d.c
    public java.lang.Double b() {
        return this.f32667a;
    }

    @Override // x5.F.e.d.c
    public int c() {
        return this.f32668b;
    }

    @Override // x5.F.e.d.c
    public long d() {
        return this.f32672f;
    }

    @Override // x5.F.e.d.c
    public int e() {
        return this.f32670d;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof x5.F.e.d.c) {
            x5.F.e.d.c cVar = (x5.F.e.d.c) obj;
            java.lang.Double d9 = this.f32667a;
            if (d9 != null ? d9.equals(cVar.b()) : cVar.b() == null) {
                if (this.f32668b == cVar.c() && this.f32669c == cVar.g() && this.f32670d == cVar.e() && this.f32671e == cVar.f() && this.f32672f == cVar.d()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // x5.F.e.d.c
    public long f() {
        return this.f32671e;
    }

    @Override // x5.F.e.d.c
    public boolean g() {
        return this.f32669c;
    }

    public int hashCode() {
        java.lang.Double d9 = this.f32667a;
        int hashCode = ((((((((d9 == null ? 0 : d9.hashCode()) ^ 1000003) * 1000003) ^ this.f32668b) * 1000003) ^ (this.f32669c ? 1231 : 1237)) * 1000003) ^ this.f32670d) * 1000003;
        long j9 = this.f32671e;
        long j10 = this.f32672f;
        return ((hashCode ^ ((int) (j9 ^ (j9 >>> 32)))) * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)));
    }

    public java.lang.String toString() {
        return "Device{batteryLevel=" + this.f32667a + ", batteryVelocity=" + this.f32668b + ", proximityOn=" + this.f32669c + ", orientation=" + this.f32670d + ", ramUsed=" + this.f32671e + ", diskUsed=" + this.f32672f + "}";
    }

    private u(java.lang.Double d9, int i9, boolean z9, int i10, long j9, long j10) {
        this.f32667a = d9;
        this.f32668b = i9;
        this.f32669c = z9;
        this.f32670d = i10;
        this.f32671e = j9;
        this.f32672f = j10;
    }
}
