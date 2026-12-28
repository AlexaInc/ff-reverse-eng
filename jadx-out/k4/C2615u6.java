package k4;

/* renamed from: k4.u6, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C2615u6 {

    /* renamed from: a, reason: collision with root package name */
    private final k4.EnumC2593s6 f27195a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.Integer f27196b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.Integer f27197c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.Boolean f27198d;

    /* synthetic */ C2615u6(k4.C2582r6 c2582r6, k4.AbstractC2604t6 abstractC2604t6) {
        k4.EnumC2593s6 enumC2593s6;
        java.lang.Integer num;
        enumC2593s6 = c2582r6.f27149a;
        this.f27195a = enumC2593s6;
        num = c2582r6.f27150b;
        this.f27196b = num;
        this.f27197c = null;
        this.f27198d = null;
    }

    public final k4.EnumC2593s6 a() {
        return this.f27195a;
    }

    public final java.lang.Integer b() {
        return this.f27196b;
    }

    public final boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k4.C2615u6)) {
            return false;
        }
        k4.C2615u6 c2615u6 = (k4.C2615u6) obj;
        return z3.AbstractC3517i.a(this.f27195a, c2615u6.f27195a) && z3.AbstractC3517i.a(this.f27196b, c2615u6.f27196b) && z3.AbstractC3517i.a(null, null) && z3.AbstractC3517i.a(null, null);
    }

    public final int hashCode() {
        return z3.AbstractC3517i.b(this.f27195a, this.f27196b, null, null);
    }
}
