package x5;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class t extends x5.F.e.d.a.c {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f32658a;

    /* renamed from: b, reason: collision with root package name */
    private final int f32659b;

    /* renamed from: c, reason: collision with root package name */
    private final int f32660c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f32661d;

    static final class b extends x5.F.e.d.a.c.AbstractC0419a {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.String f32662a;

        /* renamed from: b, reason: collision with root package name */
        private int f32663b;

        /* renamed from: c, reason: collision with root package name */
        private int f32664c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f32665d;

        /* renamed from: e, reason: collision with root package name */
        private byte f32666e;

        b() {
        }

        @Override // x5.F.e.d.a.c.AbstractC0419a
        public x5.F.e.d.a.c a() {
            java.lang.String str;
            if (this.f32666e == 7 && (str = this.f32662a) != null) {
                return new x5.t(str, this.f32663b, this.f32664c, this.f32665d);
            }
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            if (this.f32662a == null) {
                sb.append(" processName");
            }
            if ((this.f32666e & 1) == 0) {
                sb.append(" pid");
            }
            if ((this.f32666e & 2) == 0) {
                sb.append(" importance");
            }
            if ((this.f32666e & 4) == 0) {
                sb.append(" defaultProcess");
            }
            throw new java.lang.IllegalStateException("Missing required properties:" + ((java.lang.Object) sb));
        }

        @Override // x5.F.e.d.a.c.AbstractC0419a
        public x5.F.e.d.a.c.AbstractC0419a b(boolean z9) {
            this.f32665d = z9;
            this.f32666e = (byte) (this.f32666e | 4);
            return this;
        }

        @Override // x5.F.e.d.a.c.AbstractC0419a
        public x5.F.e.d.a.c.AbstractC0419a c(int i9) {
            this.f32664c = i9;
            this.f32666e = (byte) (this.f32666e | 2);
            return this;
        }

        @Override // x5.F.e.d.a.c.AbstractC0419a
        public x5.F.e.d.a.c.AbstractC0419a d(int i9) {
            this.f32663b = i9;
            this.f32666e = (byte) (this.f32666e | 1);
            return this;
        }

        @Override // x5.F.e.d.a.c.AbstractC0419a
        public x5.F.e.d.a.c.AbstractC0419a e(java.lang.String str) {
            if (str == null) {
                throw new java.lang.NullPointerException("Null processName");
            }
            this.f32662a = str;
            return this;
        }
    }

    @Override // x5.F.e.d.a.c
    public int b() {
        return this.f32660c;
    }

    @Override // x5.F.e.d.a.c
    public int c() {
        return this.f32659b;
    }

    @Override // x5.F.e.d.a.c
    public java.lang.String d() {
        return this.f32658a;
    }

    @Override // x5.F.e.d.a.c
    public boolean e() {
        return this.f32661d;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof x5.F.e.d.a.c) {
            x5.F.e.d.a.c cVar = (x5.F.e.d.a.c) obj;
            if (this.f32658a.equals(cVar.d()) && this.f32659b == cVar.c() && this.f32660c == cVar.b() && this.f32661d == cVar.e()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.f32658a.hashCode() ^ 1000003) * 1000003) ^ this.f32659b) * 1000003) ^ this.f32660c) * 1000003) ^ (this.f32661d ? 1231 : 1237);
    }

    public java.lang.String toString() {
        return "ProcessDetails{processName=" + this.f32658a + ", pid=" + this.f32659b + ", importance=" + this.f32660c + ", defaultProcess=" + this.f32661d + "}";
    }

    private t(java.lang.String str, int i9, int i10, boolean z9) {
        this.f32658a = str;
        this.f32659b = i9;
        this.f32660c = i10;
        this.f32661d = z9;
    }
}
