package F8;

/* renamed from: F8.t, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC0469t {

    /* renamed from: a, reason: collision with root package name */
    static final int[] f846a = {-1, -1, -2, -1, -1, -1};

    /* renamed from: b, reason: collision with root package name */
    static final int[] f847b = {1, 0, 2, 0, 1, 0, -2, -1, -3, -1, -1, -1};

    /* renamed from: c, reason: collision with root package name */
    private static final int[] f848c = {-1, -1, -3, -1, -2, -1, 1, 0, 2};

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (I8.e.a(iArr, iArr2, iArr3) != 0 || (iArr3[5] == -1 && I8.e.p(iArr3, f846a))) {
            c(iArr3);
        }
    }

    public static void b(int[] iArr, int[] iArr2) {
        if (I8.m.r(6, iArr, iArr2) != 0 || (iArr2[5] == -1 && I8.e.p(iArr2, f846a))) {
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
        long j12 = j10 + (4294967295L & iArr[2]) + 1;
        iArr[2] = (int) j12;
        if ((j12 >> 32) != 0) {
            I8.m.s(6, iArr, 3);
        }
    }

    public static int[] d(java.math.BigInteger bigInteger) {
        int[] l9 = I8.e.l(bigInteger);
        if (l9[5] == -1) {
            int[] iArr = f846a;
            if (I8.e.p(l9, iArr)) {
                I8.e.E(iArr, l9);
            }
        }
        return l9;
    }

    public static void e(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] g9 = I8.e.g();
        I8.e.v(iArr, iArr2, g9);
        h(g9, iArr3);
    }

    public static void f(int[] iArr, int[] iArr2, int[] iArr3) {
        if (I8.e.z(iArr, iArr2, iArr3) != 0 || (iArr3[11] == -1 && I8.m.p(12, iArr3, f847b))) {
            int[] iArr4 = f848c;
            if (I8.m.e(iArr4.length, iArr4, iArr3) != 0) {
                I8.m.s(12, iArr3, iArr4.length);
            }
        }
    }

    public static void g(int[] iArr, int[] iArr2) {
        if (I8.e.s(iArr)) {
            I8.e.H(iArr2);
        } else {
            I8.e.D(f846a, iArr, iArr2);
        }
    }

    public static void h(int[] iArr, int[] iArr2) {
        long j9 = iArr[6] & 4294967295L;
        long j10 = iArr[7] & 4294967295L;
        long j11 = (iArr[10] & 4294967295L) + j9;
        long j12 = (iArr[11] & 4294967295L) + j10;
        long j13 = (iArr[0] & 4294967295L) + j11;
        int i9 = (int) j13;
        long j14 = (j13 >> 32) + (iArr[1] & 4294967295L) + j12;
        int i10 = (int) j14;
        iArr2[1] = i10;
        long j15 = j11 + (iArr[8] & 4294967295L);
        long j16 = j12 + (iArr[9] & 4294967295L);
        long j17 = (j14 >> 32) + (iArr[2] & 4294967295L) + j15;
        long j18 = j17 & 4294967295L;
        long j19 = (j17 >> 32) + (iArr[3] & 4294967295L) + j16;
        iArr2[3] = (int) j19;
        long j20 = (j19 >> 32) + (iArr[4] & 4294967295L) + (j15 - j9);
        iArr2[4] = (int) j20;
        long j21 = (j20 >> 32) + (iArr[5] & 4294967295L) + (j16 - j10);
        iArr2[5] = (int) j21;
        long j22 = j21 >> 32;
        long j23 = j18 + j22;
        long j24 = j22 + (i9 & 4294967295L);
        iArr2[0] = (int) j24;
        long j25 = j24 >> 32;
        if (j25 != 0) {
            long j26 = j25 + (i10 & 4294967295L);
            iArr2[1] = (int) j26;
            j23 += j26 >> 32;
        }
        iArr2[2] = (int) j23;
        if (((j23 >> 32) == 0 || I8.m.s(6, iArr2, 3) == 0) && !(iArr2[5] == -1 && I8.e.p(iArr2, f846a))) {
            return;
        }
        c(iArr2);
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
            long j14 = j12 + (4294967295L & iArr[2]) + j10;
            iArr[2] = (int) j14;
            j9 = j14 >> 32;
        } else {
            j9 = 0;
        }
        if ((j9 == 0 || I8.m.s(6, iArr, 3) == 0) && !(iArr[5] == -1 && I8.e.p(iArr, f846a))) {
            return;
        }
        c(iArr);
    }

    public static void j(int[] iArr, int[] iArr2) {
        int[] g9 = I8.e.g();
        I8.e.B(iArr, g9);
        h(g9, iArr2);
    }

    public static void k(int[] iArr, int i9, int[] iArr2) {
        int[] g9 = I8.e.g();
        I8.e.B(iArr, g9);
        h(g9, iArr2);
        while (true) {
            i9--;
            if (i9 <= 0) {
                return;
            }
            I8.e.B(iArr2, g9);
            h(g9, iArr2);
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
        long j12 = j10 + ((4294967295L & iArr[2]) - 1);
        iArr[2] = (int) j12;
        if ((j12 >> 32) != 0) {
            I8.m.l(6, iArr, 3);
        }
    }

    public static void m(int[] iArr, int[] iArr2, int[] iArr3) {
        if (I8.e.D(iArr, iArr2, iArr3) != 0) {
            l(iArr3);
        }
    }

    public static void n(int[] iArr, int[] iArr2) {
        if (I8.m.D(6, iArr, 0, iArr2) != 0 || (iArr2[5] == -1 && I8.e.p(iArr2, f846a))) {
            c(iArr2);
        }
    }
}
