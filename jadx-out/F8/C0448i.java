package F8;

/* renamed from: F8.i, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C0448i extends C8.d {

    /* renamed from: h, reason: collision with root package name */
    public static final java.math.BigInteger f822h = F8.C0444g.f816i;

    /* renamed from: g, reason: collision with root package name */
    protected int[] f823g;

    public C0448i(java.math.BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f822h) >= 0) {
            throw new java.lang.IllegalArgumentException("x value invalid for SecP160R1FieldElement");
        }
        this.f823g = F8.AbstractC0446h.c(bigInteger);
    }

    @Override // C8.d
    public C8.d a(C8.d dVar) {
        int[] c9 = I8.d.c();
        F8.AbstractC0446h.a(this.f823g, ((F8.C0448i) dVar).f823g, c9);
        return new F8.C0448i(c9);
    }

    @Override // C8.d
    public C8.d b() {
        int[] c9 = I8.d.c();
        F8.AbstractC0446h.b(this.f823g, c9);
        return new F8.C0448i(c9);
    }

    @Override // C8.d
    public C8.d d(C8.d dVar) {
        int[] c9 = I8.d.c();
        I8.b.d(F8.AbstractC0446h.f818a, ((F8.C0448i) dVar).f823g, c9);
        F8.AbstractC0446h.d(c9, this.f823g, c9);
        return new F8.C0448i(c9);
    }

    @Override // C8.d
    public int e() {
        return f822h.bitLength();
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof F8.C0448i) {
            return I8.d.e(this.f823g, ((F8.C0448i) obj).f823g);
        }
        return false;
    }

    @Override // C8.d
    public C8.d f() {
        int[] c9 = I8.d.c();
        I8.b.d(F8.AbstractC0446h.f818a, this.f823g, c9);
        return new F8.C0448i(c9);
    }

    @Override // C8.d
    public boolean g() {
        return I8.d.i(this.f823g);
    }

    @Override // C8.d
    public boolean h() {
        return I8.d.j(this.f823g);
    }

    public int hashCode() {
        return f822h.hashCode() ^ J8.a.j(this.f823g, 0, 5);
    }

    @Override // C8.d
    public C8.d i(C8.d dVar) {
        int[] c9 = I8.d.c();
        F8.AbstractC0446h.d(this.f823g, ((F8.C0448i) dVar).f823g, c9);
        return new F8.C0448i(c9);
    }

    @Override // C8.d
    public C8.d l() {
        int[] c9 = I8.d.c();
        F8.AbstractC0446h.f(this.f823g, c9);
        return new F8.C0448i(c9);
    }

    @Override // C8.d
    public C8.d m() {
        int[] iArr = this.f823g;
        if (I8.d.j(iArr) || I8.d.i(iArr)) {
            return this;
        }
        int[] c9 = I8.d.c();
        F8.AbstractC0446h.i(iArr, c9);
        F8.AbstractC0446h.d(c9, iArr, c9);
        int[] c10 = I8.d.c();
        F8.AbstractC0446h.j(c9, 2, c10);
        F8.AbstractC0446h.d(c10, c9, c10);
        F8.AbstractC0446h.j(c10, 4, c9);
        F8.AbstractC0446h.d(c9, c10, c9);
        F8.AbstractC0446h.j(c9, 8, c10);
        F8.AbstractC0446h.d(c10, c9, c10);
        F8.AbstractC0446h.j(c10, 16, c9);
        F8.AbstractC0446h.d(c9, c10, c9);
        F8.AbstractC0446h.j(c9, 32, c10);
        F8.AbstractC0446h.d(c10, c9, c10);
        F8.AbstractC0446h.j(c10, 64, c9);
        F8.AbstractC0446h.d(c9, c10, c9);
        F8.AbstractC0446h.i(c9, c10);
        F8.AbstractC0446h.d(c10, iArr, c10);
        F8.AbstractC0446h.j(c10, 29, c10);
        F8.AbstractC0446h.i(c10, c9);
        if (I8.d.e(iArr, c9)) {
            return new F8.C0448i(c10);
        }
        return null;
    }

    @Override // C8.d
    public C8.d n() {
        int[] c9 = I8.d.c();
        F8.AbstractC0446h.i(this.f823g, c9);
        return new F8.C0448i(c9);
    }

    @Override // C8.d
    public C8.d p(C8.d dVar) {
        int[] c9 = I8.d.c();
        F8.AbstractC0446h.k(this.f823g, ((F8.C0448i) dVar).f823g, c9);
        return new F8.C0448i(c9);
    }

    @Override // C8.d
    public boolean q() {
        return I8.d.g(this.f823g, 0) == 1;
    }

    @Override // C8.d
    public java.math.BigInteger r() {
        return I8.d.t(this.f823g);
    }

    protected C0448i(int[] iArr) {
        this.f823g = iArr;
    }
}
