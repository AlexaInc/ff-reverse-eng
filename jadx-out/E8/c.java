package E8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class c extends C8.d {

    /* renamed from: h, reason: collision with root package name */
    public static final java.math.BigInteger f622h = E8.a.f618i;

    /* renamed from: g, reason: collision with root package name */
    protected int[] f623g;

    public c(java.math.BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f622h) >= 0) {
            throw new java.lang.IllegalArgumentException("x value invalid for SM2P256V1FieldElement");
        }
        this.f623g = E8.b.d(bigInteger);
    }

    @Override // C8.d
    public C8.d a(C8.d dVar) {
        int[] f9 = I8.g.f();
        E8.b.a(this.f623g, ((E8.c) dVar).f623g, f9);
        return new E8.c(f9);
    }

    @Override // C8.d
    public C8.d b() {
        int[] f9 = I8.g.f();
        E8.b.b(this.f623g, f9);
        return new E8.c(f9);
    }

    @Override // C8.d
    public C8.d d(C8.d dVar) {
        int[] f9 = I8.g.f();
        I8.b.d(E8.b.f620a, ((E8.c) dVar).f623g, f9);
        E8.b.e(f9, this.f623g, f9);
        return new E8.c(f9);
    }

    @Override // C8.d
    public int e() {
        return f622h.bitLength();
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof E8.c) {
            return I8.g.k(this.f623g, ((E8.c) obj).f623g);
        }
        return false;
    }

    @Override // C8.d
    public C8.d f() {
        int[] f9 = I8.g.f();
        I8.b.d(E8.b.f620a, this.f623g, f9);
        return new E8.c(f9);
    }

    @Override // C8.d
    public boolean g() {
        return I8.g.r(this.f623g);
    }

    @Override // C8.d
    public boolean h() {
        return I8.g.t(this.f623g);
    }

    public int hashCode() {
        return f622h.hashCode() ^ J8.a.j(this.f623g, 0, 8);
    }

    @Override // C8.d
    public C8.d i(C8.d dVar) {
        int[] f9 = I8.g.f();
        E8.b.e(this.f623g, ((E8.c) dVar).f623g, f9);
        return new E8.c(f9);
    }

    @Override // C8.d
    public C8.d l() {
        int[] f9 = I8.g.f();
        E8.b.g(this.f623g, f9);
        return new E8.c(f9);
    }

    @Override // C8.d
    public C8.d m() {
        int[] iArr = this.f623g;
        if (I8.g.t(iArr) || I8.g.r(iArr)) {
            return this;
        }
        int[] f9 = I8.g.f();
        E8.b.j(iArr, f9);
        E8.b.e(f9, iArr, f9);
        int[] f10 = I8.g.f();
        E8.b.k(f9, 2, f10);
        E8.b.e(f10, f9, f10);
        int[] f11 = I8.g.f();
        E8.b.k(f10, 2, f11);
        E8.b.e(f11, f9, f11);
        E8.b.k(f11, 6, f9);
        E8.b.e(f9, f11, f9);
        int[] f12 = I8.g.f();
        E8.b.k(f9, 12, f12);
        E8.b.e(f12, f9, f12);
        E8.b.k(f12, 6, f9);
        E8.b.e(f9, f11, f9);
        E8.b.j(f9, f11);
        E8.b.e(f11, iArr, f11);
        E8.b.k(f11, 31, f12);
        E8.b.e(f12, f11, f9);
        E8.b.k(f12, 32, f12);
        E8.b.e(f12, f9, f12);
        E8.b.k(f12, 62, f12);
        E8.b.e(f12, f9, f12);
        E8.b.k(f12, 4, f12);
        E8.b.e(f12, f10, f12);
        E8.b.k(f12, 32, f12);
        E8.b.e(f12, iArr, f12);
        E8.b.k(f12, 62, f12);
        E8.b.j(f12, f10);
        if (I8.g.k(iArr, f10)) {
            return new E8.c(f12);
        }
        return null;
    }

    @Override // C8.d
    public C8.d n() {
        int[] f9 = I8.g.f();
        E8.b.j(this.f623g, f9);
        return new E8.c(f9);
    }

    @Override // C8.d
    public C8.d p(C8.d dVar) {
        int[] f9 = I8.g.f();
        E8.b.m(this.f623g, ((E8.c) dVar).f623g, f9);
        return new E8.c(f9);
    }

    @Override // C8.d
    public boolean q() {
        return I8.g.o(this.f623g, 0) == 1;
    }

    @Override // C8.d
    public java.math.BigInteger r() {
        return I8.g.H(this.f623g);
    }

    protected c(int[] iArr) {
        this.f623g = iArr;
    }
}
