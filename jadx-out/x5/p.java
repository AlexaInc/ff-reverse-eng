package x5;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class p extends x5.F.e.d.a.b.c {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f32622a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f32623b;

    /* renamed from: c, reason: collision with root package name */
    private final java.util.List f32624c;

    /* renamed from: d, reason: collision with root package name */
    private final x5.F.e.d.a.b.c f32625d;

    /* renamed from: e, reason: collision with root package name */
    private final int f32626e;

    static final class b extends x5.F.e.d.a.b.c.AbstractC0412a {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.String f32627a;

        /* renamed from: b, reason: collision with root package name */
        private java.lang.String f32628b;

        /* renamed from: c, reason: collision with root package name */
        private java.util.List f32629c;

        /* renamed from: d, reason: collision with root package name */
        private x5.F.e.d.a.b.c f32630d;

        /* renamed from: e, reason: collision with root package name */
        private int f32631e;

        /* renamed from: f, reason: collision with root package name */
        private byte f32632f;

        b() {
        }

        @Override // x5.F.e.d.a.b.c.AbstractC0412a
        public x5.F.e.d.a.b.c a() {
            java.lang.String str;
            java.util.List list;
            if (this.f32632f == 1 && (str = this.f32627a) != null && (list = this.f32629c) != null) {
                return new x5.p(str, this.f32628b, list, this.f32630d, this.f32631e);
            }
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            if (this.f32627a == null) {
                sb.append(" type");
            }
            if (this.f32629c == null) {
                sb.append(" frames");
            }
            if ((1 & this.f32632f) == 0) {
                sb.append(" overflowCount");
            }
            throw new java.lang.IllegalStateException("Missing required properties:" + ((java.lang.Object) sb));
        }

        @Override // x5.F.e.d.a.b.c.AbstractC0412a
        public x5.F.e.d.a.b.c.AbstractC0412a b(x5.F.e.d.a.b.c cVar) {
            this.f32630d = cVar;
            return this;
        }

        @Override // x5.F.e.d.a.b.c.AbstractC0412a
        public x5.F.e.d.a.b.c.AbstractC0412a c(java.util.List list) {
            if (list == null) {
                throw new java.lang.NullPointerException("Null frames");
            }
            this.f32629c = list;
            return this;
        }

        @Override // x5.F.e.d.a.b.c.AbstractC0412a
        public x5.F.e.d.a.b.c.AbstractC0412a d(int i9) {
            this.f32631e = i9;
            this.f32632f = (byte) (this.f32632f | 1);
            return this;
        }

        @Override // x5.F.e.d.a.b.c.AbstractC0412a
        public x5.F.e.d.a.b.c.AbstractC0412a e(java.lang.String str) {
            this.f32628b = str;
            return this;
        }

        @Override // x5.F.e.d.a.b.c.AbstractC0412a
        public x5.F.e.d.a.b.c.AbstractC0412a f(java.lang.String str) {
            if (str == null) {
                throw new java.lang.NullPointerException("Null type");
            }
            this.f32627a = str;
            return this;
        }
    }

    @Override // x5.F.e.d.a.b.c
    public x5.F.e.d.a.b.c b() {
        return this.f32625d;
    }

    @Override // x5.F.e.d.a.b.c
    public java.util.List c() {
        return this.f32624c;
    }

    @Override // x5.F.e.d.a.b.c
    public int d() {
        return this.f32626e;
    }

    @Override // x5.F.e.d.a.b.c
    public java.lang.String e() {
        return this.f32623b;
    }

    public boolean equals(java.lang.Object obj) {
        java.lang.String str;
        x5.F.e.d.a.b.c cVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof x5.F.e.d.a.b.c) {
            x5.F.e.d.a.b.c cVar2 = (x5.F.e.d.a.b.c) obj;
            if (this.f32622a.equals(cVar2.f()) && ((str = this.f32623b) != null ? str.equals(cVar2.e()) : cVar2.e() == null) && this.f32624c.equals(cVar2.c()) && ((cVar = this.f32625d) != null ? cVar.equals(cVar2.b()) : cVar2.b() == null) && this.f32626e == cVar2.d()) {
                return true;
            }
        }
        return false;
    }

    @Override // x5.F.e.d.a.b.c
    public java.lang.String f() {
        return this.f32622a;
    }

    public int hashCode() {
        int hashCode = (this.f32622a.hashCode() ^ 1000003) * 1000003;
        java.lang.String str = this.f32623b;
        int hashCode2 = (((hashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.f32624c.hashCode()) * 1000003;
        x5.F.e.d.a.b.c cVar = this.f32625d;
        return ((hashCode2 ^ (cVar != null ? cVar.hashCode() : 0)) * 1000003) ^ this.f32626e;
    }

    public java.lang.String toString() {
        return "Exception{type=" + this.f32622a + ", reason=" + this.f32623b + ", frames=" + this.f32624c + ", causedBy=" + this.f32625d + ", overflowCount=" + this.f32626e + "}";
    }

    private p(java.lang.String str, java.lang.String str2, java.util.List list, x5.F.e.d.a.b.c cVar, int i9) {
        this.f32622a = str;
        this.f32623b = str2;
        this.f32624c = list;
        this.f32625d = cVar;
        this.f32626e = i9;
    }
}
