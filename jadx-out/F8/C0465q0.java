package F8;

/* renamed from: F8.q0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C0465q0 extends C8.d {

    /* renamed from: g, reason: collision with root package name */
    protected long[] f842g;

    public C0465q0(java.math.BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 193) {
            throw new java.lang.IllegalArgumentException("x value invalid for SecT193FieldElement");
        }
        this.f842g = F8.AbstractC0463p0.d(bigInteger);
    }

    @Override // C8.d
    public C8.d a(C8.d dVar) {
        long[] g9 = I8.g.g();
        F8.AbstractC0463p0.a(this.f842g, ((F8.C0465q0) dVar).f842g, g9);
        return new F8.C0465q0(g9);
    }

    @Override // C8.d
    public C8.d b() {
        long[] g9 = I8.g.g();
        F8.AbstractC0463p0.c(this.f842g, g9);
        return new F8.C0465q0(g9);
    }

    @Override // C8.d
    public C8.d d(C8.d dVar) {
        return i(dVar.f());
    }

    @Override // C8.d
    public int e() {
        return 193;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof F8.C0465q0) {
            return I8.g.l(this.f842g, ((F8.C0465q0) obj).f842g);
        }
        return false;
    }

    @Override // C8.d
    public C8.d f() {
        long[] g9 = I8.g.g();
        F8.AbstractC0463p0.j(this.f842g, g9);
        return new F8.C0465q0(g9);
    }

    @Override // C8.d
    public boolean g() {
        return I8.g.s(this.f842g);
    }

    @Override // C8.d
    public boolean h() {
        return I8.g.u(this.f842g);
    }

    public int hashCode() {
        return J8.a.k(this.f842g, 0, 4) ^ 1930015;
    }

    @Override // C8.d
    public C8.d i(C8.d dVar) {
        long[] g9 = I8.g.g();
        F8.AbstractC0463p0.k(this.f842g, ((F8.C0465q0) dVar).f842g, g9);
        return new F8.C0465q0(g9);
    }

    @Override // C8.d
    public C8.d j(C8.d dVar, C8.d dVar2, C8.d dVar3) {
        return k(dVar, dVar2, dVar3);
    }

    @Override // C8.d
    public C8.d k(C8.d dVar, C8.d dVar2, C8.d dVar3) {
        long[] jArr = this.f842g;
        long[] jArr2 = ((F8.C0465q0) dVar).f842g;
        long[] jArr3 = ((F8.C0465q0) dVar2).f842g;
        long[] jArr4 = ((F8.C0465q0) dVar3).f842g;
        long[] i9 = I8.g.i();
        F8.AbstractC0463p0.l(jArr, jArr2, i9);
        F8.AbstractC0463p0.l(jArr3, jArr4, i9);
        long[] g9 = I8.g.g();
        F8.AbstractC0463p0.m(i9, g9);
        return new F8.C0465q0(g9);
    }

    @Override // C8.d
    public C8.d m() {
        long[] g9 = I8.g.g();
        F8.AbstractC0463p0.o(this.f842g, g9);
        return new F8.C0465q0(g9);
    }

    @Override // C8.d
    public C8.d n() {
        long[] g9 = I8.g.g();
        F8.AbstractC0463p0.p(this.f842g, g9);
        return new F8.C0465q0(g9);
    }

    @Override // C8.d
    public C8.d o(C8.d dVar, C8.d dVar2) {
        long[] jArr = this.f842g;
        long[] jArr2 = ((F8.C0465q0) dVar).f842g;
        long[] jArr3 = ((F8.C0465q0) dVar2).f842g;
        long[] i9 = I8.g.i();
        F8.AbstractC0463p0.q(jArr, i9);
        F8.AbstractC0463p0.l(jArr2, jArr3, i9);
        long[] g9 = I8.g.g();
        F8.AbstractC0463p0.m(i9, g9);
        return new F8.C0465q0(g9);
    }

    @Override // C8.d
    public C8.d p(C8.d dVar) {
        return a(dVar);
    }

    @Override // C8.d
    public boolean q() {
        return (this.f842g[0] & 1) != 0;
    }

    @Override // C8.d
    public java.math.BigInteger r() {
        return I8.g.I(this.f842g);
    }

    protected C0465q0(long[] jArr) {
        this.f842g = jArr;
    }

    @Override // C8.d
    public C8.d l() {
        return this;
    }
}
