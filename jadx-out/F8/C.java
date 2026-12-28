package F8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class C extends C8.d {

    /* renamed from: h, reason: collision with root package name */
    public static final java.math.BigInteger f758h = F8.A.f753i;

    /* renamed from: g, reason: collision with root package name */
    protected int[] f759g;

    public C(java.math.BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f758h) >= 0) {
            throw new java.lang.IllegalArgumentException("x value invalid for SecP224R1FieldElement");
        }
        this.f759g = F8.B.d(bigInteger);
    }

    private static void s(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5, int[] iArr6, int[] iArr7) {
        F8.B.e(iArr5, iArr3, iArr7);
        F8.B.e(iArr7, iArr, iArr7);
        F8.B.e(iArr4, iArr2, iArr6);
        F8.B.a(iArr6, iArr7, iArr6);
        F8.B.e(iArr4, iArr3, iArr7);
        I8.f.c(iArr6, iArr4);
        F8.B.e(iArr5, iArr2, iArr5);
        F8.B.a(iArr5, iArr7, iArr5);
        F8.B.j(iArr5, iArr6);
        F8.B.e(iArr6, iArr, iArr6);
    }

    private static void t(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5) {
        I8.f.c(iArr, iArr4);
        int[] d9 = I8.f.d();
        int[] d10 = I8.f.d();
        for (int i9 = 0; i9 < 7; i9++) {
            I8.f.c(iArr2, d9);
            I8.f.c(iArr3, d10);
            int i10 = 1 << i9;
            while (true) {
                i10--;
                if (i10 >= 0) {
                    u(iArr2, iArr3, iArr4, iArr5);
                }
            }
            s(iArr, d9, d10, iArr2, iArr3, iArr4, iArr5);
        }
    }

    private static void u(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4) {
        F8.B.e(iArr2, iArr, iArr2);
        F8.B.n(iArr2, iArr2);
        F8.B.j(iArr, iArr4);
        F8.B.a(iArr3, iArr4, iArr);
        F8.B.e(iArr3, iArr4, iArr3);
        F8.B.i(I8.m.F(7, iArr3, 2, 0), iArr3);
    }

    private static boolean v(int[] iArr) {
        int[] d9 = I8.f.d();
        int[] d10 = I8.f.d();
        I8.f.c(iArr, d9);
        for (int i9 = 0; i9 < 7; i9++) {
            I8.f.c(d9, d10);
            F8.B.k(d9, 1 << i9, d9);
            F8.B.e(d9, d10, d9);
        }
        F8.B.k(d9, 95, d9);
        return I8.f.j(d9);
    }

    private static boolean w(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] d9 = I8.f.d();
        I8.f.c(iArr2, d9);
        int[] d10 = I8.f.d();
        d10[0] = 1;
        int[] d11 = I8.f.d();
        t(iArr, d9, d10, d11, iArr3);
        int[] d12 = I8.f.d();
        int[] d13 = I8.f.d();
        for (int i9 = 1; i9 < 96; i9++) {
            I8.f.c(d9, d12);
            I8.f.c(d10, d13);
            u(d9, d10, d11, iArr3);
            if (I8.f.k(d9)) {
                I8.b.d(F8.B.f755a, d13, iArr3);
                F8.B.e(iArr3, d12, iArr3);
                return true;
            }
        }
        return false;
    }

    @Override // C8.d
    public C8.d a(C8.d dVar) {
        int[] d9 = I8.f.d();
        F8.B.a(this.f759g, ((F8.C) dVar).f759g, d9);
        return new F8.C(d9);
    }

    @Override // C8.d
    public C8.d b() {
        int[] d9 = I8.f.d();
        F8.B.b(this.f759g, d9);
        return new F8.C(d9);
    }

    @Override // C8.d
    public C8.d d(C8.d dVar) {
        int[] d9 = I8.f.d();
        I8.b.d(F8.B.f755a, ((F8.C) dVar).f759g, d9);
        F8.B.e(d9, this.f759g, d9);
        return new F8.C(d9);
    }

    @Override // C8.d
    public int e() {
        return f758h.bitLength();
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof F8.C) {
            return I8.f.f(this.f759g, ((F8.C) obj).f759g);
        }
        return false;
    }

    @Override // C8.d
    public C8.d f() {
        int[] d9 = I8.f.d();
        I8.b.d(F8.B.f755a, this.f759g, d9);
        return new F8.C(d9);
    }

    @Override // C8.d
    public boolean g() {
        return I8.f.j(this.f759g);
    }

    @Override // C8.d
    public boolean h() {
        return I8.f.k(this.f759g);
    }

    public int hashCode() {
        return f758h.hashCode() ^ J8.a.j(this.f759g, 0, 7);
    }

    @Override // C8.d
    public C8.d i(C8.d dVar) {
        int[] d9 = I8.f.d();
        F8.B.e(this.f759g, ((F8.C) dVar).f759g, d9);
        return new F8.C(d9);
    }

    @Override // C8.d
    public C8.d l() {
        int[] d9 = I8.f.d();
        F8.B.g(this.f759g, d9);
        return new F8.C(d9);
    }

    @Override // C8.d
    public C8.d m() {
        int[] iArr = this.f759g;
        if (I8.f.k(iArr) || I8.f.j(iArr)) {
            return this;
        }
        int[] d9 = I8.f.d();
        F8.B.g(iArr, d9);
        int[] e9 = I8.b.e(F8.B.f755a);
        int[] d10 = I8.f.d();
        if (!v(iArr)) {
            return null;
        }
        while (!w(d9, e9, d10)) {
            F8.B.b(e9, e9);
        }
        F8.B.j(d10, e9);
        if (I8.f.f(iArr, e9)) {
            return new F8.C(d10);
        }
        return null;
    }

    @Override // C8.d
    public C8.d n() {
        int[] d9 = I8.f.d();
        F8.B.j(this.f759g, d9);
        return new F8.C(d9);
    }

    @Override // C8.d
    public C8.d p(C8.d dVar) {
        int[] d9 = I8.f.d();
        F8.B.m(this.f759g, ((F8.C) dVar).f759g, d9);
        return new F8.C(d9);
    }

    @Override // C8.d
    public boolean q() {
        return I8.f.h(this.f759g, 0) == 1;
    }

    @Override // C8.d
    public java.math.BigInteger r() {
        return I8.f.t(this.f759g);
    }

    protected C(int[] iArr) {
        this.f759g = iArr;
    }
}
