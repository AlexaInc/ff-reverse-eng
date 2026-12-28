package E8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    static final int[] f620a = {-1, -1, 0, -1, -1, -1, -1, -2};

    /* renamed from: b, reason: collision with root package name */
    static final int[] f621b = {1, 0, -2, 1, 1, -2, 0, 2, -2, -3, 3, -2, -1, -1, 0, -2};

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (I8.g.a(iArr, iArr2, iArr3) != 0 || ((iArr3[7] >>> 1) >= Integer.MAX_VALUE && I8.g.q(iArr3, f620a))) {
            c(iArr3);
        }
    }

    public static void b(int[] iArr, int[] iArr2) {
        if (I8.m.r(8, iArr, iArr2) != 0 || ((iArr2[7] >>> 1) >= Integer.MAX_VALUE && I8.g.q(iArr2, f620a))) {
            c(iArr2);
        }
    }

    private static void c(int[] iArr) {
        long j9 = (iArr[0] & 4294967295L) + 1;
        iArr[0] = (int) j9;
        long j10 = j9 >> 32;
        if (j10 != 0) {
            long j11 = j10 + (iArr[1] & 4294967295L);
            iArr[1] = (int) j11;
            j10 = j11 >> 32;
        }
        long j12 = j10 + ((iArr[2] & 4294967295L) - 1);
        iArr[2] = (int) j12;
        long j13 = (j12 >> 32) + (iArr[3] & 4294967295L) + 1;
        iArr[3] = (int) j13;
        long j14 = j13 >> 32;
        if (j14 != 0) {
            long j15 = j14 + (iArr[4] & 4294967295L);
            iArr[4] = (int) j15;
            long j16 = (j15 >> 32) + (iArr[5] & 4294967295L);
            iArr[5] = (int) j16;
            long j17 = (j16 >> 32) + (iArr[6] & 4294967295L);
            iArr[6] = (int) j17;
            j14 = j17 >> 32;
        }
        iArr[7] = (int) (j14 + (4294967295L & iArr[7]) + 1);
    }

    public static int[] d(java.math.BigInteger bigInteger) {
        int[] m9 = I8.g.m(bigInteger);
        if ((m9[7] >>> 1) >= Integer.MAX_VALUE) {
            int[] iArr = f620a;
            if (I8.g.q(m9, iArr)) {
                I8.g.G(iArr, m9);
            }
        }
        return m9;
    }

    public static void e(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] h9 = I8.g.h();
        I8.g.w(iArr, iArr2, h9);
        h(h9, iArr3);
    }

    public static void f(int[] iArr, int[] iArr2, int[] iArr3) {
        if (I8.g.A(iArr, iArr2, iArr3) != 0 || ((iArr3[15] >>> 1) >= Integer.MAX_VALUE && I8.m.p(16, iArr3, f621b))) {
            I8.m.M(16, f621b, iArr3);
        }
    }

    public static void g(int[] iArr, int[] iArr2) {
        if (I8.g.t(iArr)) {
            I8.g.J(iArr2);
        } else {
            I8.g.F(f620a, iArr, iArr2);
        }
    }

    public static void h(int[] iArr, int[] iArr2) {
        long j9 = iArr[8] & 4294967295L;
        long j10 = iArr[9] & 4294967295L;
        long j11 = iArr[10] & 4294967295L;
        long j12 = iArr[11] & 4294967295L;
        long j13 = iArr[12] & 4294967295L;
        long j14 = iArr[13] & 4294967295L;
        long j15 = iArr[14] & 4294967295L;
        long j16 = iArr[15] & 4294967295L;
        long j17 = j11 + j12;
        long j18 = j14 + j15;
        long j19 = j18 + (j16 << 1);
        long j20 = j9 + j10 + j18;
        long j21 = j17 + j13 + j16 + j20;
        long j22 = (iArr[0] & 4294967295L) + j21 + j14 + j15 + j16;
        iArr2[0] = (int) j22;
        long j23 = (j22 >> 32) + (((iArr[1] & 4294967295L) + j21) - j9) + j15 + j16;
        iArr2[1] = (int) j23;
        long j24 = (j23 >> 32) + ((iArr[2] & 4294967295L) - j20);
        iArr2[2] = (int) j24;
        long j25 = (j24 >> 32) + ((((iArr[3] & 4294967295L) + j21) - j10) - j11) + j14;
        iArr2[3] = (int) j25;
        long j26 = (j25 >> 32) + ((((iArr[4] & 4294967295L) + j21) - j17) - j9) + j15;
        iArr2[4] = (int) j26;
        long j27 = (j26 >> 32) + (iArr[5] & 4294967295L) + j19 + j11;
        iArr2[5] = (int) j27;
        long j28 = (j27 >> 32) + (iArr[6] & 4294967295L) + j12 + j15 + j16;
        iArr2[6] = (int) j28;
        long j29 = (j28 >> 32) + (iArr[7] & 4294967295L) + j21 + j19 + j13;
        iArr2[7] = (int) j29;
        i((int) (j29 >> 32), iArr2);
    }

    public static void i(int i9, int[] iArr) {
        long j9;
        if (i9 != 0) {
            long j10 = i9 & 4294967295L;
            long j11 = (iArr[0] & 4294967295L) + j10;
            iArr[0] = (int) j11;
            long j12 = j11 >> 32;
            if (j12 != 0) {
                long j13 = j12 + (iArr[1] & 4294967295L);
                iArr[1] = (int) j13;
                j12 = j13 >> 32;
            }
            long j14 = j12 + ((iArr[2] & 4294967295L) - j10);
            iArr[2] = (int) j14;
            long j15 = (j14 >> 32) + (iArr[3] & 4294967295L) + j10;
            iArr[3] = (int) j15;
            long j16 = j15 >> 32;
            if (j16 != 0) {
                long j17 = j16 + (iArr[4] & 4294967295L);
                iArr[4] = (int) j17;
                long j18 = (j17 >> 32) + (iArr[5] & 4294967295L);
                iArr[5] = (int) j18;
                long j19 = (j18 >> 32) + (iArr[6] & 4294967295L);
                iArr[6] = (int) j19;
                j16 = j19 >> 32;
            }
            long j20 = j16 + (4294967295L & iArr[7]) + j10;
            iArr[7] = (int) j20;
            j9 = j20 >> 32;
        } else {
            j9 = 0;
        }
        if (j9 != 0 || ((iArr[7] >>> 1) >= Integer.MAX_VALUE && I8.g.q(iArr, f620a))) {
            c(iArr);
        }
    }

    public static void j(int[] iArr, int[] iArr2) {
        int[] h9 = I8.g.h();
        I8.g.D(iArr, h9);
        h(h9, iArr2);
    }

    public static void k(int[] iArr, int i9, int[] iArr2) {
        int[] h9 = I8.g.h();
        I8.g.D(iArr, h9);
        h(h9, iArr2);
        while (true) {
            i9--;
            if (i9 <= 0) {
                return;
            }
            I8.g.D(iArr2, h9);
            h(h9, iArr2);
        }
    }

    private static void l(int[] iArr) {
        long j9 = (iArr[0] & 4294967295L) - 1;
        iArr[0] = (int) j9;
        long j10 = j9 >> 32;
        if (j10 != 0) {
            long j11 = j10 + (iArr[1] & 4294967295L);
            iArr[1] = (int) j11;
            j10 = j11 >> 32;
        }
        long j12 = j10 + (iArr[2] & 4294967295L) + 1;
        iArr[2] = (int) j12;
        long j13 = (j12 >> 32) + ((iArr[3] & 4294967295L) - 1);
        iArr[3] = (int) j13;
        long j14 = j13 >> 32;
        if (j14 != 0) {
            long j15 = j14 + (iArr[4] & 4294967295L);
            iArr[4] = (int) j15;
            long j16 = (j15 >> 32) + (iArr[5] & 4294967295L);
            iArr[5] = (int) j16;
            long j17 = (j16 >> 32) + (iArr[6] & 4294967295L);
            iArr[6] = (int) j17;
            j14 = j17 >> 32;
        }
        iArr[7] = (int) (j14 + ((4294967295L & iArr[7]) - 1));
    }

    public static void m(int[] iArr, int[] iArr2, int[] iArr3) {
        if (I8.g.F(iArr, iArr2, iArr3) != 0) {
            l(iArr3);
        }
    }

    public static void n(int[] iArr, int[] iArr2) {
        if (I8.m.D(8, iArr, 0, iArr2) != 0 || ((iArr2[7] >>> 1) >= Integer.MAX_VALUE && I8.g.q(iArr2, f620a))) {
            c(iArr2);
        }
    }
}
