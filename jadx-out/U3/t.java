package U3;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class t {

    /* renamed from: d, reason: collision with root package name */
    public static final U3.t f4953d = new U3.t(new U3.r(null));

    /* renamed from: a, reason: collision with root package name */
    private final boolean f4954a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f4955b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f4956c;

    private t(U3.r rVar) {
        boolean z9;
        boolean z10;
        boolean z11;
        z9 = rVar.f4950a;
        this.f4954a = z9;
        z10 = rVar.f4951b;
        this.f4955b = z10;
        z11 = rVar.f4952c;
        this.f4956c = z11;
    }

    public static U3.r a() {
        return new U3.r(null);
    }

    public final boolean b() {
        return this.f4956c;
    }

    public final boolean c() {
        return this.f4954a;
    }

    public final boolean d() {
        return this.f4955b;
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && U3.t.class == obj.getClass()) {
            U3.t tVar = (U3.t) obj;
            if (this.f4954a == tVar.f4954a && this.f4955b == tVar.f4955b && this.f4956c == tVar.f4956c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f4954a ? 1 : 0) * 31) + (this.f4955b ? 1 : 0)) * 31) + (this.f4956c ? 1 : 0);
    }
}
