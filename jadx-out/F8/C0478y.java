package F8;

/* renamed from: F8.y, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C0478y extends C8.d {

    /* renamed from: h, reason: collision with root package name */
    public static final java.math.BigInteger f859h = F8.C0475w.f852i;

    /* renamed from: i, reason: collision with root package name */
    private static final int[] f860i = {868209154, -587542221, 579297866, -1014948952, -1470801668, 514782679, -1897982644};

    /* renamed from: g, reason: collision with root package name */
    protected int[] f861g;

    public C0478y(java.math.BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f859h) >= 0) {
            throw new java.lang.IllegalArgumentException("x value invalid for SecP224K1FieldElement");
        }
        this.f861g = F8.AbstractC0477x.c(bigInteger);
    }

    @Override // C8.d
    public C8.d a(C8.d dVar) {
        int[] d9 = I8.f.d();
        F8.AbstractC0477x.a(this.f861g, ((F8.C0478y) dVar).f861g, d9);
        return new F8.C0478y(d9);
    }

    @Override // C8.d
    public C8.d b() {
        int[] d9 = I8.f.d();
        F8.AbstractC0477x.b(this.f861g, d9);
        return new F8.C0478y(d9);
    }

    @Override // C8.d
    public C8.d d(C8.d dVar) {
        int[] d9 = I8.f.d();
        I8.b.d(F8.AbstractC0477x.f855a, ((F8.C0478y) dVar).f861g, d9);
        F8.AbstractC0477x.d(d9, this.f861g, d9);
        return new F8.C0478y(d9);
    }

    @Override // C8.d
    public int e() {
        return f859h.bitLength();
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof F8.C0478y) {
            return I8.f.f(this.f861g, ((F8.C0478y) obj).f861g);
        }
        return false;
    }

    @Override // C8.d
    public C8.d f() {
        int[] d9 = I8.f.d();
        I8.b.d(F8.AbstractC0477x.f855a, this.f861g, d9);
        return new F8.C0478y(d9);
    }

    @Override // C8.d
    public boolean g() {
        return I8.f.j(this.f861g);
    }

    @Override // C8.d
    public boolean h() {
        return I8.f.k(this.f861g);
    }

    public int hashCode() {
        return f859h.hashCode() ^ J8.a.j(this.f861g, 0, 7);
    }

    @Override // C8.d
    public C8.d i(C8.d dVar) {
        int[] d9 = I8.f.d();
        F8.AbstractC0477x.d(this.f861g, ((F8.C0478y) dVar).f861g, d9);
        return new F8.C0478y(d9);
    }

    @Override // C8.d
    public C8.d l() {
        int[] d9 = I8.f.d();
        F8.AbstractC0477x.f(this.f861g, d9);
        return new F8.C0478y(d9);
    }

    @Override // C8.d
    public C8.d m() {
        int[] iArr = this.f861g;
        if (I8.f.k(iArr) || I8.f.j(iArr)) {
            return this;
        }
        int[] d9 = I8.f.d();
        F8.AbstractC0477x.i(iArr, d9);
        F8.AbstractC0477x.d(d9, iArr, d9);
        F8.AbstractC0477x.i(d9, d9);
        F8.AbstractC0477x.d(d9, iArr, d9);
        int[] d10 = I8.f.d();
        F8.AbstractC0477x.i(d9, d10);
        F8.AbstractC0477x.d(d10, iArr, d10);
        int[] d11 = I8.f.d();
        F8.AbstractC0477x.j(d10, 4, d11);
        F8.AbstractC0477x.d(d11, d10, d11);
        int[] d12 = I8.f.d();
        F8.AbstractC0477x.j(d11, 3, d12);
        F8.AbstractC0477x.d(d12, d9, d12);
        F8.AbstractC0477x.j(d12, 8, d12);
        F8.AbstractC0477x.d(d12, d11, d12);
        F8.AbstractC0477x.j(d12, 4, d11);
        F8.AbstractC0477x.d(d11, d10, d11);
        F8.AbstractC0477x.j(d11, 19, d10);
        F8.AbstractC0477x.d(d10, d12, d10);
        int[] d13 = I8.f.d();
        F8.AbstractC0477x.j(d10, 42, d13);
        F8.AbstractC0477x.d(d13, d10, d13);
        F8.AbstractC0477x.j(d13, 23, d10);
        F8.AbstractC0477x.d(d10, d11, d10);
        F8.AbstractC0477x.j(d10, 84, d11);
        F8.AbstractC0477x.d(d11, d13, d11);
        F8.AbstractC0477x.j(d11, 20, d11);
        F8.AbstractC0477x.d(d11, d12, d11);
        F8.AbstractC0477x.j(d11, 3, d11);
        F8.AbstractC0477x.d(d11, iArr, d11);
        F8.AbstractC0477x.j(d11, 2, d11);
        F8.AbstractC0477x.d(d11, iArr, d11);
        F8.AbstractC0477x.j(d11, 4, d11);
        F8.AbstractC0477x.d(d11, d9, d11);
        F8.AbstractC0477x.i(d11, d11);
        F8.AbstractC0477x.i(d11, d13);
        if (I8.f.f(iArr, d13)) {
            return new F8.C0478y(d11);
        }
        F8.AbstractC0477x.d(d11, f860i, d11);
        F8.AbstractC0477x.i(d11, d13);
        if (I8.f.f(iArr, d13)) {
            return new F8.C0478y(d11);
        }
        return null;
    }

    @Override // C8.d
    public C8.d n() {
        int[] d9 = I8.f.d();
        F8.AbstractC0477x.i(this.f861g, d9);
        return new F8.C0478y(d9);
    }

    @Override // C8.d
    public C8.d p(C8.d dVar) {
        int[] d9 = I8.f.d();
        F8.AbstractC0477x.k(this.f861g, ((F8.C0478y) dVar).f861g, d9);
        return new F8.C0478y(d9);
    }

    @Override // C8.d
    public boolean q() {
        return I8.f.h(this.f861g, 0) == 1;
    }

    @Override // C8.d
    public java.math.BigInteger r() {
        return I8.f.t(this.f861g);
    }

    protected C0478y(int[] iArr) {
        this.f861g = iArr;
    }
}
