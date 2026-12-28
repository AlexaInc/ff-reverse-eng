package F8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class C0 extends C8.d {

    /* renamed from: g, reason: collision with root package name */
    protected long[] f760g;

    public C0(java.math.BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 239) {
            throw new java.lang.IllegalArgumentException("x value invalid for SecT239FieldElement");
        }
        this.f760g = F8.B0.d(bigInteger);
    }

    @Override // C8.d
    public C8.d a(C8.d dVar) {
        long[] g9 = I8.g.g();
        F8.B0.a(this.f760g, ((F8.C0) dVar).f760g, g9);
        return new F8.C0(g9);
    }

    @Override // C8.d
    public C8.d b() {
        long[] g9 = I8.g.g();
        F8.B0.c(this.f760g, g9);
        return new F8.C0(g9);
    }

    @Override // C8.d
    public C8.d d(C8.d dVar) {
        return i(dVar.f());
    }

    @Override // C8.d
    public int e() {
        return 239;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof F8.C0) {
            return I8.g.l(this.f760g, ((F8.C0) obj).f760g);
        }
        return false;
    }

    @Override // C8.d
    public C8.d f() {
        long[] g9 = I8.g.g();
        F8.B0.j(this.f760g, g9);
        return new F8.C0(g9);
    }

    @Override // C8.d
    public boolean g() {
        return I8.g.s(this.f760g);
    }

    @Override // C8.d
    public boolean h() {
        return I8.g.u(this.f760g);
    }

    public int hashCode() {
        return J8.a.k(this.f760g, 0, 4) ^ 23900158;
    }

    @Override // C8.d
    public C8.d i(C8.d dVar) {
        long[] g9 = I8.g.g();
        F8.B0.k(this.f760g, ((F8.C0) dVar).f760g, g9);
        return new F8.C0(g9);
    }

    @Override // C8.d
    public C8.d j(C8.d dVar, C8.d dVar2, C8.d dVar3) {
        return k(dVar, dVar2, dVar3);
    }

    @Override // C8.d
    public C8.d k(C8.d dVar, C8.d dVar2, C8.d dVar3) {
        long[] jArr = this.f760g;
        long[] jArr2 = ((F8.C0) dVar).f760g;
        long[] jArr3 = ((F8.C0) dVar2).f760g;
        long[] jArr4 = ((F8.C0) dVar3).f760g;
        long[] i9 = I8.g.i();
        F8.B0.l(jArr, jArr2, i9);
        F8.B0.l(jArr3, jArr4, i9);
        long[] g9 = I8.g.g();
        F8.B0.m(i9, g9);
        return new F8.C0(g9);
    }

    @Override // C8.d
    public C8.d m() {
        long[] g9 = I8.g.g();
        F8.B0.o(this.f760g, g9);
        return new F8.C0(g9);
    }

    @Override // C8.d
    public C8.d n() {
        long[] g9 = I8.g.g();
        F8.B0.p(this.f760g, g9);
        return new F8.C0(g9);
    }

    @Override // C8.d
    public C8.d o(C8.d dVar, C8.d dVar2) {
        long[] jArr = this.f760g;
        long[] jArr2 = ((F8.C0) dVar).f760g;
        long[] jArr3 = ((F8.C0) dVar2).f760g;
        long[] i9 = I8.g.i();
        F8.B0.q(jArr, i9);
        F8.B0.l(jArr2, jArr3, i9);
        long[] g9 = I8.g.g();
        F8.B0.m(i9, g9);
        return new F8.C0(g9);
    }

    @Override // C8.d
    public C8.d p(C8.d dVar) {
        return a(dVar);
    }

    @Override // C8.d
    public boolean q() {
        return (this.f760g[0] & 1) != 0;
    }

    @Override // C8.d
    public java.math.BigInteger r() {
        return I8.g.I(this.f760g);
    }

    protected C0(long[] jArr) {
        this.f760g = jArr;
    }

    @Override // C8.d
    public C8.d l() {
        return this;
    }
}
