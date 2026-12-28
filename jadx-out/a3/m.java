package a3;

/* loaded from: /home/user/ff_apk/classes.dex */
final class m extends a3.w {

    /* renamed from: a, reason: collision with root package name */
    private final a3.w.c f6713a;

    /* renamed from: b, reason: collision with root package name */
    private final a3.w.b f6714b;

    static final class b extends a3.w.a {

        /* renamed from: a, reason: collision with root package name */
        private a3.w.c f6715a;

        /* renamed from: b, reason: collision with root package name */
        private a3.w.b f6716b;

        b() {
        }

        @Override // a3.w.a
        public a3.w a() {
            return new a3.m(this.f6715a, this.f6716b);
        }

        @Override // a3.w.a
        public a3.w.a b(a3.w.b bVar) {
            this.f6716b = bVar;
            return this;
        }

        @Override // a3.w.a
        public a3.w.a c(a3.w.c cVar) {
            this.f6715a = cVar;
            return this;
        }
    }

    @Override // a3.w
    public a3.w.b b() {
        return this.f6714b;
    }

    @Override // a3.w
    public a3.w.c c() {
        return this.f6713a;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a3.w) {
            a3.w wVar = (a3.w) obj;
            a3.w.c cVar = this.f6713a;
            if (cVar != null ? cVar.equals(wVar.c()) : wVar.c() == null) {
                a3.w.b bVar = this.f6714b;
                if (bVar != null ? bVar.equals(wVar.b()) : wVar.b() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        a3.w.c cVar = this.f6713a;
        int hashCode = ((cVar == null ? 0 : cVar.hashCode()) ^ 1000003) * 1000003;
        a3.w.b bVar = this.f6714b;
        return hashCode ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public java.lang.String toString() {
        return "NetworkConnectionInfo{networkType=" + this.f6713a + ", mobileSubtype=" + this.f6714b + "}";
    }

    private m(a3.w.c cVar, a3.w.b bVar) {
        this.f6713a = cVar;
        this.f6714b = bVar;
    }
}
