package q5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    private final q5.t f30279a;

    /* renamed from: b, reason: collision with root package name */
    private final int f30280b;

    /* renamed from: c, reason: collision with root package name */
    private final int f30281c;

    private n(java.lang.Class cls, int i9, int i10) {
        this(q5.t.b(cls), i9, i10);
    }

    public static q5.n a(java.lang.Class cls) {
        return new q5.n(cls, 0, 2);
    }

    private static java.lang.String b(int i9) {
        if (i9 == 0) {
            return "direct";
        }
        if (i9 == 1) {
            return "provider";
        }
        if (i9 == 2) {
            return "deferred";
        }
        throw new java.lang.AssertionError("Unsupported injection: " + i9);
    }

    public static q5.n h(java.lang.Class cls) {
        return new q5.n(cls, 0, 0);
    }

    public static q5.n i(java.lang.Class cls) {
        return new q5.n(cls, 0, 1);
    }

    public static q5.n j(q5.t tVar) {
        return new q5.n(tVar, 0, 1);
    }

    public static q5.n k(java.lang.Class cls) {
        return new q5.n(cls, 1, 0);
    }

    public static q5.n l(q5.t tVar) {
        return new q5.n(tVar, 1, 0);
    }

    public static q5.n m(java.lang.Class cls) {
        return new q5.n(cls, 1, 1);
    }

    public static q5.n n(q5.t tVar) {
        return new q5.n(tVar, 1, 1);
    }

    public static q5.n o(java.lang.Class cls) {
        return new q5.n(cls, 2, 0);
    }

    public q5.t c() {
        return this.f30279a;
    }

    public boolean d() {
        return this.f30281c == 2;
    }

    public boolean e() {
        return this.f30281c == 0;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj instanceof q5.n) {
            q5.n nVar = (q5.n) obj;
            if (this.f30279a.equals(nVar.f30279a) && this.f30280b == nVar.f30280b && this.f30281c == nVar.f30281c) {
                return true;
            }
        }
        return false;
    }

    public boolean f() {
        return this.f30280b == 1;
    }

    public boolean g() {
        return this.f30280b == 2;
    }

    public int hashCode() {
        return ((((this.f30279a.hashCode() ^ 1000003) * 1000003) ^ this.f30280b) * 1000003) ^ this.f30281c;
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder("Dependency{anInterface=");
        sb.append(this.f30279a);
        sb.append(", type=");
        int i9 = this.f30280b;
        sb.append(i9 == 1 ? "required" : i9 == 0 ? "optional" : "set");
        sb.append(", injection=");
        sb.append(b(this.f30281c));
        sb.append("}");
        return sb.toString();
    }

    private n(q5.t tVar, int i9, int i10) {
        this.f30279a = (q5.t) q5.s.c(tVar, "Null dependency anInterface.");
        this.f30280b = i9;
        this.f30281c = i10;
    }
}
