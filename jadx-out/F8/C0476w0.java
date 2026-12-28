package F8;

/* renamed from: F8.w0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C0476w0 extends C8.d {

    /* renamed from: g, reason: collision with root package name */
    protected long[] f854g;

    public C0476w0(java.math.BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 233) {
            throw new java.lang.IllegalArgumentException("x value invalid for SecT233FieldElement");
        }
        this.f854g = F8.AbstractC0474v0.d(bigInteger);
    }

    @Override // C8.d
    public C8.d a(C8.d dVar) {
        long[] g9 = I8.g.g();
        F8.AbstractC0474v0.a(this.f854g, ((F8.C0476w0) dVar).f854g, g9);
        return new F8.C0476w0(g9);
    }

    @Override // C8.d
    public C8.d b() {
        long[] g9 = I8.g.g();
        F8.AbstractC0474v0.c(this.f854g, g9);
        return new F8.C0476w0(g9);
    }

    @Override // C8.d
    public C8.d d(C8.d dVar) {
        return i(dVar.f());
    }

    @Override // C8.d
    public int e() {
        return 233;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof F8.C0476w0) {
            return I8.g.l(this.f854g, ((F8.C0476w0) obj).f854g);
        }
        return false;
    }

    @Override // C8.d
    public C8.d f() {
        long[] g9 = I8.g.g();
        F8.AbstractC0474v0.j(this.f854g, g9);
        return new F8.C0476w0(g9);
    }

    @Override // C8.d
    public boolean g() {
        return I8.g.s(this.f854g);
    }

    @Override // C8.d
    public boolean h() {
        return I8.g.u(this.f854g);
    }

    public int hashCode() {
        return J8.a.k(this.f854g, 0, 4) ^ 2330074;
    }

    @Override // C8.d
    public C8.d i(C8.d dVar) {
        long[] g9 = I8.g.g();
        F8.AbstractC0474v0.k(this.f854g, ((F8.C0476w0) dVar).f854g, g9);
        return new F8.C0476w0(g9);
    }

    @Override // C8.d
    public C8.d j(C8.d dVar, C8.d dVar2, C8.d dVar3) {
        return k(dVar, dVar2, dVar3);
    }

    @Override // C8.d
    public C8.d k(C8.d dVar, C8.d dVar2, C8.d dVar3) {
        long[] jArr = this.f854g;
        long[] jArr2 = ((F8.C0476w0) dVar).f854g;
        long[] jArr3 = ((F8.C0476w0) dVar2).f854g;
        long[] jArr4 = ((F8.C0476w0) dVar3).f854g;
        long[] i9 = I8.g.i();
        F8.AbstractC0474v0.l(jArr, jArr2, i9);
        F8.AbstractC0474v0.l(jArr3, jArr4, i9);
        long[] g9 = I8.g.g();
        F8.AbstractC0474v0.m(i9, g9);
        return new F8.C0476w0(g9);
    }

    @Override // C8.d
    public C8.d m() {
        long[] g9 = I8.g.g();
        F8.AbstractC0474v0.o(this.f854g, g9);
        return new F8.C0476w0(g9);
    }

    @Override // C8.d
    public C8.d n() {
        long[] g9 = I8.g.g();
        F8.AbstractC0474v0.p(this.f854g, g9);
        return new F8.C0476w0(g9);
    }

    @Override // C8.d
    public C8.d o(C8.d dVar, C8.d dVar2) {
        long[] jArr = this.f854g;
        long[] jArr2 = ((F8.C0476w0) dVar).f854g;
        long[] jArr3 = ((F8.C0476w0) dVar2).f854g;
        long[] i9 = I8.g.i();
        F8.AbstractC0474v0.q(jArr, i9);
        F8.AbstractC0474v0.l(jArr2, jArr3, i9);
        long[] g9 = I8.g.g();
        F8.AbstractC0474v0.m(i9, g9);
        return new F8.C0476w0(g9);
    }

    @Override // C8.d
    public C8.d p(C8.d dVar) {
        return a(dVar);
    }

    @Override // C8.d
    public boolean q() {
        return (this.f854g[0] & 1) != 0;
    }

    @Override // C8.d
    public java.math.BigInteger r() {
        return I8.g.I(this.f854g);
    }

    protected C0476w0(long[] jArr) {
        this.f854g = jArr;
    }

    @Override // C8.d
    public C8.d l() {
        return this;
    }
}
