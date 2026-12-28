package F8;

/* renamed from: F8.x, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC0477x {

    /* renamed from: a, reason: collision with root package name */
    static final int[] f855a = {-6803, -2, -1, -1, -1, -1, -1};

    /* renamed from: b, reason: collision with root package name */
    static final int[] f856b = {46280809, 13606, 1, 0, 0, 0, 0, -13606, -3, -1, -1, -1, -1, -1};

    /* renamed from: c, reason: collision with root package name */
    private static final int[] f857c = {-46280809, -13607, -2, -1, -1, -1, -1, 13605, 2};

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (I8.f.a(iArr, iArr2, iArr3) != 0 || (iArr3[6] == -1 && I8.f.i(iArr3, f855a))) {
            I8.m.b(7, 6803, iArr3);
        }
    }

    public static void b(int[] iArr, int[] iArr2) {
        if (I8.m.r(7, iArr, iArr2) != 0 || (iArr2[6] == -1 && I8.f.i(iArr2, f855a))) {
            I8.m.b(7, 6803, iArr2);
        }
    }

    public static int[] c(java.math.BigInteger bigInteger) {
        int[] g9 = I8.f.g(bigInteger);
        if (g9[6] == -1 && I8.f.i(g9, f855a)) {
            I8.m.b(7, 6803, g9);
        }
        return g9;
    }

    public static void d(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] e9 = I8.f.e();
        I8.f.l(iArr, iArr2, e9);
        g(e9, iArr3);
    }

    public static void e(int[] iArr, int[] iArr2, int[] iArr3) {
        if (I8.f.p(iArr, iArr2, iArr3) != 0 || (iArr3[13] == -1 && I8.m.p(14, iArr3, f856b))) {
            int[] iArr4 = f857c;
            if (I8.m.e(iArr4.length, iArr4, iArr3) != 0) {
                I8.m.s(14, iArr3, iArr4.length);
            }
        }
    }

    public static void f(int[] iArr, int[] iArr2) {
        if (I8.f.k(iArr)) {
            I8.f.u(iArr2);
        } else {
            I8.f.r(f855a, iArr, iArr2);
        }
    }

    public static void g(int[] iArr, int[] iArr2) {
        if (I8.f.n(6803, I8.f.m(6803, iArr, 7, iArr, 0, iArr2, 0), iArr2, 0) != 0 || (iArr2[6] == -1 && I8.f.i(iArr2, f855a))) {
            I8.m.b(7, 6803, iArr2);
        }
    }

    public static void h(int i9, int[] iArr) {
        if ((i9 == 0 || I8.f.o(6803, i9, iArr, 0) == 0) && !(iArr[6] == -1 && I8.f.i(iArr, f855a))) {
            return;
        }
        I8.m.b(7, 6803, iArr);
    }

    public static void i(int[] iArr, int[] iArr2) {
        int[] e9 = I8.f.e();
        I8.f.q(iArr, e9);
        g(e9, iArr2);
    }

    public static void j(int[] iArr, int i9, int[] iArr2) {
        int[] e9 = I8.f.e();
        I8.f.q(iArr, e9);
        g(e9, iArr2);
        while (true) {
            i9--;
            if (i9 <= 0) {
                return;
            }
            I8.f.q(iArr2, e9);
            g(e9, iArr2);
        }
    }

    public static void k(int[] iArr, int[] iArr2, int[] iArr3) {
        if (I8.f.r(iArr, iArr2, iArr3) != 0) {
            I8.m.K(7, 6803, iArr3);
        }
    }

    public static void l(int[] iArr, int[] iArr2) {
        if (I8.m.D(7, iArr, 0, iArr2) != 0 || (iArr2[6] == -1 && I8.f.i(iArr2, f855a))) {
            I8.m.b(7, 6803, iArr2);
        }
    }
}
