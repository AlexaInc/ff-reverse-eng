package a3;

import a3.p;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class f extends p {

    /* renamed from: a, reason: collision with root package name */
    private final s f3869a;

    /* renamed from: b, reason: collision with root package name */
    private final p.b f3870b;

    static final class b extends p.a {

        /* renamed from: a, reason: collision with root package name */
        private s f3871a;

        /* renamed from: b, reason: collision with root package name */
        private p.b f3872b;

        b() {
        }

        @Override // a3.p.a
        public p a() {
            return new f(this.f3871a, this.f3872b);
        }

        @Override // a3.p.a
        public p.a b(s sVar) {
            this.f3871a = sVar;
            return this;
        }

        @Override // a3.p.a
        public p.a c(p.b bVar) {
            this.f3872b = bVar;
            return this;
        }
    }

    @Override // a3.p
    public s b() {
        return this.f3869a;
    }

    @Override // a3.p
    public p.b c() {
        return this.f3870b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p) {
            p pVar = (p) obj;
            s sVar = this.f3869a;
            if (sVar != null ? sVar.equals(pVar.b()) : pVar.b() == null) {
                p.b bVar = this.f3870b;
                if (bVar != null ? bVar.equals(pVar.c()) : pVar.c() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        s sVar = this.f3869a;
        int hashCode = ((sVar == null ? 0 : sVar.hashCode()) ^ 1000003) * 1000003;
        p.b bVar = this.f3870b;
        return hashCode ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "ComplianceData{privacyContext=" + this.f3869a + ", productIdOrigin=" + this.f3870b + "}";
    }

    private f(s sVar, p.b bVar) {
        this.f3869a = sVar;
        this.f3870b = bVar;
    }
}
