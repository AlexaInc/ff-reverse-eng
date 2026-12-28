package D8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class c extends C8.d {

    /* renamed from: h, reason: collision with root package name */
    public static final java.math.BigInteger f571h = D8.a.f567i;

    /* renamed from: i, reason: collision with root package name */
    private static final int[] f572i = {1242472624, -991028441, -1389370248, 792926214, 1039914919, 726466713, 1338105611, 730014848};

    /* renamed from: g, reason: collision with root package name */
    protected int[] f573g;

    public c(java.math.BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f571h) >= 0) {
            throw new java.lang.IllegalArgumentException("x value invalid for Curve25519FieldElement");
        }
        this.f573g = D8.b.d(bigInteger);
    }

    @Override // C8.d
    public C8.d a(C8.d dVar) {
        int[] f9 = I8.g.f();
        D8.b.a(this.f573g, ((D8.c) dVar).f573g, f9);
        return new D8.c(f9);
    }

    @Override // C8.d
    public C8.d b() {
        int[] f9 = I8.g.f();
        D8.b.b(this.f573g, f9);
        return new D8.c(f9);
    }

    @Override // C8.d
    public C8.d d(C8.d dVar) {
        int[] f9 = I8.g.f();
        I8.b.d(D8.b.f569a, ((D8.c) dVar).f573g, f9);
        D8.b.e(f9, this.f573g, f9);
        return new D8.c(f9);
    }

    @Override // C8.d
    public int e() {
        return f571h.bitLength();
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof D8.c) {
            return I8.g.k(this.f573g, ((D8.c) obj).f573g);
        }
        return false;
    }

    @Override // C8.d
    public C8.d f() {
        int[] f9 = I8.g.f();
        I8.b.d(D8.b.f569a, this.f573g, f9);
        return new D8.c(f9);
    }

    @Override // C8.d
    public boolean g() {
        return I8.g.r(this.f573g);
    }

    @Override // C8.d
    public boolean h() {
        return I8.g.t(this.f573g);
    }

    public int hashCode() {
        return f571h.hashCode() ^ J8.a.j(this.f573g, 0, 8);
    }

    @Override // C8.d
    public C8.d i(C8.d dVar) {
        int[] f9 = I8.g.f();
        D8.b.e(this.f573g, ((D8.c) dVar).f573g, f9);
        return new D8.c(f9);
    }

    @Override // C8.d
    public C8.d l() {
        int[] f9 = I8.g.f();
        D8.b.g(this.f573g, f9);
        return new D8.c(f9);
    }

    @Override // C8.d
    public C8.d m() {
        int[] iArr = this.f573g;
        if (I8.g.t(iArr) || I8.g.r(iArr)) {
            return this;
        }
        int[] f9 = I8.g.f();
        D8.b.j(iArr, f9);
        D8.b.e(f9, iArr, f9);
        D8.b.j(f9, f9);
        D8.b.e(f9, iArr, f9);
        int[] f10 = I8.g.f();
        D8.b.j(f9, f10);
        D8.b.e(f10, iArr, f10);
        int[] f11 = I8.g.f();
        D8.b.k(f10, 3, f11);
        D8.b.e(f11, f9, f11);
        D8.b.k(f11, 4, f9);
        D8.b.e(f9, f10, f9);
        D8.b.k(f9, 4, f11);
        D8.b.e(f11, f10, f11);
        D8.b.k(f11, 15, f10);
        D8.b.e(f10, f11, f10);
        D8.b.k(f10, 30, f11);
        D8.b.e(f11, f10, f11);
        D8.b.k(f11, 60, f10);
        D8.b.e(f10, f11, f10);
        D8.b.k(f10, 11, f11);
        D8.b.e(f11, f9, f11);
        D8.b.k(f11, 120, f9);
        D8.b.e(f9, f10, f9);
        D8.b.j(f9, f9);
        D8.b.j(f9, f10);
        if (I8.g.k(iArr, f10)) {
            return new D8.c(f9);
        }
        D8.b.e(f9, f572i, f9);
        D8.b.j(f9, f10);
        if (I8.g.k(iArr, f10)) {
            return new D8.c(f9);
        }
        return null;
    }

    @Override // C8.d
    public C8.d n() {
        int[] f9 = I8.g.f();
        D8.b.j(this.f573g, f9);
        return new D8.c(f9);
    }

    @Override // C8.d
    public C8.d p(C8.d dVar) {
        int[] f9 = I8.g.f();
        D8.b.n(this.f573g, ((D8.c) dVar).f573g, f9);
        return new D8.c(f9);
    }

    @Override // C8.d
    public boolean q() {
        return I8.g.o(this.f573g, 0) == 1;
    }

    @Override // C8.d
    public java.math.BigInteger r() {
        return I8.g.H(this.f573g);
    }

    public c() {
        this.f573g = I8.g.f();
    }

    protected c(int[] iArr) {
        this.f573g = iArr;
    }
}
