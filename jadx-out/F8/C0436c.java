package F8;

/* renamed from: F8.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C0436c extends C8.d {

    /* renamed from: h, reason: collision with root package name */
    public static final java.math.BigInteger f809h = F8.C0432a.f803i;

    /* renamed from: g, reason: collision with root package name */
    protected int[] f810g;

    public C0436c(java.math.BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f809h) >= 0) {
            throw new java.lang.IllegalArgumentException("x value invalid for SecP128R1FieldElement");
        }
        this.f810g = F8.AbstractC0434b.d(bigInteger);
    }

    @Override // C8.d
    public C8.d a(C8.d dVar) {
        int[] c9 = I8.c.c();
        F8.AbstractC0434b.a(this.f810g, ((F8.C0436c) dVar).f810g, c9);
        return new F8.C0436c(c9);
    }

    @Override // C8.d
    public C8.d b() {
        int[] c9 = I8.c.c();
        F8.AbstractC0434b.b(this.f810g, c9);
        return new F8.C0436c(c9);
    }

    @Override // C8.d
    public C8.d d(C8.d dVar) {
        int[] c9 = I8.c.c();
        I8.b.d(F8.AbstractC0434b.f805a, ((F8.C0436c) dVar).f810g, c9);
        F8.AbstractC0434b.e(c9, this.f810g, c9);
        return new F8.C0436c(c9);
    }

    @Override // C8.d
    public int e() {
        return f809h.bitLength();
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof F8.C0436c) {
            return I8.c.g(this.f810g, ((F8.C0436c) obj).f810g);
        }
        return false;
    }

    @Override // C8.d
    public C8.d f() {
        int[] c9 = I8.c.c();
        I8.b.d(F8.AbstractC0434b.f805a, this.f810g, c9);
        return new F8.C0436c(c9);
    }

    @Override // C8.d
    public boolean g() {
        return I8.c.m(this.f810g);
    }

    @Override // C8.d
    public boolean h() {
        return I8.c.o(this.f810g);
    }

    public int hashCode() {
        return f809h.hashCode() ^ J8.a.j(this.f810g, 0, 4);
    }

    @Override // C8.d
    public C8.d i(C8.d dVar) {
        int[] c9 = I8.c.c();
        F8.AbstractC0434b.e(this.f810g, ((F8.C0436c) dVar).f810g, c9);
        return new F8.C0436c(c9);
    }

    @Override // C8.d
    public C8.d l() {
        int[] c9 = I8.c.c();
        F8.AbstractC0434b.g(this.f810g, c9);
        return new F8.C0436c(c9);
    }

    @Override // C8.d
    public C8.d m() {
        int[] iArr = this.f810g;
        if (I8.c.o(iArr) || I8.c.m(iArr)) {
            return this;
        }
        int[] c9 = I8.c.c();
        F8.AbstractC0434b.j(iArr, c9);
        F8.AbstractC0434b.e(c9, iArr, c9);
        int[] c10 = I8.c.c();
        F8.AbstractC0434b.k(c9, 2, c10);
        F8.AbstractC0434b.e(c10, c9, c10);
        int[] c11 = I8.c.c();
        F8.AbstractC0434b.k(c10, 4, c11);
        F8.AbstractC0434b.e(c11, c10, c11);
        F8.AbstractC0434b.k(c11, 2, c10);
        F8.AbstractC0434b.e(c10, c9, c10);
        F8.AbstractC0434b.k(c10, 10, c9);
        F8.AbstractC0434b.e(c9, c10, c9);
        F8.AbstractC0434b.k(c9, 10, c11);
        F8.AbstractC0434b.e(c11, c10, c11);
        F8.AbstractC0434b.j(c11, c10);
        F8.AbstractC0434b.e(c10, iArr, c10);
        F8.AbstractC0434b.k(c10, 95, c10);
        F8.AbstractC0434b.j(c10, c11);
        if (I8.c.g(iArr, c11)) {
            return new F8.C0436c(c10);
        }
        return null;
    }

    @Override // C8.d
    public C8.d n() {
        int[] c9 = I8.c.c();
        F8.AbstractC0434b.j(this.f810g, c9);
        return new F8.C0436c(c9);
    }

    @Override // C8.d
    public C8.d p(C8.d dVar) {
        int[] c9 = I8.c.c();
        F8.AbstractC0434b.m(this.f810g, ((F8.C0436c) dVar).f810g, c9);
        return new F8.C0436c(c9);
    }

    @Override // C8.d
    public boolean q() {
        return I8.c.k(this.f810g, 0) == 1;
    }

    @Override // C8.d
    public java.math.BigInteger r() {
        return I8.c.v(this.f810g);
    }

    protected C0436c(int[] iArr) {
        this.f810g = iArr;
    }
}
