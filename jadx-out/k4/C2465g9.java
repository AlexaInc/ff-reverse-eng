package k4;

/* renamed from: k4.g9, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C2465g9 {

    /* renamed from: a, reason: collision with root package name */
    private final k4.AbstractC2467h0 f27053a;

    /* synthetic */ C2465g9(k4.C2443e9 c2443e9, k4.AbstractC2454f9 abstractC2454f9) {
        k4.AbstractC2467h0 abstractC2467h0;
        abstractC2467h0 = c2443e9.f27040a;
        this.f27053a = abstractC2467h0;
    }

    public final k4.AbstractC2467h0 a() {
        return this.f27053a;
    }

    public final boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k4.C2465g9) {
            return z3.AbstractC3517i.a(this.f27053a, ((k4.C2465g9) obj).f27053a);
        }
        return false;
    }

    public final int hashCode() {
        return z3.AbstractC3517i.b(this.f27053a);
    }
}
