package x5;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class s extends x5.F.e.d.a.b.AbstractC0415e.AbstractC0417b {

    /* renamed from: a, reason: collision with root package name */
    private final long f32647a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f32648b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f32649c;

    /* renamed from: d, reason: collision with root package name */
    private final long f32650d;

    /* renamed from: e, reason: collision with root package name */
    private final int f32651e;

    static final class b extends x5.F.e.d.a.b.AbstractC0415e.AbstractC0417b.AbstractC0418a {

        /* renamed from: a, reason: collision with root package name */
        private long f32652a;

        /* renamed from: b, reason: collision with root package name */
        private java.lang.String f32653b;

        /* renamed from: c, reason: collision with root package name */
        private java.lang.String f32654c;

        /* renamed from: d, reason: collision with root package name */
        private long f32655d;

        /* renamed from: e, reason: collision with root package name */
        private int f32656e;

        /* renamed from: f, reason: collision with root package name */
        private byte f32657f;

        b() {
        }

        @Override // x5.F.e.d.a.b.AbstractC0415e.AbstractC0417b.AbstractC0418a
        public x5.F.e.d.a.b.AbstractC0415e.AbstractC0417b a() {
            java.lang.String str;
            if (this.f32657f == 7 && (str = this.f32653b) != null) {
                return new x5.s(this.f32652a, str, this.f32654c, this.f32655d, this.f32656e);
            }
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            if ((this.f32657f & 1) == 0) {
                sb.append(" pc");
            }
            if (this.f32653b == null) {
                sb.append(" symbol");
            }
            if ((this.f32657f & 2) == 0) {
                sb.append(" offset");
            }
            if ((this.f32657f & 4) == 0) {
                sb.append(" importance");
            }
            throw new java.lang.IllegalStateException("Missing required properties:" + ((java.lang.Object) sb));
        }

        @Override // x5.F.e.d.a.b.AbstractC0415e.AbstractC0417b.AbstractC0418a
        public x5.F.e.d.a.b.AbstractC0415e.AbstractC0417b.AbstractC0418a b(java.lang.String str) {
            this.f32654c = str;
            return this;
        }

        @Override // x5.F.e.d.a.b.AbstractC0415e.AbstractC0417b.AbstractC0418a
        public x5.F.e.d.a.b.AbstractC0415e.AbstractC0417b.AbstractC0418a c(int i9) {
            this.f32656e = i9;
            this.f32657f = (byte) (this.f32657f | 4);
            return this;
        }

        @Override // x5.F.e.d.a.b.AbstractC0415e.AbstractC0417b.AbstractC0418a
        public x5.F.e.d.a.b.AbstractC0415e.AbstractC0417b.AbstractC0418a d(long j9) {
            this.f32655d = j9;
            this.f32657f = (byte) (this.f32657f | 2);
            return this;
        }

        @Override // x5.F.e.d.a.b.AbstractC0415e.AbstractC0417b.AbstractC0418a
        public x5.F.e.d.a.b.AbstractC0415e.AbstractC0417b.AbstractC0418a e(long j9) {
            this.f32652a = j9;
            this.f32657f = (byte) (this.f32657f | 1);
            return this;
        }

        @Override // x5.F.e.d.a.b.AbstractC0415e.AbstractC0417b.AbstractC0418a
        public x5.F.e.d.a.b.AbstractC0415e.AbstractC0417b.AbstractC0418a f(java.lang.String str) {
            if (str == null) {
                throw new java.lang.NullPointerException("Null symbol");
            }
            this.f32653b = str;
            return this;
        }
    }

    @Override // x5.F.e.d.a.b.AbstractC0415e.AbstractC0417b
    public java.lang.String b() {
        return this.f32649c;
    }

    @Override // x5.F.e.d.a.b.AbstractC0415e.AbstractC0417b
    public int c() {
        return this.f32651e;
    }

    @Override // x5.F.e.d.a.b.AbstractC0415e.AbstractC0417b
    public long d() {
        return this.f32650d;
    }

    @Override // x5.F.e.d.a.b.AbstractC0415e.AbstractC0417b
    public long e() {
        return this.f32647a;
    }

    public boolean equals(java.lang.Object obj) {
        java.lang.String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof x5.F.e.d.a.b.AbstractC0415e.AbstractC0417b) {
            x5.F.e.d.a.b.AbstractC0415e.AbstractC0417b abstractC0417b = (x5.F.e.d.a.b.AbstractC0415e.AbstractC0417b) obj;
            if (this.f32647a == abstractC0417b.e() && this.f32648b.equals(abstractC0417b.f()) && ((str = this.f32649c) != null ? str.equals(abstractC0417b.b()) : abstractC0417b.b() == null) && this.f32650d == abstractC0417b.d() && this.f32651e == abstractC0417b.c()) {
                return true;
            }
        }
        return false;
    }

    @Override // x5.F.e.d.a.b.AbstractC0415e.AbstractC0417b
    public java.lang.String f() {
        return this.f32648b;
    }

    public int hashCode() {
        long j9 = this.f32647a;
        int hashCode = (((((int) (j9 ^ (j9 >>> 32))) ^ 1000003) * 1000003) ^ this.f32648b.hashCode()) * 1000003;
        java.lang.String str = this.f32649c;
        int hashCode2 = (hashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j10 = this.f32650d;
        return this.f32651e ^ ((hashCode2 ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003);
    }

    public java.lang.String toString() {
        return "Frame{pc=" + this.f32647a + ", symbol=" + this.f32648b + ", file=" + this.f32649c + ", offset=" + this.f32650d + ", importance=" + this.f32651e + "}";
    }

    private s(long j9, java.lang.String str, java.lang.String str2, long j10, int i9) {
        this.f32647a = j9;
        this.f32648b = str;
        this.f32649c = str2;
        this.f32650d = j10;
        this.f32651e = i9;
    }
}
