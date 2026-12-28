package F8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class S {

    /* renamed from: a, reason: collision with root package name */
    static final int[] f792a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 511};

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        int a9 = I8.m.a(16, iArr, iArr2, iArr3) + iArr[16] + iArr2[16];
        if (a9 > 511 || (a9 == 511 && I8.m.m(16, iArr3, f792a))) {
            a9 = (a9 + I8.m.q(16, iArr3)) & 511;
        }
        iArr3[16] = a9;
    }

    public static void b(int[] iArr, int[] iArr2) {
        int r9 = I8.m.r(16, iArr, iArr2) + iArr[16];
        if (r9 > 511 || (r9 == 511 && I8.m.m(16, iArr2, f792a))) {
            r9 = (r9 + I8.m.q(16, iArr2)) & 511;
        }
        iArr2[16] = r9;
    }

    public static int[] c(java.math.BigInteger bigInteger) {
        int[] n9 = I8.m.n(521, bigInteger);
        if (I8.m.m(17, n9, f792a)) {
            I8.m.P(17, n9);
        }
        return n9;
    }

    protected static void d(int[] iArr, int[] iArr2, int[] iArr3) {
        I8.k.a(iArr, iArr2, iArr3);
        int i9 = iArr[16];
        int i10 = iArr2[16];
        iArr3[32] = I8.m.w(16, i9, iArr2, i10, iArr, iArr3, 16) + (i9 * i10);
    }

    protected static void e(int[] iArr, int[] iArr2) {
        I8.k.b(iArr, iArr2);
        int i9 = iArr[16];
        iArr2[32] = I8.m.x(16, i9 << 1, iArr, 0, iArr2, 16) + (i9 * i9);
    }

    public static void f(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] i9 = I8.m.i(33);
        d(iArr, iArr2, i9);
        h(i9, iArr3);
    }

    public static void g(int[] iArr, int[] iArr2) {
        if (I8.m.v(17, iArr)) {
            I8.m.P(17, iArr2);
        } else {
            I8.m.J(17, f792a, iArr, iArr2);
        }
    }

    public static void h(int[] iArr, int[] iArr2) {
        int i9 = iArr[32];
        int A9 = (I8.m.A(16, iArr, 16, 9, i9, iArr2, 0) >>> 23) + (i9 >>> 9) + I8.m.e(16, iArr, iArr2);
        if (A9 > 511 || (A9 == 511 && I8.m.m(16, iArr2, f792a))) {
            A9 = (A9 + I8.m.q(16, iArr2)) & 511;
        }
        iArr2[16] = A9;
    }

    public static void i(int[] iArr) {
        int i9 = iArr[16];
        int g9 = I8.m.g(16, i9 >>> 9, iArr) + (i9 & 511);
        if (g9 > 511 || (g9 == 511 && I8.m.m(16, iArr, f792a))) {
            g9 = (g9 + I8.m.q(16, iArr)) & 511;
        }
        iArr[16] = g9;
    }

    public static void j(int[] iArr, int[] iArr2) {
        int[] i9 = I8.m.i(33);
        e(iArr, i9);
        h(i9, iArr2);
    }

    public static void k(int[] iArr, int i9, int[] iArr2) {
        int[] i10 = I8.m.i(33);
        e(iArr, i10);
        h(i10, iArr2);
        while (true) {
            i9--;
            if (i9 <= 0) {
                return;
            }
            e(iArr2, i10);
            h(i10, iArr2);
        }
    }

    public static void l(int[] iArr, int[] iArr2, int[] iArr3) {
        int J9 = (I8.m.J(16, iArr, iArr2, iArr3) + iArr[16]) - iArr2[16];
        if (J9 < 0) {
            J9 = (J9 + I8.m.k(16, iArr3)) & 511;
        }
        iArr3[16] = J9;
    }

    public static void m(int[] iArr, int[] iArr2) {
        int i9 = iArr[16];
        iArr2[16] = (I8.m.D(16, iArr, i9 << 23, iArr2) | (i9 << 1)) & 511;
    }
}
