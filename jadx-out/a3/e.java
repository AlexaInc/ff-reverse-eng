package a3;

/* loaded from: /home/user/ff_apk/classes.dex */
final class e extends a3.o {

    /* renamed from: a, reason: collision with root package name */
    private final a3.o.b f6664a;

    /* renamed from: b, reason: collision with root package name */
    private final a3.AbstractC0751a f6665b;

    static final class b extends a3.o.a {

        /* renamed from: a, reason: collision with root package name */
        private a3.o.b f6666a;

        /* renamed from: b, reason: collision with root package name */
        private a3.AbstractC0751a f6667b;

        b() {
        }

        @Override // a3.o.a
        public a3.o a() {
            return new a3.e(this.f6666a, this.f6667b);
        }

        @Override // a3.o.a
        public a3.o.a b(a3.AbstractC0751a abstractC0751a) {
            this.f6667b = abstractC0751a;
            return this;
        }

        @Override // a3.o.a
        public a3.o.a c(a3.o.b bVar) {
            this.f6666a = bVar;
            return this;
        }
    }

    @Override // a3.o
    public a3.AbstractC0751a b() {
        return this.f6665b;
    }

    @Override // a3.o
    public a3.o.b c() {
        return this.f6664a;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a3.o) {
            a3.o oVar = (a3.o) obj;
            a3.o.b bVar = this.f6664a;
            if (bVar != null ? bVar.equals(oVar.c()) : oVar.c() == null) {
                a3.AbstractC0751a abstractC0751a = this.f6665b;
                if (abstractC0751a != null ? abstractC0751a.equals(oVar.b()) : oVar.b() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        a3.o.b bVar = this.f6664a;
        int hashCode = ((bVar == null ? 0 : bVar.hashCode()) ^ 1000003) * 1000003;
        a3.AbstractC0751a abstractC0751a = this.f6665b;
        return hashCode ^ (abstractC0751a != null ? abstractC0751a.hashCode() : 0);
    }

    public java.lang.String toString() {
        return "ClientInfo{clientType=" + this.f6664a + ", androidClientInfo=" + this.f6665b + "}";
    }

    private e(a3.o.b bVar, a3.AbstractC0751a abstractC0751a) {
        this.f6664a = bVar;
        this.f6665b = abstractC0751a;
    }
}
