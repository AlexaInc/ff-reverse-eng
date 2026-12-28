package F8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class B {

    /* renamed from: a, reason: collision with root package name */
    static final int[] f755a = {1, 0, 0, -1, -1, -1, -1};

    /* renamed from: b, reason: collision with root package name */
    static final int[] f756b = {1, 0, 0, -2, -1, -1, 0, 2, 0, 0, -2, -1, -1, -1};

    /* renamed from: c, reason: collision with root package name */
    private static final int[] f757c = {-1, -1, -1, 1, 0, 0, -1, -3, -1, -1, 1};

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (I8.f.a(iArr, iArr2, iArr3) != 0 || (iArr3[6] == -1 && I8.f.i(iArr3, f755a))) {
            c(iArr3);
        }
    }

    public static void b(int[] iArr, int[] iArr2) {
        if (I8.m.r(7, iArr, iArr2) != 0 || (iArr2[6] == -1 && I8.f.i(iArr2, f755a))) {
            c(iArr2);
        }
    }

    private static void c(int[] iArr) {
        long j9 = (iArr[0] & 4294967295L) - 1;
        iArr[0] = (int) j9;
        long j10 = j9 >> 32;
        if (j10 != 0) {
            long j11 = j10 + (iArr[1] & 4294967295L);
            iArr[1] = (int) j11;
            long j12 = (j11 >> 32) + (iArr[2] & 4294967295L);
            iArr[2] = (int) j12;
            j10 = j12 >> 32;
        }
        long j13 = j10 + (4294967295L & iArr[3]) + 1;
        iArr[3] = (int) j13;
        if ((j13 >> 32) != 0) {
            I8.m.s(7, iArr, 4);
        }
    }

    public static int[] d(java.math.BigInteger bigInteger) {
        int[] g9 = I8.f.g(bigInteger);
        if (g9[6] == -1) {
            int[] iArr = f755a;
            if (I8.f.i(g9, iArr)) {
                I8.f.s(iArr, g9);
            }
        }
        return g9;
    }

    public static void e(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] e9 = I8.f.e();
        I8.f.l(iArr, iArr2, e9);
        h(e9, iArr3);
    }

    public static void f(int[] iArr, int[] iArr2, int[] iArr3) {
        if (I8.f.p(iArr, iArr2, iArr3) != 0 || (iArr3[13] == -1 && I8.m.p(14, iArr3, f756b))) {
            int[] iArr4 = f757c;
            if (I8.m.e(iArr4.length, iArr4, iArr3) != 0) {
                I8.m.s(14, iArr3, iArr4.length);
            }
        }
    }

    public static void g(int[] iArr, int[] iArr2) {
        if (I8.f.k(iArr)) {
            I8.f.u(iArr2);
        } else {
            I8.f.r(f755a, iArr, iArr2);
        }
    }

    public static void h(int[] iArr, int[] iArr2) {
        long j9 = iArr[10] & 4294967295L;
        long j10 = iArr[11] & 4294967295L;
        long j11 = iArr[12] & 4294967295L;
        long j12 = iArr[13] & 4294967295L;
        long j13 = ((iArr[7] & 4294967295L) + j10) - 1;
        long j14 = (iArr[8] & 4294967295L) + j11;
        long j15 = (iArr[9] & 4294967295L) + j12;
        long j16 = (iArr[0] & 4294967295L) - j13;
        long j17 = j16 & 4294967295L;
        long j18 = (j16 >> 32) + ((iArr[1] & 4294967295L) - j14);
        int i9 = (int) j18;
        iArr2[1] = i9;
        long j19 = (j18 >> 32) + ((iArr[2] & 4294967295L) - j15);
        int i10 = (int) j19;
        iArr2[2] = i10;
        long j20 = (j19 >> 32) + (((iArr[3] & 4294967295L) + j13) - j9);
        long j21 = j20 & 4294967295L;
        long j22 = (j20 >> 32) + (((iArr[4] & 4294967295L) + j14) - j10);
        iArr2[4] = (int) j22;
        long j23 = (j22 >> 32) + (((iArr[5] & 4294967295L) + j15) - j11);
        iArr2[5] = (int) j23;
        long j24 = (j23 >> 32) + (((iArr[6] & 4294967295L) + j9) - j12);
        iArr2[6] = (int) j24;
        long j25 = (j24 >> 32) + 1;
        long j26 = j21 + j25;
        long j27 = j17 - j25;
        iArr2[0] = (int) j27;
        long j28 = j27 >> 32;
        if (j28 != 0) {
            long j29 = j28 + (i9 & 4294967295L);
            iArr2[1] = (int) j29;
            long j30 = (j29 >> 32) + (i10 & 4294967295L);
            iArr2[2] = (int) j30;
            j26 += j30 >> 32;
        }
        iArr2[3] = (int) j26;
        if (((j26 >> 32) == 0 || I8.m.s(7, iArr2, 4) == 0) && !(iArr2[6] == -1 && I8.f.i(iArr2, f755a))) {
            return;
        }
        c(iArr2);
    }

    public static void i(int i9, int[] iArr) {
        long j9;
        if (i9 != 0) {
            long j10 = i9 & 4294967295L;
            long j11 = (iArr[0] & 4294967295L) - j10;
            iArr[0] = (int) j11;
            long j12 = j11 >> 32;
            if (j12 != 0) {
                long j13 = j12 + (iArr[1] & 4294967295L);
                iArr[1] = (int) j13;
                long j14 = (j13 >> 32) + (iArr[2] & 4294967295L);
                iArr[2] = (int) j14;
                j12 = j14 >> 32;
            }
            long j15 = j12 + (4294967295L & iArr[3]) + j10;
            iArr[3] = (int) j15;
            j9 = j15 >> 32;
        } else {
            j9 = 0;
        }
        if ((j9 == 0 || I8.m.s(7, iArr, 4) == 0) && !(iArr[6] == -1 && I8.f.i(iArr, f755a))) {
            return;
        }
        c(iArr);
    }

    public static void j(int[] iArr, int[] iArr2) {
        int[] e9 = I8.f.e();
        I8.f.q(iArr, e9);
        h(e9, iArr2);
    }

    public static void k(int[] iArr, int i9, int[] iArr2) {
        int[] e9 = I8.f.e();
        I8.f.q(iArr, e9);
        h(e9, iArr2);
        while (true) {
            i9--;
            if (i9 <= 0) {
                return;
            }
            I8.f.q(iArr2, e9);
            h(e9, iArr2);
        }
    }

    private static void l(int[] iArr) {
        long j9 = (iArr[0] & 4294967295L) + 1;
        iArr[0] = (int) j9;
        long j10 = j9 >> 32;
        if (j10 != 0) {
            long j11 = j10 + (iArr[1] & 4294967295L);
            iArr[1] = (int) j11;
            long j12 = (j11 >> 32) + (iArr[2] & 4294967295L);
            iArr[2] = (int) j12;
            j10 = j12 >> 32;
        }
        long j13 = j10 + ((4294967295L & iArr[3]) - 1);
        iArr[3] = (int) j13;
        if ((j13 >> 32) != 0) {
            I8.m.l(7, iArr, 4);
        }
    }

    public static void m(int[] iArr, int[] iArr2, int[] iArr3) {
        if (I8.f.r(iArr, iArr2, iArr3) != 0) {
            l(iArr3);
        }
    }

    public static void n(int[] iArr, int[] iArr2) {
        if (I8.m.D(7, iArr, 0, iArr2) != 0 || (iArr2[6] == -1 && I8.f.i(iArr2, f755a))) {
            c(iArr2);
        }
    }
}
