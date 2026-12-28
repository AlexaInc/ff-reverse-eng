package F8;

/* renamed from: F8.l, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC0454l {

    /* renamed from: a, reason: collision with root package name */
    static final int[] f828a = {-21389, -2, -1, -1, -1};

    /* renamed from: b, reason: collision with root package name */
    static final int[] f829b = {457489321, 42778, 1, 0, 0, -42778, -3, -1, -1, -1};

    /* renamed from: c, reason: collision with root package name */
    private static final int[] f830c = {-457489321, -42779, -2, -1, -1, 42777, 2};

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (I8.d.a(iArr, iArr2, iArr3) != 0 || (iArr3[4] == -1 && I8.d.h(iArr3, f828a))) {
            I8.m.b(5, 21389, iArr3);
        }
    }

    public static void b(int[] iArr, int[] iArr2) {
        if (I8.m.r(5, iArr, iArr2) != 0 || (iArr2[4] == -1 && I8.d.h(iArr2, f828a))) {
            I8.m.b(5, 21389, iArr2);
        }
    }

    public static int[] c(java.math.BigInteger bigInteger) {
        int[] f9 = I8.d.f(bigInteger);
        if (f9[4] == -1) {
            int[] iArr = f828a;
            if (I8.d.h(f9, iArr)) {
                I8.d.s(iArr, f9);
            }
        }
        return f9;
    }

    public static void d(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] d9 = I8.d.d();
        I8.d.k(iArr, iArr2, d9);
        g(d9, iArr3);
    }

    public static void e(int[] iArr, int[] iArr2, int[] iArr3) {
        if (I8.d.o(iArr, iArr2, iArr3) != 0 || (iArr3[9] == -1 && I8.m.p(10, iArr3, f829b))) {
            int[] iArr4 = f830c;
            if (I8.m.e(iArr4.length, iArr4, iArr3) != 0) {
                I8.m.s(10, iArr3, iArr4.length);
            }
        }
    }

    public static void f(int[] iArr, int[] iArr2) {
        if (I8.d.j(iArr)) {
            I8.d.u(iArr2);
        } else {
            I8.d.r(f828a, iArr, iArr2);
        }
    }

    public static void g(int[] iArr, int[] iArr2) {
        if (I8.d.m(21389, I8.d.l(21389, iArr, 5, iArr, 0, iArr2, 0), iArr2, 0) != 0 || (iArr2[4] == -1 && I8.d.h(iArr2, f828a))) {
            I8.m.b(5, 21389, iArr2);
        }
    }

    public static void h(int i9, int[] iArr) {
        if ((i9 == 0 || I8.d.n(21389, i9, iArr, 0) == 0) && !(iArr[4] == -1 && I8.d.h(iArr, f828a))) {
            return;
        }
        I8.m.b(5, 21389, iArr);
    }

    public static void i(int[] iArr, int[] iArr2) {
        int[] d9 = I8.d.d();
        I8.d.q(iArr, d9);
        g(d9, iArr2);
    }

    public static void j(int[] iArr, int i9, int[] iArr2) {
        int[] d9 = I8.d.d();
        I8.d.q(iArr, d9);
        g(d9, iArr2);
        while (true) {
            i9--;
            if (i9 <= 0) {
                return;
            }
            I8.d.q(iArr2, d9);
            g(d9, iArr2);
        }
    }

    public static void k(int[] iArr, int[] iArr2, int[] iArr3) {
        if (I8.d.r(iArr, iArr2, iArr3) != 0) {
            I8.m.K(5, 21389, iArr3);
        }
    }

    public static void l(int[] iArr, int[] iArr2) {
        if (I8.m.D(5, iArr, 0, iArr2) != 0 || (iArr2[4] == -1 && I8.d.h(iArr2, f828a))) {
            I8.m.b(5, 21389, iArr2);
        }
    }
}
