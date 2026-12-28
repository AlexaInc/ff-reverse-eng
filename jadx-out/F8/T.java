package F8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class T extends C8.d {

    /* renamed from: h, reason: collision with root package name */
    public static final java.math.BigInteger f794h = F8.Q.f789i;

    /* renamed from: g, reason: collision with root package name */
    protected int[] f795g;

    public T(java.math.BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f794h) >= 0) {
            throw new java.lang.IllegalArgumentException("x value invalid for SecP521R1FieldElement");
        }
        this.f795g = F8.S.c(bigInteger);
    }

    @Override // C8.d
    public C8.d a(C8.d dVar) {
        int[] i9 = I8.m.i(17);
        F8.S.a(this.f795g, ((F8.T) dVar).f795g, i9);
        return new F8.T(i9);
    }

    @Override // C8.d
    public C8.d b() {
        int[] i9 = I8.m.i(17);
        F8.S.b(this.f795g, i9);
        return new F8.T(i9);
    }

    @Override // C8.d
    public C8.d d(C8.d dVar) {
        int[] i9 = I8.m.i(17);
        I8.b.d(F8.S.f792a, ((F8.T) dVar).f795g, i9);
        F8.S.f(i9, this.f795g, i9);
        return new F8.T(i9);
    }

    @Override // C8.d
    public int e() {
        return f794h.bitLength();
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof F8.T) {
            return I8.m.m(17, this.f795g, ((F8.T) obj).f795g);
        }
        return false;
    }

    @Override // C8.d
    public C8.d f() {
        int[] i9 = I8.m.i(17);
        I8.b.d(F8.S.f792a, this.f795g, i9);
        return new F8.T(i9);
    }

    @Override // C8.d
    public boolean g() {
        return I8.m.u(17, this.f795g);
    }

    @Override // C8.d
    public boolean h() {
        return I8.m.v(17, this.f795g);
    }

    public int hashCode() {
        return f794h.hashCode() ^ J8.a.j(this.f795g, 0, 17);
    }

    @Override // C8.d
    public C8.d i(C8.d dVar) {
        int[] i9 = I8.m.i(17);
        F8.S.f(this.f795g, ((F8.T) dVar).f795g, i9);
        return new F8.T(i9);
    }

    @Override // C8.d
    public C8.d l() {
        int[] i9 = I8.m.i(17);
        F8.S.g(this.f795g, i9);
        return new F8.T(i9);
    }

    @Override // C8.d
    public C8.d m() {
        int[] iArr = this.f795g;
        if (I8.m.v(17, iArr) || I8.m.u(17, iArr)) {
            return this;
        }
        int[] i9 = I8.m.i(17);
        int[] i10 = I8.m.i(17);
        F8.S.k(iArr, 519, i9);
        F8.S.j(i9, i10);
        if (I8.m.m(17, iArr, i10)) {
            return new F8.T(i9);
        }
        return null;
    }

    @Override // C8.d
    public C8.d n() {
        int[] i9 = I8.m.i(17);
        F8.S.j(this.f795g, i9);
        return new F8.T(i9);
    }

    @Override // C8.d
    public C8.d p(C8.d dVar) {
        int[] i9 = I8.m.i(17);
        F8.S.l(this.f795g, ((F8.T) dVar).f795g, i9);
        return new F8.T(i9);
    }

    @Override // C8.d
    public boolean q() {
        return I8.m.o(this.f795g, 0) == 1;
    }

    @Override // C8.d
    public java.math.BigInteger r() {
        return I8.m.O(17, this.f795g);
    }

    protected T(int[] iArr) {
        this.f795g = iArr;
    }
}
