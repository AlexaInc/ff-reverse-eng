package U3;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class t {

    /* renamed from: d, reason: collision with root package name */
    public static final t f2892d = new t(new r(null));

    /* renamed from: a, reason: collision with root package name */
    private final boolean f2893a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f2894b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f2895c;

    private t(r rVar) {
        boolean z5;
        boolean z6;
        boolean z7;
        z5 = rVar.f2889a;
        this.f2893a = z5;
        z6 = rVar.f2890b;
        this.f2894b = z6;
        z7 = rVar.f2891c;
        this.f2895c = z7;
    }

    public static r a() {
        return new r(null);
    }

    public final boolean b() {
        return this.f2895c;
    }

    public final boolean c() {
        return this.f2893a;
    }

    public final boolean d() {
        return this.f2894b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && t.class == obj.getClass()) {
            t tVar = (t) obj;
            if (this.f2893a == tVar.f2893a && this.f2894b == tVar.f2894b && this.f2895c == tVar.f2895c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f2893a ? 1 : 0) * 31) + (this.f2894b ? 1 : 0)) * 31) + (this.f2895c ? 1 : 0);
    }
}
