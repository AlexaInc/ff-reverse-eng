package F8;

/* renamed from: F8.q, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C0464q extends C8.d {

    /* renamed from: h, reason: collision with root package name */
    public static final java.math.BigInteger f840h = F8.C0460o.f835i;

    /* renamed from: g, reason: collision with root package name */
    protected int[] f841g;

    public C0464q(java.math.BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f840h) >= 0) {
            throw new java.lang.IllegalArgumentException("x value invalid for SecP192K1FieldElement");
        }
        this.f841g = F8.AbstractC0462p.c(bigInteger);
    }

    @Override // C8.d
    public C8.d a(C8.d dVar) {
        int[] e9 = I8.e.e();
        F8.AbstractC0462p.a(this.f841g, ((F8.C0464q) dVar).f841g, e9);
        return new F8.C0464q(e9);
    }

    @Override // C8.d
    public C8.d b() {
        int[] e9 = I8.e.e();
        F8.AbstractC0462p.b(this.f841g, e9);
        return new F8.C0464q(e9);
    }

    @Override // C8.d
    public C8.d d(C8.d dVar) {
        int[] e9 = I8.e.e();
        I8.b.d(F8.AbstractC0462p.f837a, ((F8.C0464q) dVar).f841g, e9);
        F8.AbstractC0462p.d(e9, this.f841g, e9);
        return new F8.C0464q(e9);
    }

    @Override // C8.d
    public int e() {
        return f840h.bitLength();
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof F8.C0464q) {
            return I8.e.j(this.f841g, ((F8.C0464q) obj).f841g);
        }
        return false;
    }

    @Override // C8.d
    public C8.d f() {
        int[] e9 = I8.e.e();
        I8.b.d(F8.AbstractC0462p.f837a, this.f841g, e9);
        return new F8.C0464q(e9);
    }

    @Override // C8.d
    public boolean g() {
        return I8.e.q(this.f841g);
    }

    @Override // C8.d
    public boolean h() {
        return I8.e.s(this.f841g);
    }

    public int hashCode() {
        return f840h.hashCode() ^ J8.a.j(this.f841g, 0, 6);
    }

    @Override // C8.d
    public C8.d i(C8.d dVar) {
        int[] e9 = I8.e.e();
        F8.AbstractC0462p.d(this.f841g, ((F8.C0464q) dVar).f841g, e9);
        return new F8.C0464q(e9);
    }

    @Override // C8.d
    public C8.d l() {
        int[] e9 = I8.e.e();
        F8.AbstractC0462p.f(this.f841g, e9);
        return new F8.C0464q(e9);
    }

    @Override // C8.d
    public C8.d m() {
        int[] iArr = this.f841g;
        if (I8.e.s(iArr) || I8.e.q(iArr)) {
            return this;
        }
        int[] e9 = I8.e.e();
        F8.AbstractC0462p.i(iArr, e9);
        F8.AbstractC0462p.d(e9, iArr, e9);
        int[] e10 = I8.e.e();
        F8.AbstractC0462p.i(e9, e10);
        F8.AbstractC0462p.d(e10, iArr, e10);
        int[] e11 = I8.e.e();
        F8.AbstractC0462p.j(e10, 3, e11);
        F8.AbstractC0462p.d(e11, e10, e11);
        F8.AbstractC0462p.j(e11, 2, e11);
        F8.AbstractC0462p.d(e11, e9, e11);
        F8.AbstractC0462p.j(e11, 8, e9);
        F8.AbstractC0462p.d(e9, e11, e9);
        F8.AbstractC0462p.j(e9, 3, e11);
        F8.AbstractC0462p.d(e11, e10, e11);
        int[] e12 = I8.e.e();
        F8.AbstractC0462p.j(e11, 16, e12);
        F8.AbstractC0462p.d(e12, e9, e12);
        F8.AbstractC0462p.j(e12, 35, e9);
        F8.AbstractC0462p.d(e9, e12, e9);
        F8.AbstractC0462p.j(e9, 70, e12);
        F8.AbstractC0462p.d(e12, e9, e12);
        F8.AbstractC0462p.j(e12, 19, e9);
        F8.AbstractC0462p.d(e9, e11, e9);
        F8.AbstractC0462p.j(e9, 20, e9);
        F8.AbstractC0462p.d(e9, e11, e9);
        F8.AbstractC0462p.j(e9, 4, e9);
        F8.AbstractC0462p.d(e9, e10, e9);
        F8.AbstractC0462p.j(e9, 6, e9);
        F8.AbstractC0462p.d(e9, e10, e9);
        F8.AbstractC0462p.i(e9, e9);
        F8.AbstractC0462p.i(e9, e10);
        if (I8.e.j(iArr, e10)) {
            return new F8.C0464q(e9);
        }
        return null;
    }

    @Override // C8.d
    public C8.d n() {
        int[] e9 = I8.e.e();
        F8.AbstractC0462p.i(this.f841g, e9);
        return new F8.C0464q(e9);
    }

    @Override // C8.d
    public C8.d p(C8.d dVar) {
        int[] e9 = I8.e.e();
        F8.AbstractC0462p.k(this.f841g, ((F8.C0464q) dVar).f841g, e9);
        return new F8.C0464q(e9);
    }

    @Override // C8.d
    public boolean q() {
        return I8.e.n(this.f841g, 0) == 1;
    }

    @Override // C8.d
    public java.math.BigInteger r() {
        return I8.e.F(this.f841g);
    }

    protected C0464q(int[] iArr) {
        this.f841g = iArr;
    }
}
