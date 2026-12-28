package b3;

/* renamed from: b3.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C0896c extends b3.o {

    /* renamed from: a, reason: collision with root package name */
    private final b3.p f11976a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f11977b;

    /* renamed from: c, reason: collision with root package name */
    private final Z2.d f11978c;

    /* renamed from: d, reason: collision with root package name */
    private final Z2.h f11979d;

    /* renamed from: e, reason: collision with root package name */
    private final Z2.c f11980e;

    /* renamed from: b3.c$b */
    static final class b extends b3.o.a {

        /* renamed from: a, reason: collision with root package name */
        private b3.p f11981a;

        /* renamed from: b, reason: collision with root package name */
        private java.lang.String f11982b;

        /* renamed from: c, reason: collision with root package name */
        private Z2.d f11983c;

        /* renamed from: d, reason: collision with root package name */
        private Z2.h f11984d;

        /* renamed from: e, reason: collision with root package name */
        private Z2.c f11985e;

        b() {
        }

        @Override // b3.o.a
        public b3.o a() {
            java.lang.String str = "";
            if (this.f11981a == null) {
                str = " transportContext";
            }
            if (this.f11982b == null) {
                str = str + " transportName";
            }
            if (this.f11983c == null) {
                str = str + " event";
            }
            if (this.f11984d == null) {
                str = str + " transformer";
            }
            if (this.f11985e == null) {
                str = str + " encoding";
            }
            if (str.isEmpty()) {
                return new b3.C0896c(this.f11981a, this.f11982b, this.f11983c, this.f11984d, this.f11985e);
            }
            throw new java.lang.IllegalStateException("Missing required properties:" + str);
        }

        @Override // b3.o.a
        b3.o.a b(Z2.c cVar) {
            if (cVar == null) {
                throw new java.lang.NullPointerException("Null encoding");
            }
            this.f11985e = cVar;
            return this;
        }

        @Override // b3.o.a
        b3.o.a c(Z2.d dVar) {
            if (dVar == null) {
                throw new java.lang.NullPointerException("Null event");
            }
            this.f11983c = dVar;
            return this;
        }

        @Override // b3.o.a
        b3.o.a d(Z2.h hVar) {
            if (hVar == null) {
                throw new java.lang.NullPointerException("Null transformer");
            }
            this.f11984d = hVar;
            return this;
        }

        @Override // b3.o.a
        public b3.o.a e(b3.p pVar) {
            if (pVar == null) {
                throw new java.lang.NullPointerException("Null transportContext");
            }
            this.f11981a = pVar;
            return this;
        }

        @Override // b3.o.a
        public b3.o.a f(java.lang.String str) {
            if (str == null) {
                throw new java.lang.NullPointerException("Null transportName");
            }
            this.f11982b = str;
            return this;
        }
    }

    @Override // b3.o
    public Z2.c b() {
        return this.f11980e;
    }

    @Override // b3.o
    Z2.d c() {
        return this.f11978c;
    }

    @Override // b3.o
    Z2.h e() {
        return this.f11979d;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b3.o) {
            b3.o oVar = (b3.o) obj;
            if (this.f11976a.equals(oVar.f()) && this.f11977b.equals(oVar.g()) && this.f11978c.equals(oVar.c()) && this.f11979d.equals(oVar.e()) && this.f11980e.equals(oVar.b())) {
                return true;
            }
        }
        return false;
    }

    @Override // b3.o
    public b3.p f() {
        return this.f11976a;
    }

    @Override // b3.o
    public java.lang.String g() {
        return this.f11977b;
    }

    public int hashCode() {
        return ((((((((this.f11976a.hashCode() ^ 1000003) * 1000003) ^ this.f11977b.hashCode()) * 1000003) ^ this.f11978c.hashCode()) * 1000003) ^ this.f11979d.hashCode()) * 1000003) ^ this.f11980e.hashCode();
    }

    public java.lang.String toString() {
        return "SendRequest{transportContext=" + this.f11976a + ", transportName=" + this.f11977b + ", event=" + this.f11978c + ", transformer=" + this.f11979d + ", encoding=" + this.f11980e + "}";
    }

    private C0896c(b3.p pVar, java.lang.String str, Z2.d dVar, Z2.h hVar, Z2.c cVar) {
        this.f11976a = pVar;
        this.f11977b = str;
        this.f11978c = dVar;
        this.f11979d = hVar;
        this.f11980e = cVar;
    }
}
