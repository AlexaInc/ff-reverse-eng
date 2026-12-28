package x5;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class r extends x5.F.e.d.a.b.AbstractC0415e {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f32640a;

    /* renamed from: b, reason: collision with root package name */
    private final int f32641b;

    /* renamed from: c, reason: collision with root package name */
    private final java.util.List f32642c;

    static final class b extends x5.F.e.d.a.b.AbstractC0415e.AbstractC0416a {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.String f32643a;

        /* renamed from: b, reason: collision with root package name */
        private int f32644b;

        /* renamed from: c, reason: collision with root package name */
        private java.util.List f32645c;

        /* renamed from: d, reason: collision with root package name */
        private byte f32646d;

        b() {
        }

        @Override // x5.F.e.d.a.b.AbstractC0415e.AbstractC0416a
        public x5.F.e.d.a.b.AbstractC0415e a() {
            java.lang.String str;
            java.util.List list;
            if (this.f32646d == 1 && (str = this.f32643a) != null && (list = this.f32645c) != null) {
                return new x5.r(str, this.f32644b, list);
            }
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            if (this.f32643a == null) {
                sb.append(" name");
            }
            if ((1 & this.f32646d) == 0) {
                sb.append(" importance");
            }
            if (this.f32645c == null) {
                sb.append(" frames");
            }
            throw new java.lang.IllegalStateException("Missing required properties:" + ((java.lang.Object) sb));
        }

        @Override // x5.F.e.d.a.b.AbstractC0415e.AbstractC0416a
        public x5.F.e.d.a.b.AbstractC0415e.AbstractC0416a b(java.util.List list) {
            if (list == null) {
                throw new java.lang.NullPointerException("Null frames");
            }
            this.f32645c = list;
            return this;
        }

        @Override // x5.F.e.d.a.b.AbstractC0415e.AbstractC0416a
        public x5.F.e.d.a.b.AbstractC0415e.AbstractC0416a c(int i9) {
            this.f32644b = i9;
            this.f32646d = (byte) (this.f32646d | 1);
            return this;
        }

        @Override // x5.F.e.d.a.b.AbstractC0415e.AbstractC0416a
        public x5.F.e.d.a.b.AbstractC0415e.AbstractC0416a d(java.lang.String str) {
            if (str == null) {
                throw new java.lang.NullPointerException("Null name");
            }
            this.f32643a = str;
            return this;
        }
    }

    @Override // x5.F.e.d.a.b.AbstractC0415e
    public java.util.List b() {
        return this.f32642c;
    }

    @Override // x5.F.e.d.a.b.AbstractC0415e
    public int c() {
        return this.f32641b;
    }

    @Override // x5.F.e.d.a.b.AbstractC0415e
    public java.lang.String d() {
        return this.f32640a;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof x5.F.e.d.a.b.AbstractC0415e) {
            x5.F.e.d.a.b.AbstractC0415e abstractC0415e = (x5.F.e.d.a.b.AbstractC0415e) obj;
            if (this.f32640a.equals(abstractC0415e.d()) && this.f32641b == abstractC0415e.c() && this.f32642c.equals(abstractC0415e.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f32640a.hashCode() ^ 1000003) * 1000003) ^ this.f32641b) * 1000003) ^ this.f32642c.hashCode();
    }

    public java.lang.String toString() {
        return "Thread{name=" + this.f32640a + ", importance=" + this.f32641b + ", frames=" + this.f32642c + "}";
    }

    private r(java.lang.String str, int i9, java.util.List list) {
        this.f32640a = str;
        this.f32641b = i9;
        this.f32642c = list;
    }
}
