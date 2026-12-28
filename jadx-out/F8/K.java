package F8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class K extends C8.d {

    /* renamed from: h, reason: collision with root package name */
    public static final java.math.BigInteger f777h = F8.I.f772i;

    /* renamed from: g, reason: collision with root package name */
    protected int[] f778g;

    public K(java.math.BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f777h) >= 0) {
            throw new java.lang.IllegalArgumentException("x value invalid for SecP256R1FieldElement");
        }
        this.f778g = F8.J.d(bigInteger);
    }

    @Override // C8.d
    public C8.d a(C8.d dVar) {
        int[] f9 = I8.g.f();
        F8.J.a(this.f778g, ((F8.K) dVar).f778g, f9);
        return new F8.K(f9);
    }

    @Override // C8.d
    public C8.d b() {
        int[] f9 = I8.g.f();
        F8.J.b(this.f778g, f9);
        return new F8.K(f9);
    }

    @Override // C8.d
    public C8.d d(C8.d dVar) {
        int[] f9 = I8.g.f();
        I8.b.d(F8.J.f774a, ((F8.K) dVar).f778g, f9);
        F8.J.e(f9, this.f778g, f9);
        return new F8.K(f9);
    }

    @Override // C8.d
    public int e() {
        return f777h.bitLength();
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof F8.K) {
            return I8.g.k(this.f778g, ((F8.K) obj).f778g);
        }
        return false;
    }

    @Override // C8.d
    public C8.d f() {
        int[] f9 = I8.g.f();
        I8.b.d(F8.J.f774a, this.f778g, f9);
        return new F8.K(f9);
    }

    @Override // C8.d
    public boolean g() {
        return I8.g.r(this.f778g);
    }

    @Override // C8.d
    public boolean h() {
        return I8.g.t(this.f778g);
    }

    public int hashCode() {
        return f777h.hashCode() ^ J8.a.j(this.f778g, 0, 8);
    }

    @Override // C8.d
    public C8.d i(C8.d dVar) {
        int[] f9 = I8.g.f();
        F8.J.e(this.f778g, ((F8.K) dVar).f778g, f9);
        return new F8.K(f9);
    }

    @Override // C8.d
    public C8.d l() {
        int[] f9 = I8.g.f();
        F8.J.g(this.f778g, f9);
        return new F8.K(f9);
    }

    @Override // C8.d
    public C8.d m() {
        int[] iArr = this.f778g;
        if (I8.g.t(iArr) || I8.g.r(iArr)) {
            return this;
        }
        int[] f9 = I8.g.f();
        int[] f10 = I8.g.f();
        F8.J.j(iArr, f9);
        F8.J.e(f9, iArr, f9);
        F8.J.k(f9, 2, f10);
        F8.J.e(f10, f9, f10);
        F8.J.k(f10, 4, f9);
        F8.J.e(f9, f10, f9);
        F8.J.k(f9, 8, f10);
        F8.J.e(f10, f9, f10);
        F8.J.k(f10, 16, f9);
        F8.J.e(f9, f10, f9);
        F8.J.k(f9, 32, f9);
        F8.J.e(f9, iArr, f9);
        F8.J.k(f9, 96, f9);
        F8.J.e(f9, iArr, f9);
        F8.J.k(f9, 94, f9);
        F8.J.j(f9, f10);
        if (I8.g.k(iArr, f10)) {
            return new F8.K(f9);
        }
        return null;
    }

    @Override // C8.d
    public C8.d n() {
        int[] f9 = I8.g.f();
        F8.J.j(this.f778g, f9);
        return new F8.K(f9);
    }

    @Override // C8.d
    public C8.d p(C8.d dVar) {
        int[] f9 = I8.g.f();
        F8.J.m(this.f778g, ((F8.K) dVar).f778g, f9);
        return new F8.K(f9);
    }

    @Override // C8.d
    public boolean q() {
        return I8.g.o(this.f778g, 0) == 1;
    }

    @Override // C8.d
    public java.math.BigInteger r() {
        return I8.g.H(this.f778g);
    }

    protected K(int[] iArr) {
        this.f778g = iArr;
    }
}
