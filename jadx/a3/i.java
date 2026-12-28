package a3;

import a3.s;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class i extends s {

    /* renamed from: a, reason: collision with root package name */
    private final r f3879a;

    static final class b extends s.a {

        /* renamed from: a, reason: collision with root package name */
        private r f3880a;

        b() {
        }

        @Override // a3.s.a
        public s a() {
            return new i(this.f3880a);
        }

        @Override // a3.s.a
        public s.a b(r rVar) {
            this.f3880a = rVar;
            return this;
        }
    }

    @Override // a3.s
    public r b() {
        return this.f3879a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        r rVar = this.f3879a;
        r b5 = ((s) obj).b();
        return rVar == null ? b5 == null : rVar.equals(b5);
    }

    public int hashCode() {
        r rVar = this.f3879a;
        return (rVar == null ? 0 : rVar.hashCode()) ^ 1000003;
    }

    public String toString() {
        return "ExternalPrivacyContext{prequest=" + this.f3879a + "}";
    }

    private i(r rVar) {
        this.f3879a = rVar;
    }
}
