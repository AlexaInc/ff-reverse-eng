package F8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class M0 extends C8.d {

    /* renamed from: g, reason: collision with root package name */
    protected long[] f781g;

    public M0(java.math.BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 409) {
            throw new java.lang.IllegalArgumentException("x value invalid for SecT409FieldElement");
        }
        this.f781g = F8.L0.d(bigInteger);
    }

    @Override // C8.d
    public C8.d a(C8.d dVar) {
        long[] a9 = I8.j.a();
        F8.L0.a(this.f781g, ((F8.M0) dVar).f781g, a9);
        return new F8.M0(a9);
    }

    @Override // C8.d
    public C8.d b() {
        long[] a9 = I8.j.a();
        F8.L0.c(this.f781g, a9);
        return new F8.M0(a9);
    }

    @Override // C8.d
    public C8.d d(C8.d dVar) {
        return i(dVar.f());
    }

    @Override // C8.d
    public int e() {
        return 409;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof F8.M0) {
            return I8.j.c(this.f781g, ((F8.M0) obj).f781g);
        }
        return false;
    }

    @Override // C8.d
    public C8.d f() {
        long[] a9 = I8.j.a();
        F8.L0.j(this.f781g, a9);
        return new F8.M0(a9);
    }

    @Override // C8.d
    public boolean g() {
        return I8.j.e(this.f781g);
    }

    @Override // C8.d
    public boolean h() {
        return I8.j.f(this.f781g);
    }

    public int hashCode() {
        return J8.a.k(this.f781g, 0, 7) ^ 4090087;
    }

    @Override // C8.d
    public C8.d i(C8.d dVar) {
        long[] a9 = I8.j.a();
        F8.L0.k(this.f781g, ((F8.M0) dVar).f781g, a9);
        return new F8.M0(a9);
    }

    @Override // C8.d
    public C8.d j(C8.d dVar, C8.d dVar2, C8.d dVar3) {
        return k(dVar, dVar2, dVar3);
    }

    @Override // C8.d
    public C8.d k(C8.d dVar, C8.d dVar2, C8.d dVar3) {
        long[] jArr = this.f781g;
        long[] jArr2 = ((F8.M0) dVar).f781g;
        long[] jArr3 = ((F8.M0) dVar2).f781g;
        long[] jArr4 = ((F8.M0) dVar3).f781g;
        long[] j9 = I8.m.j(13);
        F8.L0.l(jArr, jArr2, j9);
        F8.L0.l(jArr3, jArr4, j9);
        long[] a9 = I8.j.a();
        F8.L0.m(j9, a9);
        return new F8.M0(a9);
    }

    @Override // C8.d
    public C8.d m() {
        long[] a9 = I8.j.a();
        F8.L0.o(this.f781g, a9);
        return new F8.M0(a9);
    }

    @Override // C8.d
    public C8.d n() {
        long[] a9 = I8.j.a();
        F8.L0.p(this.f781g, a9);
        return new F8.M0(a9);
    }

    @Override // C8.d
    public C8.d o(C8.d dVar, C8.d dVar2) {
        long[] jArr = this.f781g;
        long[] jArr2 = ((F8.M0) dVar).f781g;
        long[] jArr3 = ((F8.M0) dVar2).f781g;
        long[] j9 = I8.m.j(13);
        F8.L0.q(jArr, j9);
        F8.L0.l(jArr2, jArr3, j9);
        long[] a9 = I8.j.a();
        F8.L0.m(j9, a9);
        return new F8.M0(a9);
    }

    @Override // C8.d
    public C8.d p(C8.d dVar) {
        return a(dVar);
    }

    @Override // C8.d
    public boolean q() {
        return (this.f781g[0] & 1) != 0;
    }

    @Override // C8.d
    public java.math.BigInteger r() {
        return I8.j.g(this.f781g);
    }

    protected M0(long[] jArr) {
        this.f781g = jArr;
    }

    @Override // C8.d
    public C8.d l() {
        return this;
    }
}
