package k4;

/* renamed from: k4.c1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C2413c1 {

    /* renamed from: a, reason: collision with root package name */
    private final k4.L6 f26996a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.Boolean f26997b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.Boolean f26998c;

    /* renamed from: d, reason: collision with root package name */
    private final k4.C2615u6 f26999d;

    /* renamed from: e, reason: collision with root package name */
    private final k4.C2465g9 f27000e;

    /* renamed from: f, reason: collision with root package name */
    private final k4.AbstractC2467h0 f27001f;

    /* renamed from: g, reason: collision with root package name */
    private final k4.AbstractC2467h0 f27002g;

    /* synthetic */ C2413c1(k4.C2391a1 c2391a1, k4.AbstractC2402b1 abstractC2402b1) {
        k4.L6 l62;
        java.lang.Boolean bool;
        k4.C2465g9 c2465g9;
        k4.AbstractC2467h0 abstractC2467h0;
        k4.AbstractC2467h0 abstractC2467h02;
        l62 = c2391a1.f26977a;
        this.f26996a = l62;
        this.f26997b = null;
        bool = c2391a1.f26978b;
        this.f26998c = bool;
        this.f26999d = null;
        c2465g9 = c2391a1.f26979c;
        this.f27000e = c2465g9;
        abstractC2467h0 = c2391a1.f26980d;
        this.f27001f = abstractC2467h0;
        abstractC2467h02 = c2391a1.f26981e;
        this.f27002g = abstractC2467h02;
    }

    public final k4.AbstractC2467h0 a() {
        return this.f27001f;
    }

    public final k4.AbstractC2467h0 b() {
        return this.f27002g;
    }

    public final k4.L6 c() {
        return this.f26996a;
    }

    public final k4.C2465g9 d() {
        return this.f27000e;
    }

    public final java.lang.Boolean e() {
        return this.f26998c;
    }

    public final boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k4.C2413c1)) {
            return false;
        }
        k4.C2413c1 c2413c1 = (k4.C2413c1) obj;
        return z3.AbstractC3517i.a(this.f26996a, c2413c1.f26996a) && z3.AbstractC3517i.a(null, null) && z3.AbstractC3517i.a(this.f26998c, c2413c1.f26998c) && z3.AbstractC3517i.a(null, null) && z3.AbstractC3517i.a(this.f27000e, c2413c1.f27000e) && z3.AbstractC3517i.a(this.f27001f, c2413c1.f27001f) && z3.AbstractC3517i.a(this.f27002g, c2413c1.f27002g);
    }

    public final int hashCode() {
        return z3.AbstractC3517i.b(this.f26996a, null, this.f26998c, null, this.f27000e, this.f27001f, this.f27002g);
    }
}
