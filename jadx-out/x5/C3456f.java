package x5;

/* renamed from: x5.f, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
final class C3456f extends x5.F.d {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.List f32511a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f32512b;

    /* renamed from: x5.f$b */
    static final class b extends x5.F.d.a {

        /* renamed from: a, reason: collision with root package name */
        private java.util.List f32513a;

        /* renamed from: b, reason: collision with root package name */
        private java.lang.String f32514b;

        b() {
        }

        @Override // x5.F.d.a
        public x5.F.d a() {
            java.util.List list = this.f32513a;
            if (list != null) {
                return new x5.C3456f(list, this.f32514b);
            }
            throw new java.lang.IllegalStateException("Missing required properties: files");
        }

        @Override // x5.F.d.a
        public x5.F.d.a b(java.util.List list) {
            if (list == null) {
                throw new java.lang.NullPointerException("Null files");
            }
            this.f32513a = list;
            return this;
        }

        @Override // x5.F.d.a
        public x5.F.d.a c(java.lang.String str) {
            this.f32514b = str;
            return this;
        }
    }

    @Override // x5.F.d
    public java.util.List b() {
        return this.f32511a;
    }

    @Override // x5.F.d
    public java.lang.String c() {
        return this.f32512b;
    }

    public boolean equals(java.lang.Object obj) {
        java.lang.String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof x5.F.d) {
            x5.F.d dVar = (x5.F.d) obj;
            if (this.f32511a.equals(dVar.b()) && ((str = this.f32512b) != null ? str.equals(dVar.c()) : dVar.c() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (this.f32511a.hashCode() ^ 1000003) * 1000003;
        java.lang.String str = this.f32512b;
        return hashCode ^ (str == null ? 0 : str.hashCode());
    }

    public java.lang.String toString() {
        return "FilesPayload{files=" + this.f32511a + ", orgId=" + this.f32512b + "}";
    }

    private C3456f(java.util.List list, java.lang.String str) {
        this.f32511a = list;
        this.f32512b = str;
    }
}
