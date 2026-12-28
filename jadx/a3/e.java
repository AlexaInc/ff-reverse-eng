package a3;

import a3.o;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class e extends o {

    /* renamed from: a, reason: collision with root package name */
    private final o.b f3865a;

    /* renamed from: b, reason: collision with root package name */
    private final AbstractC0436a f3866b;

    static final class b extends o.a {

        /* renamed from: a, reason: collision with root package name */
        private o.b f3867a;

        /* renamed from: b, reason: collision with root package name */
        private AbstractC0436a f3868b;

        b() {
        }

        @Override // a3.o.a
        public o a() {
            return new e(this.f3867a, this.f3868b);
        }

        @Override // a3.o.a
        public o.a b(AbstractC0436a abstractC0436a) {
            this.f3868b = abstractC0436a;
            return this;
        }

        @Override // a3.o.a
        public o.a c(o.b bVar) {
            this.f3867a = bVar;
            return this;
        }
    }

    @Override // a3.o
    public AbstractC0436a b() {
        return this.f3866b;
    }

    @Override // a3.o
    public o.b c() {
        return this.f3865a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o) {
            o oVar = (o) obj;
            o.b bVar = this.f3865a;
            if (bVar != null ? bVar.equals(oVar.c()) : oVar.c() == null) {
                AbstractC0436a abstractC0436a = this.f3866b;
                if (abstractC0436a != null ? abstractC0436a.equals(oVar.b()) : oVar.b() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        o.b bVar = this.f3865a;
        int hashCode = ((bVar == null ? 0 : bVar.hashCode()) ^ 1000003) * 1000003;
        AbstractC0436a abstractC0436a = this.f3866b;
        return hashCode ^ (abstractC0436a != null ? abstractC0436a.hashCode() : 0);
    }

    public String toString() {
        return "ClientInfo{clientType=" + this.f3865a + ", androidClientInfo=" + this.f3866b + "}";
    }

    private e(o.b bVar, AbstractC0436a abstractC0436a) {
        this.f3865a = bVar;
        this.f3866b = abstractC0436a;
    }
}
