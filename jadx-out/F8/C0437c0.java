package F8;

/* renamed from: F8.c0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C0437c0 extends C8.d {

    /* renamed from: g, reason: collision with root package name */
    protected long[] f811g;

    public C0437c0(java.math.BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 131) {
            throw new java.lang.IllegalArgumentException("x value invalid for SecT131FieldElement");
        }
        this.f811g = F8.AbstractC0435b0.d(bigInteger);
    }

    @Override // C8.d
    public C8.d a(C8.d dVar) {
        long[] f9 = I8.e.f();
        F8.AbstractC0435b0.a(this.f811g, ((F8.C0437c0) dVar).f811g, f9);
        return new F8.C0437c0(f9);
    }

    @Override // C8.d
    public C8.d b() {
        long[] f9 = I8.e.f();
        F8.AbstractC0435b0.c(this.f811g, f9);
        return new F8.C0437c0(f9);
    }

    @Override // C8.d
    public C8.d d(C8.d dVar) {
        return i(dVar.f());
    }

    @Override // C8.d
    public int e() {
        return com.gamesafe.ano.AnoSdk.ENTRY_ID_EMAIL;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof F8.C0437c0) {
            return I8.e.k(this.f811g, ((F8.C0437c0) obj).f811g);
        }
        return false;
    }

    @Override // C8.d
    public C8.d f() {
        long[] f9 = I8.e.f();
        F8.AbstractC0435b0.i(this.f811g, f9);
        return new F8.C0437c0(f9);
    }

    @Override // C8.d
    public boolean g() {
        return I8.e.r(this.f811g);
    }

    @Override // C8.d
    public boolean h() {
        return I8.e.t(this.f811g);
    }

    public int hashCode() {
        return J8.a.k(this.f811g, 0, 3) ^ 131832;
    }

    @Override // C8.d
    public C8.d i(C8.d dVar) {
        long[] f9 = I8.e.f();
        F8.AbstractC0435b0.j(this.f811g, ((F8.C0437c0) dVar).f811g, f9);
        return new F8.C0437c0(f9);
    }

    @Override // C8.d
    public C8.d j(C8.d dVar, C8.d dVar2, C8.d dVar3) {
        return k(dVar, dVar2, dVar3);
    }

    @Override // C8.d
    public C8.d k(C8.d dVar, C8.d dVar2, C8.d dVar3) {
        long[] jArr = this.f811g;
        long[] jArr2 = ((F8.C0437c0) dVar).f811g;
        long[] jArr3 = ((F8.C0437c0) dVar2).f811g;
        long[] jArr4 = ((F8.C0437c0) dVar3).f811g;
        long[] j9 = I8.m.j(5);
        F8.AbstractC0435b0.k(jArr, jArr2, j9);
        F8.AbstractC0435b0.k(jArr3, jArr4, j9);
        long[] f9 = I8.e.f();
        F8.AbstractC0435b0.l(j9, f9);
        return new F8.C0437c0(f9);
    }

    @Override // C8.d
    public C8.d m() {
        long[] f9 = I8.e.f();
        F8.AbstractC0435b0.n(this.f811g, f9);
        return new F8.C0437c0(f9);
    }

    @Override // C8.d
    public C8.d n() {
        long[] f9 = I8.e.f();
        F8.AbstractC0435b0.o(this.f811g, f9);
        return new F8.C0437c0(f9);
    }

    @Override // C8.d
    public C8.d o(C8.d dVar, C8.d dVar2) {
        long[] jArr = this.f811g;
        long[] jArr2 = ((F8.C0437c0) dVar).f811g;
        long[] jArr3 = ((F8.C0437c0) dVar2).f811g;
        long[] j9 = I8.m.j(5);
        F8.AbstractC0435b0.p(jArr, j9);
        F8.AbstractC0435b0.k(jArr2, jArr3, j9);
        long[] f9 = I8.e.f();
        F8.AbstractC0435b0.l(j9, f9);
        return new F8.C0437c0(f9);
    }

    @Override // C8.d
    public C8.d p(C8.d dVar) {
        return a(dVar);
    }

    @Override // C8.d
    public boolean q() {
        return (this.f811g[0] & 1) != 0;
    }

    @Override // C8.d
    public java.math.BigInteger r() {
        return I8.e.G(this.f811g);
    }

    protected C0437c0(long[] jArr) {
        this.f811g = jArr;
    }

    @Override // C8.d
    public C8.d l() {
        return this;
    }
}
