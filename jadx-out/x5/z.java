package x5;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class z extends x5.F.e.AbstractC0422e {

    /* renamed from: a, reason: collision with root package name */
    private final int f32697a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f32698b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f32699c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f32700d;

    static final class b extends x5.F.e.AbstractC0422e.a {

        /* renamed from: a, reason: collision with root package name */
        private int f32701a;

        /* renamed from: b, reason: collision with root package name */
        private java.lang.String f32702b;

        /* renamed from: c, reason: collision with root package name */
        private java.lang.String f32703c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f32704d;

        /* renamed from: e, reason: collision with root package name */
        private byte f32705e;

        b() {
        }

        @Override // x5.F.e.AbstractC0422e.a
        public x5.F.e.AbstractC0422e a() {
            java.lang.String str;
            java.lang.String str2;
            if (this.f32705e == 3 && (str = this.f32702b) != null && (str2 = this.f32703c) != null) {
                return new x5.z(this.f32701a, str, str2, this.f32704d);
            }
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            if ((this.f32705e & 1) == 0) {
                sb.append(" platform");
            }
            if (this.f32702b == null) {
                sb.append(" version");
            }
            if (this.f32703c == null) {
                sb.append(" buildVersion");
            }
            if ((this.f32705e & 2) == 0) {
                sb.append(" jailbroken");
            }
            throw new java.lang.IllegalStateException("Missing required properties:" + ((java.lang.Object) sb));
        }

        @Override // x5.F.e.AbstractC0422e.a
        public x5.F.e.AbstractC0422e.a b(java.lang.String str) {
            if (str == null) {
                throw new java.lang.NullPointerException("Null buildVersion");
            }
            this.f32703c = str;
            return this;
        }

        @Override // x5.F.e.AbstractC0422e.a
        public x5.F.e.AbstractC0422e.a c(boolean z9) {
            this.f32704d = z9;
            this.f32705e = (byte) (this.f32705e | 2);
            return this;
        }

        @Override // x5.F.e.AbstractC0422e.a
        public x5.F.e.AbstractC0422e.a d(int i9) {
            this.f32701a = i9;
            this.f32705e = (byte) (this.f32705e | 1);
            return this;
        }

        @Override // x5.F.e.AbstractC0422e.a
        public x5.F.e.AbstractC0422e.a e(java.lang.String str) {
            if (str == null) {
                throw new java.lang.NullPointerException("Null version");
            }
            this.f32702b = str;
            return this;
        }
    }

    @Override // x5.F.e.AbstractC0422e
    public java.lang.String b() {
        return this.f32699c;
    }

    @Override // x5.F.e.AbstractC0422e
    public int c() {
        return this.f32697a;
    }

    @Override // x5.F.e.AbstractC0422e
    public java.lang.String d() {
        return this.f32698b;
    }

    @Override // x5.F.e.AbstractC0422e
    public boolean e() {
        return this.f32700d;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof x5.F.e.AbstractC0422e) {
            x5.F.e.AbstractC0422e abstractC0422e = (x5.F.e.AbstractC0422e) obj;
            if (this.f32697a == abstractC0422e.c() && this.f32698b.equals(abstractC0422e.d()) && this.f32699c.equals(abstractC0422e.b()) && this.f32700d == abstractC0422e.e()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.f32697a ^ 1000003) * 1000003) ^ this.f32698b.hashCode()) * 1000003) ^ this.f32699c.hashCode()) * 1000003) ^ (this.f32700d ? 1231 : 1237);
    }

    public java.lang.String toString() {
        return "OperatingSystem{platform=" + this.f32697a + ", version=" + this.f32698b + ", buildVersion=" + this.f32699c + ", jailbroken=" + this.f32700d + "}";
    }

    private z(int i9, java.lang.String str, java.lang.String str2, boolean z9) {
        this.f32697a = i9;
        this.f32698b = str;
        this.f32699c = str2;
        this.f32700d = z9;
    }
}
