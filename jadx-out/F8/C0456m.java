package F8;

/* renamed from: F8.m, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C0456m extends C8.d {

    /* renamed from: h, reason: collision with root package name */
    public static final java.math.BigInteger f832h = F8.C0452k.f826i;

    /* renamed from: g, reason: collision with root package name */
    protected int[] f833g;

    public C0456m(java.math.BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f832h) >= 0) {
            throw new java.lang.IllegalArgumentException("x value invalid for SecP160R2FieldElement");
        }
        this.f833g = F8.AbstractC0454l.c(bigInteger);
    }

    @Override // C8.d
    public C8.d a(C8.d dVar) {
        int[] c9 = I8.d.c();
        F8.AbstractC0454l.a(this.f833g, ((F8.C0456m) dVar).f833g, c9);
        return new F8.C0456m(c9);
    }

    @Override // C8.d
    public C8.d b() {
        int[] c9 = I8.d.c();
        F8.AbstractC0454l.b(this.f833g, c9);
        return new F8.C0456m(c9);
    }

    @Override // C8.d
    public C8.d d(C8.d dVar) {
        int[] c9 = I8.d.c();
        I8.b.d(F8.AbstractC0454l.f828a, ((F8.C0456m) dVar).f833g, c9);
        F8.AbstractC0454l.d(c9, this.f833g, c9);
        return new F8.C0456m(c9);
    }

    @Override // C8.d
    public int e() {
        return f832h.bitLength();
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof F8.C0456m) {
            return I8.d.e(this.f833g, ((F8.C0456m) obj).f833g);
        }
        return false;
    }

    @Override // C8.d
    public C8.d f() {
        int[] c9 = I8.d.c();
        I8.b.d(F8.AbstractC0454l.f828a, this.f833g, c9);
        return new F8.C0456m(c9);
    }

    @Override // C8.d
    public boolean g() {
        return I8.d.i(this.f833g);
    }

    @Override // C8.d
    public boolean h() {
        return I8.d.j(this.f833g);
    }

    public int hashCode() {
        return f832h.hashCode() ^ J8.a.j(this.f833g, 0, 5);
    }

    @Override // C8.d
    public C8.d i(C8.d dVar) {
        int[] c9 = I8.d.c();
        F8.AbstractC0454l.d(this.f833g, ((F8.C0456m) dVar).f833g, c9);
        return new F8.C0456m(c9);
    }

    @Override // C8.d
    public C8.d l() {
        int[] c9 = I8.d.c();
        F8.AbstractC0454l.f(this.f833g, c9);
        return new F8.C0456m(c9);
    }

    @Override // C8.d
    public C8.d m() {
        int[] iArr = this.f833g;
        if (I8.d.j(iArr) || I8.d.i(iArr)) {
            return this;
        }
        int[] c9 = I8.d.c();
        F8.AbstractC0454l.i(iArr, c9);
        F8.AbstractC0454l.d(c9, iArr, c9);
        int[] c10 = I8.d.c();
        F8.AbstractC0454l.i(c9, c10);
        F8.AbstractC0454l.d(c10, iArr, c10);
        int[] c11 = I8.d.c();
        F8.AbstractC0454l.i(c10, c11);
        F8.AbstractC0454l.d(c11, iArr, c11);
        int[] c12 = I8.d.c();
        F8.AbstractC0454l.j(c11, 3, c12);
        F8.AbstractC0454l.d(c12, c10, c12);
        F8.AbstractC0454l.j(c12, 7, c11);
        F8.AbstractC0454l.d(c11, c12, c11);
        F8.AbstractC0454l.j(c11, 3, c12);
        F8.AbstractC0454l.d(c12, c10, c12);
        int[] c13 = I8.d.c();
        F8.AbstractC0454l.j(c12, 14, c13);
        F8.AbstractC0454l.d(c13, c11, c13);
        F8.AbstractC0454l.j(c13, 31, c11);
        F8.AbstractC0454l.d(c11, c13, c11);
        F8.AbstractC0454l.j(c11, 62, c13);
        F8.AbstractC0454l.d(c13, c11, c13);
        F8.AbstractC0454l.j(c13, 3, c11);
        F8.AbstractC0454l.d(c11, c10, c11);
        F8.AbstractC0454l.j(c11, 18, c11);
        F8.AbstractC0454l.d(c11, c12, c11);
        F8.AbstractC0454l.j(c11, 2, c11);
        F8.AbstractC0454l.d(c11, iArr, c11);
        F8.AbstractC0454l.j(c11, 3, c11);
        F8.AbstractC0454l.d(c11, c9, c11);
        F8.AbstractC0454l.j(c11, 6, c11);
        F8.AbstractC0454l.d(c11, c10, c11);
        F8.AbstractC0454l.j(c11, 2, c11);
        F8.AbstractC0454l.d(c11, iArr, c11);
        F8.AbstractC0454l.i(c11, c9);
        if (I8.d.e(iArr, c9)) {
            return new F8.C0456m(c11);
        }
        return null;
    }

    @Override // C8.d
    public C8.d n() {
        int[] c9 = I8.d.c();
        F8.AbstractC0454l.i(this.f833g, c9);
        return new F8.C0456m(c9);
    }

    @Override // C8.d
    public C8.d p(C8.d dVar) {
        int[] c9 = I8.d.c();
        F8.AbstractC0454l.k(this.f833g, ((F8.C0456m) dVar).f833g, c9);
        return new F8.C0456m(c9);
    }

    @Override // C8.d
    public boolean q() {
        return I8.d.g(this.f833g, 0) == 1;
    }

    @Override // C8.d
    public java.math.BigInteger r() {
        return I8.d.t(this.f833g);
    }

    protected C0456m(int[] iArr) {
        this.f833g = iArr;
    }
}
