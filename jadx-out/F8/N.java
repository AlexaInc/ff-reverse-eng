package F8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class N {

    /* renamed from: a, reason: collision with root package name */
    static final int[] f782a = {-1, 0, 0, -1, -2, -1, -1, -1, -1, -1, -1, -1};

    /* renamed from: b, reason: collision with root package name */
    static final int[] f783b = {1, -2, 0, 2, 0, -2, 0, 2, 1, 0, 0, 0, -2, 1, 0, -2, -3, -1, -1, -1, -1, -1, -1, -1};

    /* renamed from: c, reason: collision with root package name */
    private static final int[] f784c = {-1, 1, -1, -3, -1, 1, -1, -3, -2, -1, -1, -1, 1, -2, -1, 1, 2};

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (I8.m.a(12, iArr, iArr2, iArr3) != 0 || (iArr3[11] == -1 && I8.m.p(12, iArr3, f782a))) {
            d(iArr3);
        }
    }

    public static void b(int[] iArr, int[] iArr2, int[] iArr3) {
        if (I8.m.a(24, iArr, iArr2, iArr3) != 0 || (iArr3[23] == -1 && I8.m.p(24, iArr3, f783b))) {
            int[] iArr4 = f784c;
            if (I8.m.e(iArr4.length, iArr4, iArr3) != 0) {
                I8.m.s(24, iArr3, iArr4.length);
            }
        }
    }

    public static void c(int[] iArr, int[] iArr2) {
        if (I8.m.r(12, iArr, iArr2) != 0 || (iArr2[11] == -1 && I8.m.p(12, iArr2, f782a))) {
            d(iArr2);
        }
    }

    private static void d(int[] iArr) {
        long j9 = (iArr[0] & 4294967295L) + 1;
        iArr[0] = (int) j9;
        long j10 = (j9 >> 32) + ((iArr[1] & 4294967295L) - 1);
        iArr[1] = (int) j10;
        long j11 = j10 >> 32;
        if (j11 != 0) {
            long j12 = j11 + (iArr[2] & 4294967295L);
            iArr[2] = (int) j12;
            j11 = j12 >> 32;
        }
        long j13 = j11 + (iArr[3] & 4294967295L) + 1;
        iArr[3] = (int) j13;
        long j14 = (j13 >> 32) + (4294967295L & iArr[4]) + 1;
        iArr[4] = (int) j14;
        if ((j14 >> 32) != 0) {
            I8.m.s(12, iArr, 5);
        }
    }

    public static int[] e(java.math.BigInteger bigInteger) {
        int[] n9 = I8.m.n(384, bigInteger);
        if (n9[11] == -1) {
            int[] iArr = f782a;
            if (I8.m.p(12, n9, iArr)) {
                I8.m.M(12, iArr, n9);
            }
        }
        return n9;
    }

    public static void f(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] i9 = I8.m.i(24);
        I8.i.a(iArr, iArr2, i9);
        h(i9, iArr3);
    }

    public static void g(int[] iArr, int[] iArr2) {
        if (I8.m.v(12, iArr)) {
            I8.m.P(12, iArr2);
        } else {
            I8.m.J(12, f782a, iArr, iArr2);
        }
    }

    public static void h(int[] iArr, int[] iArr2) {
        long j9 = iArr[16] & 4294967295L;
        long j10 = iArr[17] & 4294967295L;
        long j11 = iArr[18] & 4294967295L;
        long j12 = iArr[19] & 4294967295L;
        long j13 = iArr[20] & 4294967295L;
        long j14 = iArr[21] & 4294967295L;
        long j15 = iArr[22] & 4294967295L;
        long j16 = iArr[23] & 4294967295L;
        long j17 = ((iArr[12] & 4294967295L) + j13) - 1;
        long j18 = (iArr[13] & 4294967295L) + j15;
        long j19 = (iArr[14] & 4294967295L) + j15 + j16;
        long j20 = (iArr[15] & 4294967295L) + j16;
        long j21 = j10 + j14;
        long j22 = j14 - j16;
        long j23 = j15 - j16;
        long j24 = j17 + j22;
        long j25 = (iArr[0] & 4294967295L) + j24;
        iArr2[0] = (int) j25;
        long j26 = (j25 >> 32) + (((iArr[1] & 4294967295L) + j16) - j17) + j18;
        iArr2[1] = (int) j26;
        long j27 = (j26 >> 32) + (((iArr[2] & 4294967295L) - j14) - j18) + j19;
        iArr2[2] = (int) j27;
        long j28 = (j27 >> 32) + ((iArr[3] & 4294967295L) - j19) + j20 + j24;
        iArr2[3] = (int) j28;
        long j29 = (j28 >> 32) + (((((iArr[4] & 4294967295L) + j9) + j14) + j18) - j20) + j24;
        iArr2[4] = (int) j29;
        long j30 = (j29 >> 32) + ((iArr[5] & 4294967295L) - j9) + j18 + j19 + j21;
        iArr2[5] = (int) j30;
        long j31 = (j30 >> 32) + (((iArr[6] & 4294967295L) + j11) - j10) + j19 + j20;
        iArr2[6] = (int) j31;
        long j32 = (j31 >> 32) + ((((iArr[7] & 4294967295L) + j9) + j12) - j11) + j20;
        iArr2[7] = (int) j32;
        long j33 = (j32 >> 32) + (((((iArr[8] & 4294967295L) + j9) + j10) + j13) - j12);
        iArr2[8] = (int) j33;
        long j34 = (j33 >> 32) + (((iArr[9] & 4294967295L) + j11) - j13) + j21;
        iArr2[9] = (int) j34;
        long j35 = (j34 >> 32) + ((((iArr[10] & 4294967295L) + j11) + j12) - j22) + j23;
        iArr2[10] = (int) j35;
        long j36 = (j35 >> 32) + ((((iArr[11] & 4294967295L) + j12) + j13) - j23);
        iArr2[11] = (int) j36;
        i((int) ((j36 >> 32) + 1), iArr2);
    }

    public static void i(int i9, int[] iArr) {
        long j9;
        if (i9 != 0) {
            long j10 = i9 & 4294967295L;
            long j11 = (iArr[0] & 4294967295L) + j10;
            iArr[0] = (int) j11;
            long j12 = (j11 >> 32) + ((iArr[1] & 4294967295L) - j10);
            iArr[1] = (int) j12;
            long j13 = j12 >> 32;
            if (j13 != 0) {
                long j14 = j13 + (iArr[2] & 4294967295L);
                iArr[2] = (int) j14;
                j13 = j14 >> 32;
            }
            long j15 = j13 + (iArr[3] & 4294967295L) + j10;
            iArr[3] = (int) j15;
            long j16 = (j15 >> 32) + (4294967295L & iArr[4]) + j10;
            iArr[4] = (int) j16;
            j9 = j16 >> 32;
        } else {
            j9 = 0;
        }
        if ((j9 == 0 || I8.m.s(12, iArr, 5) == 0) && !(iArr[11] == -1 && I8.m.p(12, iArr, f782a))) {
            return;
        }
        d(iArr);
    }

    public static void j(int[] iArr, int[] iArr2) {
        int[] i9 = I8.m.i(24);
        I8.i.b(iArr, i9);
        h(i9, iArr2);
    }

    public static void k(int[] iArr, int i9, int[] iArr2) {
        int[] i10 = I8.m.i(24);
        I8.i.b(iArr, i10);
        h(i10, iArr2);
        while (true) {
            i9--;
            if (i9 <= 0) {
                return;
            }
            I8.i.b(iArr2, i10);
            h(i10, iArr2);
        }
    }

    private static void l(int[] iArr) {
        long j9 = (iArr[0] & 4294967295L) - 1;
        iArr[0] = (int) j9;
        long j10 = (j9 >> 32) + (iArr[1] & 4294967295L) + 1;
        iArr[1] = (int) j10;
        long j11 = j10 >> 32;
        if (j11 != 0) {
            long j12 = j11 + (iArr[2] & 4294967295L);
            iArr[2] = (int) j12;
            j11 = j12 >> 32;
        }
        long j13 = j11 + ((iArr[3] & 4294967295L) - 1);
        iArr[3] = (int) j13;
        long j14 = (j13 >> 32) + ((4294967295L & iArr[4]) - 1);
        iArr[4] = (int) j14;
        if ((j14 >> 32) != 0) {
            I8.m.l(12, iArr, 5);
        }
    }

    public static void m(int[] iArr, int[] iArr2, int[] iArr3) {
        if (I8.m.J(12, iArr, iArr2, iArr3) != 0) {
            l(iArr3);
        }
    }

    public static void n(int[] iArr, int[] iArr2) {
        if (I8.m.D(12, iArr, 0, iArr2) != 0 || (iArr2[11] == -1 && I8.m.p(12, iArr2, f782a))) {
            d(iArr2);
        }
    }
}
