package F8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class S0 extends C8.d {

    /* renamed from: g, reason: collision with root package name */
    protected long[] f793g;

    public S0(java.math.BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 571) {
            throw new java.lang.IllegalArgumentException("x value invalid for SecT571FieldElement");
        }
        this.f793g = F8.R0.g(bigInteger);
    }

    @Override // C8.d
    public C8.d a(C8.d dVar) {
        long[] a9 = I8.l.a();
        F8.R0.b(this.f793g, ((F8.S0) dVar).f793g, a9);
        return new F8.S0(a9);
    }

    @Override // C8.d
    public C8.d b() {
        long[] a9 = I8.l.a();
        F8.R0.f(this.f793g, a9);
        return new F8.S0(a9);
    }

    @Override // C8.d
    public C8.d d(C8.d dVar) {
        return i(dVar.f());
    }

    @Override // C8.d
    public int e() {
        return 571;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof F8.S0) {
            return I8.l.c(this.f793g, ((F8.S0) obj).f793g);
        }
        return false;
    }

    @Override // C8.d
    public C8.d f() {
        long[] a9 = I8.l.a();
        F8.R0.k(this.f793g, a9);
        return new F8.S0(a9);
    }

    @Override // C8.d
    public boolean g() {
        return I8.l.e(this.f793g);
    }

    @Override // C8.d
    public boolean h() {
        return I8.l.f(this.f793g);
    }

    public int hashCode() {
        return J8.a.k(this.f793g, 0, 9) ^ 5711052;
    }

    @Override // C8.d
    public C8.d i(C8.d dVar) {
        long[] a9 = I8.l.a();
        F8.R0.l(this.f793g, ((F8.S0) dVar).f793g, a9);
        return new F8.S0(a9);
    }

    @Override // C8.d
    public C8.d j(C8.d dVar, C8.d dVar2, C8.d dVar3) {
        return k(dVar, dVar2, dVar3);
    }

    @Override // C8.d
    public C8.d k(C8.d dVar, C8.d dVar2, C8.d dVar3) {
        long[] jArr = this.f793g;
        long[] jArr2 = ((F8.S0) dVar).f793g;
        long[] jArr3 = ((F8.S0) dVar2).f793g;
        long[] jArr4 = ((F8.S0) dVar3).f793g;
        long[] b9 = I8.l.b();
        F8.R0.m(jArr, jArr2, b9);
        F8.R0.m(jArr3, jArr4, b9);
        long[] a9 = I8.l.a();
        F8.R0.p(b9, a9);
        return new F8.S0(a9);
    }

    @Override // C8.d
    public C8.d m() {
        long[] a9 = I8.l.a();
        F8.R0.r(this.f793g, a9);
        return new F8.S0(a9);
    }

    @Override // C8.d
    public C8.d n() {
        long[] a9 = I8.l.a();
        F8.R0.s(this.f793g, a9);
        return new F8.S0(a9);
    }

    @Override // C8.d
    public C8.d o(C8.d dVar, C8.d dVar2) {
        long[] jArr = this.f793g;
        long[] jArr2 = ((F8.S0) dVar).f793g;
        long[] jArr3 = ((F8.S0) dVar2).f793g;
        long[] b9 = I8.l.b();
        F8.R0.t(jArr, b9);
        F8.R0.m(jArr2, jArr3, b9);
        long[] a9 = I8.l.a();
        F8.R0.p(b9, a9);
        return new F8.S0(a9);
    }

    @Override // C8.d
    public C8.d p(C8.d dVar) {
        return a(dVar);
    }

    @Override // C8.d
    public boolean q() {
        return (this.f793g[0] & 1) != 0;
    }

    @Override // C8.d
    public java.math.BigInteger r() {
        return I8.l.g(this.f793g);
    }

    protected S0(long[] jArr) {
        this.f793g = jArr;
    }

    @Override // C8.d
    public C8.d l() {
        return this;
    }
}
