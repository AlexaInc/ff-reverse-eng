package b3;

import b3.o;

/* renamed from: b3.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C0558c extends o {

    /* renamed from: a, reason: collision with root package name */
    private final p f9010a;

    /* renamed from: b, reason: collision with root package name */
    private final String f9011b;

    /* renamed from: c, reason: collision with root package name */
    private final Z2.d f9012c;

    /* renamed from: d, reason: collision with root package name */
    private final Z2.h f9013d;

    /* renamed from: e, reason: collision with root package name */
    private final Z2.c f9014e;

    /* renamed from: b3.c$b */
    static final class b extends o.a {

        /* renamed from: a, reason: collision with root package name */
        private p f9015a;

        /* renamed from: b, reason: collision with root package name */
        private String f9016b;

        /* renamed from: c, reason: collision with root package name */
        private Z2.d f9017c;

        /* renamed from: d, reason: collision with root package name */
        private Z2.h f9018d;

        /* renamed from: e, reason: collision with root package name */
        private Z2.c f9019e;

        b() {
        }

        @Override // b3.o.a
        public o a() {
            String str = "";
            if (this.f9015a == null) {
                str = " transportContext";
            }
            if (this.f9016b == null) {
                str = str + " transportName";
            }
            if (this.f9017c == null) {
                str = str + " event";
            }
            if (this.f9018d == null) {
                str = str + " transformer";
            }
            if (this.f9019e == null) {
                str = str + " encoding";
            }
            if (str.isEmpty()) {
                return new C0558c(this.f9015a, this.f9016b, this.f9017c, this.f9018d, this.f9019e);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // b3.o.a
        o.a b(Z2.c cVar) {
            if (cVar == null) {
                throw new NullPointerException("Null encoding");
            }
            this.f9019e = cVar;
            return this;
        }

        @Override // b3.o.a
        o.a c(Z2.d dVar) {
            if (dVar == null) {
                throw new NullPointerException("Null event");
            }
            this.f9017c = dVar;
            return this;
        }

        @Override // b3.o.a
        o.a d(Z2.h hVar) {
            if (hVar == null) {
                throw new NullPointerException("Null transformer");
            }
            this.f9018d = hVar;
            return this;
        }

        @Override // b3.o.a
        public o.a e(p pVar) {
            if (pVar == null) {
                throw new NullPointerException("Null transportContext");
            }
            this.f9015a = pVar;
            return this;
        }

        @Override // b3.o.a
        public o.a f(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.f9016b = str;
            return this;
        }
    }

    @Override // b3.o
    public Z2.c b() {
        return this.f9014e;
    }

    @Override // b3.o
    Z2.d c() {
        return this.f9012c;
    }

    @Override // b3.o
    Z2.h e() {
        return this.f9013d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o) {
            o oVar = (o) obj;
            if (this.f9010a.equals(oVar.f()) && this.f9011b.equals(oVar.g()) && this.f9012c.equals(oVar.c()) && this.f9013d.equals(oVar.e()) && this.f9014e.equals(oVar.b())) {
                return true;
            }
        }
        return false;
    }

    @Override // b3.o
    public p f() {
        return this.f9010a;
    }

    @Override // b3.o
    public String g() {
        return this.f9011b;
    }

    public int hashCode() {
        return ((((((((this.f9010a.hashCode() ^ 1000003) * 1000003) ^ this.f9011b.hashCode()) * 1000003) ^ this.f9012c.hashCode()) * 1000003) ^ this.f9013d.hashCode()) * 1000003) ^ this.f9014e.hashCode();
    }

    public String toString() {
        return "SendRequest{transportContext=" + this.f9010a + ", transportName=" + this.f9011b + ", event=" + this.f9012c + ", transformer=" + this.f9013d + ", encoding=" + this.f9014e + "}";
    }

    private C0558c(p pVar, String str, Z2.d dVar, Z2.h hVar, Z2.c cVar) {
        this.f9010a = pVar;
        this.f9011b = str;
        this.f9012c = dVar;
        this.f9013d = hVar;
        this.f9014e = cVar;
    }
}
