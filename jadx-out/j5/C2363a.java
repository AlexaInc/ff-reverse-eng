package j5;

/* renamed from: j5.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C2363a {

    /* renamed from: b, reason: collision with root package name */
    public static final j5.C2363a f26071b = a().a();

    /* renamed from: a, reason: collision with root package name */
    private final java.util.Map f26072a;

    /* renamed from: j5.a$b */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private java.util.HashMap f26073a = new java.util.HashMap();

        public j5.C2363a a() {
            if (this.f26073a == null) {
                throw new java.lang.IllegalStateException("cannot call build() twice");
            }
            j5.C2363a c2363a = new j5.C2363a(j$.util.DesugarCollections.unmodifiableMap(this.f26073a));
            this.f26073a = null;
            return c2363a;
        }
    }

    public static j5.C2363a.b a() {
        return new j5.C2363a.b();
    }

    public java.util.Map b() {
        return this.f26072a;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj instanceof j5.C2363a) {
            return this.f26072a.equals(((j5.C2363a) obj).f26072a);
        }
        return false;
    }

    public int hashCode() {
        return this.f26072a.hashCode();
    }

    public java.lang.String toString() {
        return this.f26072a.toString();
    }

    private C2363a(java.util.Map map) {
        this.f26072a = map;
    }
}
