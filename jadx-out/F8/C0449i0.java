package F8;

/* renamed from: F8.i0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C0449i0 extends C8.d {

    /* renamed from: g, reason: collision with root package name */
    protected long[] f824g;

    public C0449i0(java.math.BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 163) {
            throw new java.lang.IllegalArgumentException("x value invalid for SecT163FieldElement");
        }
        this.f824g = F8.AbstractC0447h0.d(bigInteger);
    }

    @Override // C8.d
    public C8.d a(C8.d dVar) {
        long[] f9 = I8.e.f();
        F8.AbstractC0447h0.a(this.f824g, ((F8.C0449i0) dVar).f824g, f9);
        return new F8.C0449i0(f9);
    }

    @Override // C8.d
    public C8.d b() {
        long[] f9 = I8.e.f();
        F8.AbstractC0447h0.c(this.f824g, f9);
        return new F8.C0449i0(f9);
    }

    @Override // C8.d
    public C8.d d(C8.d dVar) {
        return i(dVar.f());
    }

    @Override // C8.d
    public int e() {
        return 163;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof F8.C0449i0) {
            return I8.e.k(this.f824g, ((F8.C0449i0) obj).f824g);
        }
        return false;
    }

    @Override // C8.d
    public C8.d f() {
        long[] f9 = I8.e.f();
        F8.AbstractC0447h0.i(this.f824g, f9);
        return new F8.C0449i0(f9);
    }

    @Override // C8.d
    public boolean g() {
        return I8.e.r(this.f824g);
    }

    @Override // C8.d
    public boolean h() {
        return I8.e.t(this.f824g);
    }

    public int hashCode() {
        return J8.a.k(this.f824g, 0, 3) ^ 163763;
    }

    @Override // C8.d
    public C8.d i(C8.d dVar) {
        long[] f9 = I8.e.f();
        F8.AbstractC0447h0.j(this.f824g, ((F8.C0449i0) dVar).f824g, f9);
        return new F8.C0449i0(f9);
    }

    @Override // C8.d
    public C8.d j(C8.d dVar, C8.d dVar2, C8.d dVar3) {
        return k(dVar, dVar2, dVar3);
    }

    @Override // C8.d
    public C8.d k(C8.d dVar, C8.d dVar2, C8.d dVar3) {
        long[] jArr = this.f824g;
        long[] jArr2 = ((F8.C0449i0) dVar).f824g;
        long[] jArr3 = ((F8.C0449i0) dVar2).f824g;
        long[] jArr4 = ((F8.C0449i0) dVar3).f824g;
        long[] h9 = I8.e.h();
        F8.AbstractC0447h0.k(jArr, jArr2, h9);
        F8.AbstractC0447h0.k(jArr3, jArr4, h9);
        long[] f9 = I8.e.f();
        F8.AbstractC0447h0.l(h9, f9);
        return new F8.C0449i0(f9);
    }

    @Override // C8.d
    public C8.d m() {
        long[] f9 = I8.e.f();
        F8.AbstractC0447h0.n(this.f824g, f9);
        return new F8.C0449i0(f9);
    }

    @Override // C8.d
    public C8.d n() {
        long[] f9 = I8.e.f();
        F8.AbstractC0447h0.o(this.f824g, f9);
        return new F8.C0449i0(f9);
    }

    @Override // C8.d
    public C8.d o(C8.d dVar, C8.d dVar2) {
        long[] jArr = this.f824g;
        long[] jArr2 = ((F8.C0449i0) dVar).f824g;
        long[] jArr3 = ((F8.C0449i0) dVar2).f824g;
        long[] h9 = I8.e.h();
        F8.AbstractC0447h0.p(jArr, h9);
        F8.AbstractC0447h0.k(jArr2, jArr3, h9);
        long[] f9 = I8.e.f();
        F8.AbstractC0447h0.l(h9, f9);
        return new F8.C0449i0(f9);
    }

    @Override // C8.d
    public C8.d p(C8.d dVar) {
        return a(dVar);
    }

    @Override // C8.d
    public boolean q() {
        return (this.f824g[0] & 1) != 0;
    }

    @Override // C8.d
    public java.math.BigInteger r() {
        return I8.e.G(this.f824g);
    }

    protected C0449i0(long[] jArr) {
        this.f824g = jArr;
    }

    @Override // C8.d
    public C8.d l() {
        return this;
    }
}
