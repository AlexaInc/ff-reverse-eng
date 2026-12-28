package F8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class W extends C8.d {

    /* renamed from: g, reason: collision with root package name */
    protected long[] f800g;

    public W(java.math.BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 113) {
            throw new java.lang.IllegalArgumentException("x value invalid for SecT113FieldElement");
        }
        this.f800g = F8.V.d(bigInteger);
    }

    @Override // C8.d
    public C8.d a(C8.d dVar) {
        long[] d9 = I8.c.d();
        F8.V.a(this.f800g, ((F8.W) dVar).f800g, d9);
        return new F8.W(d9);
    }

    @Override // C8.d
    public C8.d b() {
        long[] d9 = I8.c.d();
        F8.V.c(this.f800g, d9);
        return new F8.W(d9);
    }

    @Override // C8.d
    public C8.d d(C8.d dVar) {
        return i(dVar.f());
    }

    @Override // C8.d
    public int e() {
        return 113;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof F8.W) {
            return I8.c.h(this.f800g, ((F8.W) obj).f800g);
        }
        return false;
    }

    @Override // C8.d
    public C8.d f() {
        long[] d9 = I8.c.d();
        F8.V.h(this.f800g, d9);
        return new F8.W(d9);
    }

    @Override // C8.d
    public boolean g() {
        return I8.c.n(this.f800g);
    }

    @Override // C8.d
    public boolean h() {
        return I8.c.p(this.f800g);
    }

    public int hashCode() {
        return J8.a.k(this.f800g, 0, 2) ^ 113009;
    }

    @Override // C8.d
    public C8.d i(C8.d dVar) {
        long[] d9 = I8.c.d();
        F8.V.i(this.f800g, ((F8.W) dVar).f800g, d9);
        return new F8.W(d9);
    }

    @Override // C8.d
    public C8.d j(C8.d dVar, C8.d dVar2, C8.d dVar3) {
        return k(dVar, dVar2, dVar3);
    }

    @Override // C8.d
    public C8.d k(C8.d dVar, C8.d dVar2, C8.d dVar3) {
        long[] jArr = this.f800g;
        long[] jArr2 = ((F8.W) dVar).f800g;
        long[] jArr3 = ((F8.W) dVar2).f800g;
        long[] jArr4 = ((F8.W) dVar3).f800g;
        long[] f9 = I8.c.f();
        F8.V.j(jArr, jArr2, f9);
        F8.V.j(jArr3, jArr4, f9);
        long[] d9 = I8.c.d();
        F8.V.k(f9, d9);
        return new F8.W(d9);
    }

    @Override // C8.d
    public C8.d m() {
        long[] d9 = I8.c.d();
        F8.V.m(this.f800g, d9);
        return new F8.W(d9);
    }

    @Override // C8.d
    public C8.d n() {
        long[] d9 = I8.c.d();
        F8.V.n(this.f800g, d9);
        return new F8.W(d9);
    }

    @Override // C8.d
    public C8.d o(C8.d dVar, C8.d dVar2) {
        long[] jArr = this.f800g;
        long[] jArr2 = ((F8.W) dVar).f800g;
        long[] jArr3 = ((F8.W) dVar2).f800g;
        long[] f9 = I8.c.f();
        F8.V.o(jArr, f9);
        F8.V.j(jArr2, jArr3, f9);
        long[] d9 = I8.c.d();
        F8.V.k(f9, d9);
        return new F8.W(d9);
    }

    @Override // C8.d
    public C8.d p(C8.d dVar) {
        return a(dVar);
    }

    @Override // C8.d
    public boolean q() {
        return (this.f800g[0] & 1) != 0;
    }

    @Override // C8.d
    public java.math.BigInteger r() {
        return I8.c.w(this.f800g);
    }

    protected W(long[] jArr) {
        this.f800g = jArr;
    }

    @Override // C8.d
    public C8.d l() {
        return this;
    }
}
