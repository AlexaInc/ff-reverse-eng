package k4;

/* renamed from: k4.y6, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C2659y6 {

    /* renamed from: a, reason: collision with root package name */
    private java.lang.Long f27262a;

    /* renamed from: b, reason: collision with root package name */
    private k4.L6 f27263b;

    /* renamed from: c, reason: collision with root package name */
    private java.lang.Boolean f27264c;

    /* renamed from: d, reason: collision with root package name */
    private java.lang.Boolean f27265d;

    /* renamed from: e, reason: collision with root package name */
    private java.lang.Boolean f27266e;

    public final k4.C2659y6 a(java.lang.Boolean bool) {
        this.f27265d = bool;
        return this;
    }

    public final k4.C2659y6 b(java.lang.Boolean bool) {
        this.f27266e = bool;
        return this;
    }

    public final k4.C2659y6 c(java.lang.Long l9) {
        this.f27262a = java.lang.Long.valueOf(l9.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final k4.C2659y6 d(k4.L6 l62) {
        this.f27263b = l62;
        return this;
    }

    public final k4.C2659y6 e(java.lang.Boolean bool) {
        this.f27264c = bool;
        return this;
    }

    public final k4.A6 f() {
        return new k4.A6(this, null);
    }
}
