package x5;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class m extends x5.F.e.d.a {

    /* renamed from: a, reason: collision with root package name */
    private final x5.F.e.d.a.b f32588a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.List f32589b;

    /* renamed from: c, reason: collision with root package name */
    private final java.util.List f32590c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.Boolean f32591d;

    /* renamed from: e, reason: collision with root package name */
    private final x5.F.e.d.a.c f32592e;

    /* renamed from: f, reason: collision with root package name */
    private final java.util.List f32593f;

    /* renamed from: g, reason: collision with root package name */
    private final int f32594g;

    static final class b extends x5.F.e.d.a.AbstractC0408a {

        /* renamed from: a, reason: collision with root package name */
        private x5.F.e.d.a.b f32595a;

        /* renamed from: b, reason: collision with root package name */
        private java.util.List f32596b;

        /* renamed from: c, reason: collision with root package name */
        private java.util.List f32597c;

        /* renamed from: d, reason: collision with root package name */
        private java.lang.Boolean f32598d;

        /* renamed from: e, reason: collision with root package name */
        private x5.F.e.d.a.c f32599e;

        /* renamed from: f, reason: collision with root package name */
        private java.util.List f32600f;

        /* renamed from: g, reason: collision with root package name */
        private int f32601g;

        /* renamed from: h, reason: collision with root package name */
        private byte f32602h;

        @Override // x5.F.e.d.a.AbstractC0408a
        public x5.F.e.d.a a() {
            x5.F.e.d.a.b bVar;
            if (this.f32602h == 1 && (bVar = this.f32595a) != null) {
                return new x5.m(bVar, this.f32596b, this.f32597c, this.f32598d, this.f32599e, this.f32600f, this.f32601g);
            }
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            if (this.f32595a == null) {
                sb.append(" execution");
            }
            if ((1 & this.f32602h) == 0) {
                sb.append(" uiOrientation");
            }
            throw new java.lang.IllegalStateException("Missing required properties:" + ((java.lang.Object) sb));
        }

        @Override // x5.F.e.d.a.AbstractC0408a
        public x5.F.e.d.a.AbstractC0408a b(java.util.List list) {
            this.f32600f = list;
            return this;
        }

        @Override // x5.F.e.d.a.AbstractC0408a
        public x5.F.e.d.a.AbstractC0408a c(java.lang.Boolean bool) {
            this.f32598d = bool;
            return this;
        }

        @Override // x5.F.e.d.a.AbstractC0408a
        public x5.F.e.d.a.AbstractC0408a d(x5.F.e.d.a.c cVar) {
            this.f32599e = cVar;
            return this;
        }

        @Override // x5.F.e.d.a.AbstractC0408a
        public x5.F.e.d.a.AbstractC0408a e(java.util.List list) {
            this.f32596b = list;
            return this;
        }

        @Override // x5.F.e.d.a.AbstractC0408a
        public x5.F.e.d.a.AbstractC0408a f(x5.F.e.d.a.b bVar) {
            if (bVar == null) {
                throw new java.lang.NullPointerException("Null execution");
            }
            this.f32595a = bVar;
            return this;
        }

        @Override // x5.F.e.d.a.AbstractC0408a
        public x5.F.e.d.a.AbstractC0408a g(java.util.List list) {
            this.f32597c = list;
            return this;
        }

        @Override // x5.F.e.d.a.AbstractC0408a
        public x5.F.e.d.a.AbstractC0408a h(int i9) {
            this.f32601g = i9;
            this.f32602h = (byte) (this.f32602h | 1);
            return this;
        }

        b() {
        }

        private b(x5.F.e.d.a aVar) {
            this.f32595a = aVar.f();
            this.f32596b = aVar.e();
            this.f32597c = aVar.g();
            this.f32598d = aVar.c();
            this.f32599e = aVar.d();
            this.f32600f = aVar.b();
            this.f32601g = aVar.h();
            this.f32602h = (byte) 1;
        }
    }

    @Override // x5.F.e.d.a
    public java.util.List b() {
        return this.f32593f;
    }

    @Override // x5.F.e.d.a
    public java.lang.Boolean c() {
        return this.f32591d;
    }

    @Override // x5.F.e.d.a
    public x5.F.e.d.a.c d() {
        return this.f32592e;
    }

    @Override // x5.F.e.d.a
    public java.util.List e() {
        return this.f32589b;
    }

    public boolean equals(java.lang.Object obj) {
        java.util.List list;
        java.util.List list2;
        java.lang.Boolean bool;
        x5.F.e.d.a.c cVar;
        java.util.List list3;
        if (obj == this) {
            return true;
        }
        if (obj instanceof x5.F.e.d.a) {
            x5.F.e.d.a aVar = (x5.F.e.d.a) obj;
            if (this.f32588a.equals(aVar.f()) && ((list = this.f32589b) != null ? list.equals(aVar.e()) : aVar.e() == null) && ((list2 = this.f32590c) != null ? list2.equals(aVar.g()) : aVar.g() == null) && ((bool = this.f32591d) != null ? bool.equals(aVar.c()) : aVar.c() == null) && ((cVar = this.f32592e) != null ? cVar.equals(aVar.d()) : aVar.d() == null) && ((list3 = this.f32593f) != null ? list3.equals(aVar.b()) : aVar.b() == null) && this.f32594g == aVar.h()) {
                return true;
            }
        }
        return false;
    }

    @Override // x5.F.e.d.a
    public x5.F.e.d.a.b f() {
        return this.f32588a;
    }

    @Override // x5.F.e.d.a
    public java.util.List g() {
        return this.f32590c;
    }

    @Override // x5.F.e.d.a
    public int h() {
        return this.f32594g;
    }

    public int hashCode() {
        int hashCode = (this.f32588a.hashCode() ^ 1000003) * 1000003;
        java.util.List list = this.f32589b;
        int hashCode2 = (hashCode ^ (list == null ? 0 : list.hashCode())) * 1000003;
        java.util.List list2 = this.f32590c;
        int hashCode3 = (hashCode2 ^ (list2 == null ? 0 : list2.hashCode())) * 1000003;
        java.lang.Boolean bool = this.f32591d;
        int hashCode4 = (hashCode3 ^ (bool == null ? 0 : bool.hashCode())) * 1000003;
        x5.F.e.d.a.c cVar = this.f32592e;
        int hashCode5 = (hashCode4 ^ (cVar == null ? 0 : cVar.hashCode())) * 1000003;
        java.util.List list3 = this.f32593f;
        return ((hashCode5 ^ (list3 != null ? list3.hashCode() : 0)) * 1000003) ^ this.f32594g;
    }

    @Override // x5.F.e.d.a
    public x5.F.e.d.a.AbstractC0408a i() {
        return new x5.m.b(this);
    }

    public java.lang.String toString() {
        return "Application{execution=" + this.f32588a + ", customAttributes=" + this.f32589b + ", internalKeys=" + this.f32590c + ", background=" + this.f32591d + ", currentProcessDetails=" + this.f32592e + ", appProcessDetails=" + this.f32593f + ", uiOrientation=" + this.f32594g + "}";
    }

    private m(x5.F.e.d.a.b bVar, java.util.List list, java.util.List list2, java.lang.Boolean bool, x5.F.e.d.a.c cVar, java.util.List list3, int i9) {
        this.f32588a = bVar;
        this.f32589b = list;
        this.f32590c = list2;
        this.f32591d = bool;
        this.f32592e = cVar;
        this.f32593f = list3;
        this.f32594g = i9;
    }
}
