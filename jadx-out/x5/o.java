package x5;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class o extends x5.F.e.d.a.b.AbstractC0409a {

    /* renamed from: a, reason: collision with root package name */
    private final long f32613a;

    /* renamed from: b, reason: collision with root package name */
    private final long f32614b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f32615c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.String f32616d;

    static final class b extends x5.F.e.d.a.b.AbstractC0409a.AbstractC0410a {

        /* renamed from: a, reason: collision with root package name */
        private long f32617a;

        /* renamed from: b, reason: collision with root package name */
        private long f32618b;

        /* renamed from: c, reason: collision with root package name */
        private java.lang.String f32619c;

        /* renamed from: d, reason: collision with root package name */
        private java.lang.String f32620d;

        /* renamed from: e, reason: collision with root package name */
        private byte f32621e;

        b() {
        }

        @Override // x5.F.e.d.a.b.AbstractC0409a.AbstractC0410a
        public x5.F.e.d.a.b.AbstractC0409a a() {
            java.lang.String str;
            if (this.f32621e == 3 && (str = this.f32619c) != null) {
                return new x5.o(this.f32617a, this.f32618b, str, this.f32620d);
            }
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            if ((this.f32621e & 1) == 0) {
                sb.append(" baseAddress");
            }
            if ((this.f32621e & 2) == 0) {
                sb.append(" size");
            }
            if (this.f32619c == null) {
                sb.append(" name");
            }
            throw new java.lang.IllegalStateException("Missing required properties:" + ((java.lang.Object) sb));
        }

        @Override // x5.F.e.d.a.b.AbstractC0409a.AbstractC0410a
        public x5.F.e.d.a.b.AbstractC0409a.AbstractC0410a b(long j9) {
            this.f32617a = j9;
            this.f32621e = (byte) (this.f32621e | 1);
            return this;
        }

        @Override // x5.F.e.d.a.b.AbstractC0409a.AbstractC0410a
        public x5.F.e.d.a.b.AbstractC0409a.AbstractC0410a c(java.lang.String str) {
            if (str == null) {
                throw new java.lang.NullPointerException("Null name");
            }
            this.f32619c = str;
            return this;
        }

        @Override // x5.F.e.d.a.b.AbstractC0409a.AbstractC0410a
        public x5.F.e.d.a.b.AbstractC0409a.AbstractC0410a d(long j9) {
            this.f32618b = j9;
            this.f32621e = (byte) (this.f32621e | 2);
            return this;
        }

        @Override // x5.F.e.d.a.b.AbstractC0409a.AbstractC0410a
        public x5.F.e.d.a.b.AbstractC0409a.AbstractC0410a e(java.lang.String str) {
            this.f32620d = str;
            return this;
        }
    }

    @Override // x5.F.e.d.a.b.AbstractC0409a
    public long b() {
        return this.f32613a;
    }

    @Override // x5.F.e.d.a.b.AbstractC0409a
    public java.lang.String c() {
        return this.f32615c;
    }

    @Override // x5.F.e.d.a.b.AbstractC0409a
    public long d() {
        return this.f32614b;
    }

    @Override // x5.F.e.d.a.b.AbstractC0409a
    public java.lang.String e() {
        return this.f32616d;
    }

    public boolean equals(java.lang.Object obj) {
        java.lang.String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof x5.F.e.d.a.b.AbstractC0409a) {
            x5.F.e.d.a.b.AbstractC0409a abstractC0409a = (x5.F.e.d.a.b.AbstractC0409a) obj;
            if (this.f32613a == abstractC0409a.b() && this.f32614b == abstractC0409a.d() && this.f32615c.equals(abstractC0409a.c()) && ((str = this.f32616d) != null ? str.equals(abstractC0409a.e()) : abstractC0409a.e() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j9 = this.f32613a;
        long j10 = this.f32614b;
        int hashCode = (((((((int) (j9 ^ (j9 >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ this.f32615c.hashCode()) * 1000003;
        java.lang.String str = this.f32616d;
        return (str == null ? 0 : str.hashCode()) ^ hashCode;
    }

    public java.lang.String toString() {
        return "BinaryImage{baseAddress=" + this.f32613a + ", size=" + this.f32614b + ", name=" + this.f32615c + ", uuid=" + this.f32616d + "}";
    }

    private o(long j9, long j10, java.lang.String str, java.lang.String str2) {
        this.f32613a = j9;
        this.f32614b = j10;
        this.f32615c = str;
        this.f32616d = str2;
    }
}
