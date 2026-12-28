package F8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class F {

    /* renamed from: a, reason: collision with root package name */
    static final int[] f764a = {-977, -2, -1, -1, -1, -1, -1, -1};

    /* renamed from: b, reason: collision with root package name */
    static final int[] f765b = {954529, 1954, 1, 0, 0, 0, 0, 0, -1954, -3, -1, -1, -1, -1, -1, -1};

    /* renamed from: c, reason: collision with root package name */
    private static final int[] f766c = {-954529, -1955, -2, -1, -1, -1, -1, -1, 1953, 2};

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (I8.g.a(iArr, iArr2, iArr3) != 0 || (iArr3[7] == -1 && I8.g.q(iArr3, f764a))) {
            I8.m.b(8, 977, iArr3);
        }
    }

    public static void b(int[] iArr, int[] iArr2) {
        if (I8.m.r(8, iArr, iArr2) != 0 || (iArr2[7] == -1 && I8.g.q(iArr2, f764a))) {
            I8.m.b(8, 977, iArr2);
        }
    }

    public static int[] c(java.math.BigInteger bigInteger) {
        int[] m9 = I8.g.m(bigInteger);
        if (m9[7] == -1) {
            int[] iArr = f764a;
            if (I8.g.q(m9, iArr)) {
                I8.g.G(iArr, m9);
            }
        }
        return m9;
    }

    public static void d(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] h9 = I8.g.h();
        I8.g.w(iArr, iArr2, h9);
        g(h9, iArr3);
    }

    public static void e(int[] iArr, int[] iArr2, int[] iArr3) {
        if (I8.g.A(iArr, iArr2, iArr3) != 0 || (iArr3[15] == -1 && I8.m.p(16, iArr3, f765b))) {
            int[] iArr4 = f766c;
            if (I8.m.e(iArr4.length, iArr4, iArr3) != 0) {
                I8.m.s(16, iArr3, iArr4.length);
            }
        }
    }

    public static void f(int[] iArr, int[] iArr2) {
        if (I8.g.t(iArr)) {
            I8.g.J(iArr2);
        } else {
            I8.g.F(f764a, iArr, iArr2);
        }
    }

    public static void g(int[] iArr, int[] iArr2) {
        if (I8.g.y(977, I8.g.x(977, iArr, 8, iArr, 0, iArr2, 0), iArr2, 0) != 0 || (iArr2[7] == -1 && I8.g.q(iArr2, f764a))) {
            I8.m.b(8, 977, iArr2);
        }
    }

    public static void h(int i9, int[] iArr) {
        if ((i9 == 0 || I8.g.z(977, i9, iArr, 0) == 0) && !(iArr[7] == -1 && I8.g.q(iArr, f764a))) {
            return;
        }
        I8.m.b(8, 977, iArr);
    }

    public static void i(int[] iArr, int[] iArr2) {
        int[] h9 = I8.g.h();
        I8.g.D(iArr, h9);
        g(h9, iArr2);
    }

    public static void j(int[] iArr, int i9, int[] iArr2) {
        int[] h9 = I8.g.h();
        I8.g.D(iArr, h9);
        g(h9, iArr2);
        while (true) {
            i9--;
            if (i9 <= 0) {
                return;
            }
            I8.g.D(iArr2, h9);
            g(h9, iArr2);
        }
    }

    public static void k(int[] iArr, int[] iArr2, int[] iArr3) {
        if (I8.g.F(iArr, iArr2, iArr3) != 0) {
            I8.m.K(8, 977, iArr3);
        }
    }

    public static void l(int[] iArr, int[] iArr2) {
        if (I8.m.D(8, iArr, 0, iArr2) != 0 || (iArr2[7] == -1 && I8.g.q(iArr2, f764a))) {
            I8.m.b(8, 977, iArr2);
        }
    }
}
