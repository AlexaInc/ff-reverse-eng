package x5;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class y extends x5.F.e.d.f {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.List f32695a;

    static final class b extends x5.F.e.d.f.a {

        /* renamed from: a, reason: collision with root package name */
        private java.util.List f32696a;

        b() {
        }

        @Override // x5.F.e.d.f.a
        public x5.F.e.d.f a() {
            java.util.List list = this.f32696a;
            if (list != null) {
                return new x5.y(list);
            }
            throw new java.lang.IllegalStateException("Missing required properties: rolloutAssignments");
        }

        @Override // x5.F.e.d.f.a
        public x5.F.e.d.f.a b(java.util.List list) {
            if (list == null) {
                throw new java.lang.NullPointerException("Null rolloutAssignments");
            }
            this.f32696a = list;
            return this;
        }
    }

    @Override // x5.F.e.d.f
    public java.util.List b() {
        return this.f32695a;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof x5.F.e.d.f) {
            return this.f32695a.equals(((x5.F.e.d.f) obj).b());
        }
        return false;
    }

    public int hashCode() {
        return this.f32695a.hashCode() ^ 1000003;
    }

    public java.lang.String toString() {
        return "RolloutsState{rolloutAssignments=" + this.f32695a + "}";
    }

    private y(java.util.List list) {
        this.f32695a = list;
    }
}
