package F8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class G0 extends C8.d {

    /* renamed from: g, reason: collision with root package name */
    protected long[] f770g;

    public G0(java.math.BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 283) {
            throw new java.lang.IllegalArgumentException("x value invalid for SecT283FieldElement");
        }
        this.f770g = F8.F0.d(bigInteger);
    }

    @Override // C8.d
    public C8.d a(C8.d dVar) {
        long[] a9 = I8.h.a();
        F8.F0.a(this.f770g, ((F8.G0) dVar).f770g, a9);
        return new F8.G0(a9);
    }

    @Override // C8.d
    public C8.d b() {
        long[] a9 = I8.h.a();
        F8.F0.c(this.f770g, a9);
        return new F8.G0(a9);
    }

    @Override // C8.d
    public C8.d d(C8.d dVar) {
        return i(dVar.f());
    }

    @Override // C8.d
    public int e() {
        return 283;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof F8.G0) {
            return I8.h.c(this.f770g, ((F8.G0) obj).f770g);
        }
        return false;
    }

    @Override // C8.d
    public C8.d f() {
        long[] a9 = I8.h.a();
        F8.F0.j(this.f770g, a9);
        return new F8.G0(a9);
    }

    @Override // C8.d
    public boolean g() {
        return I8.h.e(this.f770g);
    }

    @Override // C8.d
    public boolean h() {
        return I8.h.f(this.f770g);
    }

    public int hashCode() {
        return J8.a.k(this.f770g, 0, 5) ^ 2831275;
    }

    @Override // C8.d
    public C8.d i(C8.d dVar) {
        long[] a9 = I8.h.a();
        F8.F0.k(this.f770g, ((F8.G0) dVar).f770g, a9);
        return new F8.G0(a9);
    }

    @Override // C8.d
    public C8.d j(C8.d dVar, C8.d dVar2, C8.d dVar3) {
        return k(dVar, dVar2, dVar3);
    }

    @Override // C8.d
    public C8.d k(C8.d dVar, C8.d dVar2, C8.d dVar3) {
        long[] jArr = this.f770g;
        long[] jArr2 = ((F8.G0) dVar).f770g;
        long[] jArr3 = ((F8.G0) dVar2).f770g;
        long[] jArr4 = ((F8.G0) dVar3).f770g;
        long[] j9 = I8.m.j(9);
        F8.F0.l(jArr, jArr2, j9);
        F8.F0.l(jArr3, jArr4, j9);
        long[] a9 = I8.h.a();
        F8.F0.m(j9, a9);
        return new F8.G0(a9);
    }

    @Override // C8.d
    public C8.d m() {
        long[] a9 = I8.h.a();
        F8.F0.o(this.f770g, a9);
        return new F8.G0(a9);
    }

    @Override // C8.d
    public C8.d n() {
        long[] a9 = I8.h.a();
        F8.F0.p(this.f770g, a9);
        return new F8.G0(a9);
    }

    @Override // C8.d
    public C8.d o(C8.d dVar, C8.d dVar2) {
        long[] jArr = this.f770g;
        long[] jArr2 = ((F8.G0) dVar).f770g;
        long[] jArr3 = ((F8.G0) dVar2).f770g;
        long[] j9 = I8.m.j(9);
        F8.F0.q(jArr, j9);
        F8.F0.l(jArr2, jArr3, j9);
        long[] a9 = I8.h.a();
        F8.F0.m(j9, a9);
        return new F8.G0(a9);
    }

    @Override // C8.d
    public C8.d p(C8.d dVar) {
        return a(dVar);
    }

    @Override // C8.d
    public boolean q() {
        return (this.f770g[0] & 1) != 0;
    }

    @Override // C8.d
    public java.math.BigInteger r() {
        return I8.h.g(this.f770g);
    }

    protected G0(long[] jArr) {
        this.f770g = jArr;
    }

    @Override // C8.d
    public C8.d l() {
        return this;
    }
}
