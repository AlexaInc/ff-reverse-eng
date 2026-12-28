package F8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class G extends C8.d {

    /* renamed from: h, reason: collision with root package name */
    public static final java.math.BigInteger f768h = F8.E.f762i;

    /* renamed from: g, reason: collision with root package name */
    protected int[] f769g;

    public G(java.math.BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f768h) >= 0) {
            throw new java.lang.IllegalArgumentException("x value invalid for SecP256K1FieldElement");
        }
        this.f769g = F8.F.c(bigInteger);
    }

    @Override // C8.d
    public C8.d a(C8.d dVar) {
        int[] f9 = I8.g.f();
        F8.F.a(this.f769g, ((F8.G) dVar).f769g, f9);
        return new F8.G(f9);
    }

    @Override // C8.d
    public C8.d b() {
        int[] f9 = I8.g.f();
        F8.F.b(this.f769g, f9);
        return new F8.G(f9);
    }

    @Override // C8.d
    public C8.d d(C8.d dVar) {
        int[] f9 = I8.g.f();
        I8.b.d(F8.F.f764a, ((F8.G) dVar).f769g, f9);
        F8.F.d(f9, this.f769g, f9);
        return new F8.G(f9);
    }

    @Override // C8.d
    public int e() {
        return f768h.bitLength();
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof F8.G) {
            return I8.g.k(this.f769g, ((F8.G) obj).f769g);
        }
        return false;
    }

    @Override // C8.d
    public C8.d f() {
        int[] f9 = I8.g.f();
        I8.b.d(F8.F.f764a, this.f769g, f9);
        return new F8.G(f9);
    }

    @Override // C8.d
    public boolean g() {
        return I8.g.r(this.f769g);
    }

    @Override // C8.d
    public boolean h() {
        return I8.g.t(this.f769g);
    }

    public int hashCode() {
        return f768h.hashCode() ^ J8.a.j(this.f769g, 0, 8);
    }

    @Override // C8.d
    public C8.d i(C8.d dVar) {
        int[] f9 = I8.g.f();
        F8.F.d(this.f769g, ((F8.G) dVar).f769g, f9);
        return new F8.G(f9);
    }

    @Override // C8.d
    public C8.d l() {
        int[] f9 = I8.g.f();
        F8.F.f(this.f769g, f9);
        return new F8.G(f9);
    }

    @Override // C8.d
    public C8.d m() {
        int[] iArr = this.f769g;
        if (I8.g.t(iArr) || I8.g.r(iArr)) {
            return this;
        }
        int[] f9 = I8.g.f();
        F8.F.i(iArr, f9);
        F8.F.d(f9, iArr, f9);
        int[] f10 = I8.g.f();
        F8.F.i(f9, f10);
        F8.F.d(f10, iArr, f10);
        int[] f11 = I8.g.f();
        F8.F.j(f10, 3, f11);
        F8.F.d(f11, f10, f11);
        F8.F.j(f11, 3, f11);
        F8.F.d(f11, f10, f11);
        F8.F.j(f11, 2, f11);
        F8.F.d(f11, f9, f11);
        int[] f12 = I8.g.f();
        F8.F.j(f11, 11, f12);
        F8.F.d(f12, f11, f12);
        F8.F.j(f12, 22, f11);
        F8.F.d(f11, f12, f11);
        int[] f13 = I8.g.f();
        F8.F.j(f11, 44, f13);
        F8.F.d(f13, f11, f13);
        int[] f14 = I8.g.f();
        F8.F.j(f13, 88, f14);
        F8.F.d(f14, f13, f14);
        F8.F.j(f14, 44, f13);
        F8.F.d(f13, f11, f13);
        F8.F.j(f13, 3, f11);
        F8.F.d(f11, f10, f11);
        F8.F.j(f11, 23, f11);
        F8.F.d(f11, f12, f11);
        F8.F.j(f11, 6, f11);
        F8.F.d(f11, f9, f11);
        F8.F.j(f11, 2, f11);
        F8.F.i(f11, f9);
        if (I8.g.k(iArr, f9)) {
            return new F8.G(f11);
        }
        return null;
    }

    @Override // C8.d
    public C8.d n() {
        int[] f9 = I8.g.f();
        F8.F.i(this.f769g, f9);
        return new F8.G(f9);
    }

    @Override // C8.d
    public C8.d p(C8.d dVar) {
        int[] f9 = I8.g.f();
        F8.F.k(this.f769g, ((F8.G) dVar).f769g, f9);
        return new F8.G(f9);
    }

    @Override // C8.d
    public boolean q() {
        return I8.g.o(this.f769g, 0) == 1;
    }

    @Override // C8.d
    public java.math.BigInteger r() {
        return I8.g.H(this.f769g);
    }

    protected G(int[] iArr) {
        this.f769g = iArr;
    }
}
