package F8;

/* renamed from: F8.p, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC0462p {

    /* renamed from: a, reason: collision with root package name */
    static final int[] f837a = {-4553, -2, -1, -1, -1, -1};

    /* renamed from: b, reason: collision with root package name */
    static final int[] f838b = {20729809, 9106, 1, 0, 0, 0, -9106, -3, -1, -1, -1, -1};

    /* renamed from: c, reason: collision with root package name */
    private static final int[] f839c = {-20729809, -9107, -2, -1, -1, -1, 9105, 2};

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (I8.e.a(iArr, iArr2, iArr3) != 0 || (iArr3[5] == -1 && I8.e.p(iArr3, f837a))) {
            I8.m.b(6, 4553, iArr3);
        }
    }

    public static void b(int[] iArr, int[] iArr2) {
        if (I8.m.r(6, iArr, iArr2) != 0 || (iArr2[5] == -1 && I8.e.p(iArr2, f837a))) {
            I8.m.b(6, 4553, iArr2);
        }
    }

    public static int[] c(java.math.BigInteger bigInteger) {
        int[] l9 = I8.e.l(bigInteger);
        if (l9[5] == -1) {
            int[] iArr = f837a;
            if (I8.e.p(l9, iArr)) {
                I8.e.E(iArr, l9);
            }
        }
        return l9;
    }

    public static void d(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] g9 = I8.e.g();
        I8.e.v(iArr, iArr2, g9);
        g(g9, iArr3);
    }

    public static void e(int[] iArr, int[] iArr2, int[] iArr3) {
        if (I8.e.z(iArr, iArr2, iArr3) != 0 || (iArr3[11] == -1 && I8.m.p(12, iArr3, f838b))) {
            int[] iArr4 = f839c;
            if (I8.m.e(iArr4.length, iArr4, iArr3) != 0) {
                I8.m.s(12, iArr3, iArr4.length);
            }
        }
    }

    public static void f(int[] iArr, int[] iArr2) {
        if (I8.e.s(iArr)) {
            I8.e.H(iArr2);
        } else {
            I8.e.D(f837a, iArr, iArr2);
        }
    }

    public static void g(int[] iArr, int[] iArr2) {
        if (I8.e.x(4553, I8.e.w(4553, iArr, 6, iArr, 0, iArr2, 0), iArr2, 0) != 0 || (iArr2[5] == -1 && I8.e.p(iArr2, f837a))) {
            I8.m.b(6, 4553, iArr2);
        }
    }

    public static void h(int i9, int[] iArr) {
        if ((i9 == 0 || I8.e.y(4553, i9, iArr, 0) == 0) && !(iArr[5] == -1 && I8.e.p(iArr, f837a))) {
            return;
        }
        I8.m.b(6, 4553, iArr);
    }

    public static void i(int[] iArr, int[] iArr2) {
        int[] g9 = I8.e.g();
        I8.e.B(iArr, g9);
        g(g9, iArr2);
    }

    public static void j(int[] iArr, int i9, int[] iArr2) {
        int[] g9 = I8.e.g();
        I8.e.B(iArr, g9);
        g(g9, iArr2);
        while (true) {
            i9--;
            if (i9 <= 0) {
                return;
            }
            I8.e.B(iArr2, g9);
            g(g9, iArr2);
        }
    }

    public static void k(int[] iArr, int[] iArr2, int[] iArr3) {
        if (I8.e.D(iArr, iArr2, iArr3) != 0) {
            I8.m.K(6, 4553, iArr3);
        }
    }

    public static void l(int[] iArr, int[] iArr2) {
        if (I8.m.D(6, iArr, 0, iArr2) != 0 || (iArr2[5] == -1 && I8.e.p(iArr2, f837a))) {
            I8.m.b(6, 4553, iArr2);
        }
    }
}
