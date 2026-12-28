package x5;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class k extends x5.F.e.c {

    /* renamed from: a, reason: collision with root package name */
    private final int f32556a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f32557b;

    /* renamed from: c, reason: collision with root package name */
    private final int f32558c;

    /* renamed from: d, reason: collision with root package name */
    private final long f32559d;

    /* renamed from: e, reason: collision with root package name */
    private final long f32560e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f32561f;

    /* renamed from: g, reason: collision with root package name */
    private final int f32562g;

    /* renamed from: h, reason: collision with root package name */
    private final java.lang.String f32563h;

    /* renamed from: i, reason: collision with root package name */
    private final java.lang.String f32564i;

    static final class b extends x5.F.e.c.a {

        /* renamed from: a, reason: collision with root package name */
        private int f32565a;

        /* renamed from: b, reason: collision with root package name */
        private java.lang.String f32566b;

        /* renamed from: c, reason: collision with root package name */
        private int f32567c;

        /* renamed from: d, reason: collision with root package name */
        private long f32568d;

        /* renamed from: e, reason: collision with root package name */
        private long f32569e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f32570f;

        /* renamed from: g, reason: collision with root package name */
        private int f32571g;

        /* renamed from: h, reason: collision with root package name */
        private java.lang.String f32572h;

        /* renamed from: i, reason: collision with root package name */
        private java.lang.String f32573i;

        /* renamed from: j, reason: collision with root package name */
        private byte f32574j;

        b() {
        }

        @Override // x5.F.e.c.a
        public x5.F.e.c a() {
            java.lang.String str;
            java.lang.String str2;
            java.lang.String str3;
            if (this.f32574j == 63 && (str = this.f32566b) != null && (str2 = this.f32572h) != null && (str3 = this.f32573i) != null) {
                return new x5.k(this.f32565a, str, this.f32567c, this.f32568d, this.f32569e, this.f32570f, this.f32571g, str2, str3);
            }
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            if ((this.f32574j & 1) == 0) {
                sb.append(" arch");
            }
            if (this.f32566b == null) {
                sb.append(" model");
            }
            if ((this.f32574j & 2) == 0) {
                sb.append(" cores");
            }
            if ((this.f32574j & 4) == 0) {
                sb.append(" ram");
            }
            if ((this.f32574j & 8) == 0) {
                sb.append(" diskSpace");
            }
            if ((this.f32574j & 16) == 0) {
                sb.append(" simulator");
            }
            if ((this.f32574j & 32) == 0) {
                sb.append(" state");
            }
            if (this.f32572h == null) {
                sb.append(" manufacturer");
            }
            if (this.f32573i == null) {
                sb.append(" modelClass");
            }
            throw new java.lang.IllegalStateException("Missing required properties:" + ((java.lang.Object) sb));
        }

        @Override // x5.F.e.c.a
        public x5.F.e.c.a b(int i9) {
            this.f32565a = i9;
            this.f32574j = (byte) (this.f32574j | 1);
            return this;
        }

        @Override // x5.F.e.c.a
        public x5.F.e.c.a c(int i9) {
            this.f32567c = i9;
            this.f32574j = (byte) (this.f32574j | 2);
            return this;
        }

        @Override // x5.F.e.c.a
        public x5.F.e.c.a d(long j9) {
            this.f32569e = j9;
            this.f32574j = (byte) (this.f32574j | 8);
            return this;
        }

        @Override // x5.F.e.c.a
        public x5.F.e.c.a e(java.lang.String str) {
            if (str == null) {
                throw new java.lang.NullPointerException("Null manufacturer");
            }
            this.f32572h = str;
            return this;
        }

        @Override // x5.F.e.c.a
        public x5.F.e.c.a f(java.lang.String str) {
            if (str == null) {
                throw new java.lang.NullPointerException("Null model");
            }
            this.f32566b = str;
            return this;
        }

        @Override // x5.F.e.c.a
        public x5.F.e.c.a g(java.lang.String str) {
            if (str == null) {
                throw new java.lang.NullPointerException("Null modelClass");
            }
            this.f32573i = str;
            return this;
        }

        @Override // x5.F.e.c.a
        public x5.F.e.c.a h(long j9) {
            this.f32568d = j9;
            this.f32574j = (byte) (this.f32574j | 4);
            return this;
        }

        @Override // x5.F.e.c.a
        public x5.F.e.c.a i(boolean z9) {
            this.f32570f = z9;
            this.f32574j = (byte) (this.f32574j | 16);
            return this;
        }

        @Override // x5.F.e.c.a
        public x5.F.e.c.a j(int i9) {
            this.f32571g = i9;
            this.f32574j = (byte) (this.f32574j | 32);
            return this;
        }
    }

    @Override // x5.F.e.c
    public int b() {
        return this.f32556a;
    }

    @Override // x5.F.e.c
    public int c() {
        return this.f32558c;
    }

    @Override // x5.F.e.c
    public long d() {
        return this.f32560e;
    }

    @Override // x5.F.e.c
    public java.lang.String e() {
        return this.f32563h;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof x5.F.e.c) {
            x5.F.e.c cVar = (x5.F.e.c) obj;
            if (this.f32556a == cVar.b() && this.f32557b.equals(cVar.f()) && this.f32558c == cVar.c() && this.f32559d == cVar.h() && this.f32560e == cVar.d() && this.f32561f == cVar.j() && this.f32562g == cVar.i() && this.f32563h.equals(cVar.e()) && this.f32564i.equals(cVar.g())) {
                return true;
            }
        }
        return false;
    }

    @Override // x5.F.e.c
    public java.lang.String f() {
        return this.f32557b;
    }

    @Override // x5.F.e.c
    public java.lang.String g() {
        return this.f32564i;
    }

    @Override // x5.F.e.c
    public long h() {
        return this.f32559d;
    }

    public int hashCode() {
        int hashCode = (((((this.f32556a ^ 1000003) * 1000003) ^ this.f32557b.hashCode()) * 1000003) ^ this.f32558c) * 1000003;
        long j9 = this.f32559d;
        int i9 = (hashCode ^ ((int) (j9 ^ (j9 >>> 32)))) * 1000003;
        long j10 = this.f32560e;
        return ((((((((i9 ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ (this.f32561f ? 1231 : 1237)) * 1000003) ^ this.f32562g) * 1000003) ^ this.f32563h.hashCode()) * 1000003) ^ this.f32564i.hashCode();
    }

    @Override // x5.F.e.c
    public int i() {
        return this.f32562g;
    }

    @Override // x5.F.e.c
    public boolean j() {
        return this.f32561f;
    }

    public java.lang.String toString() {
        return "Device{arch=" + this.f32556a + ", model=" + this.f32557b + ", cores=" + this.f32558c + ", ram=" + this.f32559d + ", diskSpace=" + this.f32560e + ", simulator=" + this.f32561f + ", state=" + this.f32562g + ", manufacturer=" + this.f32563h + ", modelClass=" + this.f32564i + "}";
    }

    private k(int i9, java.lang.String str, int i10, long j9, long j10, boolean z9, int i11, java.lang.String str2, java.lang.String str3) {
        this.f32556a = i9;
        this.f32557b = str;
        this.f32558c = i10;
        this.f32559d = j9;
        this.f32560e = j10;
        this.f32561f = z9;
        this.f32562g = i11;
        this.f32563h = str2;
        this.f32564i = str3;
    }
}
