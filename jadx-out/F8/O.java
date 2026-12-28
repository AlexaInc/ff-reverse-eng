package F8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class O extends C8.d {

    /* renamed from: h, reason: collision with root package name */
    public static final java.math.BigInteger f786h = F8.M.f779i;

    /* renamed from: g, reason: collision with root package name */
    protected int[] f787g;

    public O(java.math.BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f786h) >= 0) {
            throw new java.lang.IllegalArgumentException("x value invalid for SecP384R1FieldElement");
        }
        this.f787g = F8.N.e(bigInteger);
    }

    @Override // C8.d
    public C8.d a(C8.d dVar) {
        int[] i9 = I8.m.i(12);
        F8.N.a(this.f787g, ((F8.O) dVar).f787g, i9);
        return new F8.O(i9);
    }

    @Override // C8.d
    public C8.d b() {
        int[] i9 = I8.m.i(12);
        F8.N.c(this.f787g, i9);
        return new F8.O(i9);
    }

    @Override // C8.d
    public C8.d d(C8.d dVar) {
        int[] i9 = I8.m.i(12);
        I8.b.d(F8.N.f782a, ((F8.O) dVar).f787g, i9);
        F8.N.f(i9, this.f787g, i9);
        return new F8.O(i9);
    }

    @Override // C8.d
    public int e() {
        return f786h.bitLength();
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof F8.O) {
            return I8.m.m(12, this.f787g, ((F8.O) obj).f787g);
        }
        return false;
    }

    @Override // C8.d
    public C8.d f() {
        int[] i9 = I8.m.i(12);
        I8.b.d(F8.N.f782a, this.f787g, i9);
        return new F8.O(i9);
    }

    @Override // C8.d
    public boolean g() {
        return I8.m.u(12, this.f787g);
    }

    @Override // C8.d
    public boolean h() {
        return I8.m.v(12, this.f787g);
    }

    public int hashCode() {
        return f786h.hashCode() ^ J8.a.j(this.f787g, 0, 12);
    }

    @Override // C8.d
    public C8.d i(C8.d dVar) {
        int[] i9 = I8.m.i(12);
        F8.N.f(this.f787g, ((F8.O) dVar).f787g, i9);
        return new F8.O(i9);
    }

    @Override // C8.d
    public C8.d l() {
        int[] i9 = I8.m.i(12);
        F8.N.g(this.f787g, i9);
        return new F8.O(i9);
    }

    @Override // C8.d
    public C8.d m() {
        int[] iArr = this.f787g;
        if (I8.m.v(12, iArr) || I8.m.u(12, iArr)) {
            return this;
        }
        int[] i9 = I8.m.i(12);
        int[] i10 = I8.m.i(12);
        int[] i11 = I8.m.i(12);
        int[] i12 = I8.m.i(12);
        F8.N.j(iArr, i9);
        F8.N.f(i9, iArr, i9);
        F8.N.k(i9, 2, i10);
        F8.N.f(i10, i9, i10);
        F8.N.j(i10, i10);
        F8.N.f(i10, iArr, i10);
        F8.N.k(i10, 5, i11);
        F8.N.f(i11, i10, i11);
        F8.N.k(i11, 5, i12);
        F8.N.f(i12, i10, i12);
        F8.N.k(i12, 15, i10);
        F8.N.f(i10, i12, i10);
        F8.N.k(i10, 2, i11);
        F8.N.f(i9, i11, i9);
        F8.N.k(i11, 28, i11);
        F8.N.f(i10, i11, i10);
        F8.N.k(i10, 60, i11);
        F8.N.f(i11, i10, i11);
        F8.N.k(i11, 120, i10);
        F8.N.f(i10, i11, i10);
        F8.N.k(i10, 15, i10);
        F8.N.f(i10, i12, i10);
        F8.N.k(i10, 33, i10);
        F8.N.f(i10, i9, i10);
        F8.N.k(i10, 64, i10);
        F8.N.f(i10, iArr, i10);
        F8.N.k(i10, 30, i9);
        F8.N.j(i9, i10);
        if (I8.m.m(12, iArr, i10)) {
            return new F8.O(i9);
        }
        return null;
    }

    @Override // C8.d
    public C8.d n() {
        int[] i9 = I8.m.i(12);
        F8.N.j(this.f787g, i9);
        return new F8.O(i9);
    }

    @Override // C8.d
    public C8.d p(C8.d dVar) {
        int[] i9 = I8.m.i(12);
        F8.N.m(this.f787g, ((F8.O) dVar).f787g, i9);
        return new F8.O(i9);
    }

    @Override // C8.d
    public boolean q() {
        return I8.m.o(this.f787g, 0) == 1;
    }

    @Override // C8.d
    public java.math.BigInteger r() {
        return I8.m.O(12, this.f787g);
    }

    protected O(int[] iArr) {
        this.f787g = iArr;
    }
}
