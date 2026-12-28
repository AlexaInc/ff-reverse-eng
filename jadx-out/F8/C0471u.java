package F8;

/* renamed from: F8.u, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C0471u extends C8.d {

    /* renamed from: h, reason: collision with root package name */
    public static final java.math.BigInteger f850h = F8.C0467s.f844i;

    /* renamed from: g, reason: collision with root package name */
    protected int[] f851g;

    public C0471u(java.math.BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f850h) >= 0) {
            throw new java.lang.IllegalArgumentException("x value invalid for SecP192R1FieldElement");
        }
        this.f851g = F8.AbstractC0469t.d(bigInteger);
    }

    @Override // C8.d
    public C8.d a(C8.d dVar) {
        int[] e9 = I8.e.e();
        F8.AbstractC0469t.a(this.f851g, ((F8.C0471u) dVar).f851g, e9);
        return new F8.C0471u(e9);
    }

    @Override // C8.d
    public C8.d b() {
        int[] e9 = I8.e.e();
        F8.AbstractC0469t.b(this.f851g, e9);
        return new F8.C0471u(e9);
    }

    @Override // C8.d
    public C8.d d(C8.d dVar) {
        int[] e9 = I8.e.e();
        I8.b.d(F8.AbstractC0469t.f846a, ((F8.C0471u) dVar).f851g, e9);
        F8.AbstractC0469t.e(e9, this.f851g, e9);
        return new F8.C0471u(e9);
    }

    @Override // C8.d
    public int e() {
        return f850h.bitLength();
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof F8.C0471u) {
            return I8.e.j(this.f851g, ((F8.C0471u) obj).f851g);
        }
        return false;
    }

    @Override // C8.d
    public C8.d f() {
        int[] e9 = I8.e.e();
        I8.b.d(F8.AbstractC0469t.f846a, this.f851g, e9);
        return new F8.C0471u(e9);
    }

    @Override // C8.d
    public boolean g() {
        return I8.e.q(this.f851g);
    }

    @Override // C8.d
    public boolean h() {
        return I8.e.s(this.f851g);
    }

    public int hashCode() {
        return f850h.hashCode() ^ J8.a.j(this.f851g, 0, 6);
    }

    @Override // C8.d
    public C8.d i(C8.d dVar) {
        int[] e9 = I8.e.e();
        F8.AbstractC0469t.e(this.f851g, ((F8.C0471u) dVar).f851g, e9);
        return new F8.C0471u(e9);
    }

    @Override // C8.d
    public C8.d l() {
        int[] e9 = I8.e.e();
        F8.AbstractC0469t.g(this.f851g, e9);
        return new F8.C0471u(e9);
    }

    @Override // C8.d
    public C8.d m() {
        int[] iArr = this.f851g;
        if (I8.e.s(iArr) || I8.e.q(iArr)) {
            return this;
        }
        int[] e9 = I8.e.e();
        int[] e10 = I8.e.e();
        F8.AbstractC0469t.j(iArr, e9);
        F8.AbstractC0469t.e(e9, iArr, e9);
        F8.AbstractC0469t.k(e9, 2, e10);
        F8.AbstractC0469t.e(e10, e9, e10);
        F8.AbstractC0469t.k(e10, 4, e9);
        F8.AbstractC0469t.e(e9, e10, e9);
        F8.AbstractC0469t.k(e9, 8, e10);
        F8.AbstractC0469t.e(e10, e9, e10);
        F8.AbstractC0469t.k(e10, 16, e9);
        F8.AbstractC0469t.e(e9, e10, e9);
        F8.AbstractC0469t.k(e9, 32, e10);
        F8.AbstractC0469t.e(e10, e9, e10);
        F8.AbstractC0469t.k(e10, 64, e9);
        F8.AbstractC0469t.e(e9, e10, e9);
        F8.AbstractC0469t.k(e9, 62, e9);
        F8.AbstractC0469t.j(e9, e10);
        if (I8.e.j(iArr, e10)) {
            return new F8.C0471u(e9);
        }
        return null;
    }

    @Override // C8.d
    public C8.d n() {
        int[] e9 = I8.e.e();
        F8.AbstractC0469t.j(this.f851g, e9);
        return new F8.C0471u(e9);
    }

    @Override // C8.d
    public C8.d p(C8.d dVar) {
        int[] e9 = I8.e.e();
        F8.AbstractC0469t.m(this.f851g, ((F8.C0471u) dVar).f851g, e9);
        return new F8.C0471u(e9);
    }

    @Override // C8.d
    public boolean q() {
        return I8.e.n(this.f851g, 0) == 1;
    }

    @Override // C8.d
    public java.math.BigInteger r() {
        return I8.e.F(this.f851g);
    }

    protected C0471u(int[] iArr) {
        this.f851g = iArr;
    }
}
