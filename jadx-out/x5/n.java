package x5;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class n extends x5.F.e.d.a.b {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.List f32603a;

    /* renamed from: b, reason: collision with root package name */
    private final x5.F.e.d.a.b.c f32604b;

    /* renamed from: c, reason: collision with root package name */
    private final x5.F.a f32605c;

    /* renamed from: d, reason: collision with root package name */
    private final x5.F.e.d.a.b.AbstractC0413d f32606d;

    /* renamed from: e, reason: collision with root package name */
    private final java.util.List f32607e;

    static final class b extends x5.F.e.d.a.b.AbstractC0411b {

        /* renamed from: a, reason: collision with root package name */
        private java.util.List f32608a;

        /* renamed from: b, reason: collision with root package name */
        private x5.F.e.d.a.b.c f32609b;

        /* renamed from: c, reason: collision with root package name */
        private x5.F.a f32610c;

        /* renamed from: d, reason: collision with root package name */
        private x5.F.e.d.a.b.AbstractC0413d f32611d;

        /* renamed from: e, reason: collision with root package name */
        private java.util.List f32612e;

        b() {
        }

        @Override // x5.F.e.d.a.b.AbstractC0411b
        public x5.F.e.d.a.b a() {
            java.util.List list;
            x5.F.e.d.a.b.AbstractC0413d abstractC0413d = this.f32611d;
            if (abstractC0413d != null && (list = this.f32612e) != null) {
                return new x5.n(this.f32608a, this.f32609b, this.f32610c, abstractC0413d, list);
            }
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            if (this.f32611d == null) {
                sb.append(" signal");
            }
            if (this.f32612e == null) {
                sb.append(" binaries");
            }
            throw new java.lang.IllegalStateException("Missing required properties:" + ((java.lang.Object) sb));
        }

        @Override // x5.F.e.d.a.b.AbstractC0411b
        public x5.F.e.d.a.b.AbstractC0411b b(x5.F.a aVar) {
            this.f32610c = aVar;
            return this;
        }

        @Override // x5.F.e.d.a.b.AbstractC0411b
        public x5.F.e.d.a.b.AbstractC0411b c(java.util.List list) {
            if (list == null) {
                throw new java.lang.NullPointerException("Null binaries");
            }
            this.f32612e = list;
            return this;
        }

        @Override // x5.F.e.d.a.b.AbstractC0411b
        public x5.F.e.d.a.b.AbstractC0411b d(x5.F.e.d.a.b.c cVar) {
            this.f32609b = cVar;
            return this;
        }

        @Override // x5.F.e.d.a.b.AbstractC0411b
        public x5.F.e.d.a.b.AbstractC0411b e(x5.F.e.d.a.b.AbstractC0413d abstractC0413d) {
            if (abstractC0413d == null) {
                throw new java.lang.NullPointerException("Null signal");
            }
            this.f32611d = abstractC0413d;
            return this;
        }

        @Override // x5.F.e.d.a.b.AbstractC0411b
        public x5.F.e.d.a.b.AbstractC0411b f(java.util.List list) {
            this.f32608a = list;
            return this;
        }
    }

    @Override // x5.F.e.d.a.b
    public x5.F.a b() {
        return this.f32605c;
    }

    @Override // x5.F.e.d.a.b
    public java.util.List c() {
        return this.f32607e;
    }

    @Override // x5.F.e.d.a.b
    public x5.F.e.d.a.b.c d() {
        return this.f32604b;
    }

    @Override // x5.F.e.d.a.b
    public x5.F.e.d.a.b.AbstractC0413d e() {
        return this.f32606d;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof x5.F.e.d.a.b) {
            x5.F.e.d.a.b bVar = (x5.F.e.d.a.b) obj;
            java.util.List list = this.f32603a;
            if (list != null ? list.equals(bVar.f()) : bVar.f() == null) {
                x5.F.e.d.a.b.c cVar = this.f32604b;
                if (cVar != null ? cVar.equals(bVar.d()) : bVar.d() == null) {
                    x5.F.a aVar = this.f32605c;
                    if (aVar != null ? aVar.equals(bVar.b()) : bVar.b() == null) {
                        if (this.f32606d.equals(bVar.e()) && this.f32607e.equals(bVar.c())) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // x5.F.e.d.a.b
    public java.util.List f() {
        return this.f32603a;
    }

    public int hashCode() {
        java.util.List list = this.f32603a;
        int hashCode = ((list == null ? 0 : list.hashCode()) ^ 1000003) * 1000003;
        x5.F.e.d.a.b.c cVar = this.f32604b;
        int hashCode2 = (hashCode ^ (cVar == null ? 0 : cVar.hashCode())) * 1000003;
        x5.F.a aVar = this.f32605c;
        return ((((hashCode2 ^ (aVar != null ? aVar.hashCode() : 0)) * 1000003) ^ this.f32606d.hashCode()) * 1000003) ^ this.f32607e.hashCode();
    }

    public java.lang.String toString() {
        return "Execution{threads=" + this.f32603a + ", exception=" + this.f32604b + ", appExitInfo=" + this.f32605c + ", signal=" + this.f32606d + ", binaries=" + this.f32607e + "}";
    }

    private n(java.util.List list, x5.F.e.d.a.b.c cVar, x5.F.a aVar, x5.F.e.d.a.b.AbstractC0413d abstractC0413d, java.util.List list2) {
        this.f32603a = list;
        this.f32604b = cVar;
        this.f32605c = aVar;
        this.f32606d = abstractC0413d;
        this.f32607e = list2;
    }
}
