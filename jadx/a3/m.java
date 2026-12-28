package a3;

import a3.w;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class m extends w {

    /* renamed from: a, reason: collision with root package name */
    private final w.c f3914a;

    /* renamed from: b, reason: collision with root package name */
    private final w.b f3915b;

    static final class b extends w.a {

        /* renamed from: a, reason: collision with root package name */
        private w.c f3916a;

        /* renamed from: b, reason: collision with root package name */
        private w.b f3917b;

        b() {
        }

        @Override // a3.w.a
        public w a() {
            return new m(this.f3916a, this.f3917b);
        }

        @Override // a3.w.a
        public w.a b(w.b bVar) {
            this.f3917b = bVar;
            return this;
        }

        @Override // a3.w.a
        public w.a c(w.c cVar) {
            this.f3916a = cVar;
            return this;
        }
    }

    @Override // a3.w
    public w.b b() {
        return this.f3915b;
    }

    @Override // a3.w
    public w.c c() {
        return this.f3914a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof w) {
            w wVar = (w) obj;
            w.c cVar = this.f3914a;
            if (cVar != null ? cVar.equals(wVar.c()) : wVar.c() == null) {
                w.b bVar = this.f3915b;
                if (bVar != null ? bVar.equals(wVar.b()) : wVar.b() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        w.c cVar = this.f3914a;
        int hashCode = ((cVar == null ? 0 : cVar.hashCode()) ^ 1000003) * 1000003;
        w.b bVar = this.f3915b;
        return hashCode ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "NetworkConnectionInfo{networkType=" + this.f3914a + ", mobileSubtype=" + this.f3915b + "}";
    }

    private m(w.c cVar, w.b bVar) {
        this.f3914a = cVar;
        this.f3915b = bVar;
    }
}
