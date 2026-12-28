package F8;

/* renamed from: F8.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC0434b {

    /* renamed from: a, reason: collision with root package name */
    static final int[] f805a = {-1, -1, -1, -3};

    /* renamed from: b, reason: collision with root package name */
    static final int[] f806b = {1, 0, 0, 4, -2, -1, 3, -4};

    /* renamed from: c, reason: collision with root package name */
    private static final int[] f807c = {-1, -1, -1, -5, 1, 0, -4, 3};

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (I8.c.a(iArr, iArr2, iArr3) != 0 || ((iArr3[3] >>> 1) >= 2147483646 && I8.c.l(iArr3, f805a))) {
            c(iArr3);
        }
    }

    public static void b(int[] iArr, int[] iArr2) {
        if (I8.m.r(4, iArr, iArr2) != 0 || ((iArr2[3] >>> 1) >= 2147483646 && I8.c.l(iArr2, f805a))) {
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
            long j12 = (j11 >> 32) + (iArr[2] & 4294967295L);
            iArr[2] = (int) j12;
            j10 = j12 >> 32;
        }
        iArr[3] = (int) (j10 + (4294967295L & iArr[3]) + 2);
    }

    public static int[] d(java.math.BigInteger bigInteger) {
        int[] i9 = I8.c.i(bigInteger);
        if ((i9[3] >>> 1) >= 2147483646) {
            int[] iArr = f805a;
            if (I8.c.l(i9, iArr)) {
                I8.c.u(iArr, i9);
            }
        }
        return i9;
    }

    public static void e(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] e9 = I8.c.e();
        I8.c.q(iArr, iArr2, e9);
        h(e9, iArr3);
    }

    public static void f(int[] iArr, int[] iArr2, int[] iArr3) {
        if (I8.c.r(iArr, iArr2, iArr3) != 0 || ((iArr3[7] >>> 1) >= 2147483646 && I8.g.q(iArr3, f806b))) {
            int[] iArr4 = f807c;
            I8.m.e(iArr4.length, iArr4, iArr3);
        }
    }

    public static void g(int[] iArr, int[] iArr2) {
        if (I8.c.o(iArr)) {
            I8.c.x(iArr2);
        } else {
            I8.c.t(f805a, iArr, iArr2);
        }
    }

    public static void h(int[] iArr, int[] iArr2) {
        long j9 = iArr[7] & 4294967295L;
        long j10 = (iArr[6] & 4294967295L) + (j9 << 1);
        long j11 = (iArr[2] & 4294967295L) + j10;
        long j12 = (iArr[5] & 4294967295L) + (j10 << 1);
        long j13 = (iArr[4] & 4294967295L) + (j12 << 1);
        long j14 = (iArr[0] & 4294967295L) + j13;
        iArr2[0] = (int) j14;
        long j15 = (iArr[1] & 4294967295L) + j12 + (j14 >>> 32);
        iArr2[1] = (int) j15;
        long j16 = j11 + (j15 >>> 32);
        iArr2[2] = (int) j16;
        long j17 = (iArr[3] & 4294967295L) + j9 + (j13 << 1) + (j16 >>> 32);
        iArr2[3] = (int) j17;
        i((int) (j17 >>> 32), iArr2);
    }

    public static void i(int i9, int[] iArr) {
        while (i9 != 0) {
            long j9 = i9 & 4294967295L;
            long j10 = (iArr[0] & 4294967295L) + j9;
            iArr[0] = (int) j10;
            long j11 = j10 >> 32;
            if (j11 != 0) {
                long j12 = j11 + (iArr[1] & 4294967295L);
                iArr[1] = (int) j12;
                long j13 = (j12 >> 32) + (iArr[2] & 4294967295L);
                iArr[2] = (int) j13;
                j11 = j13 >> 32;
            }
            long j14 = j11 + (4294967295L & iArr[3]) + (j9 << 1);
            iArr[3] = (int) j14;
            i9 = (int) (j14 >> 32);
        }
    }

    public static void j(int[] iArr, int[] iArr2) {
        int[] e9 = I8.c.e();
        I8.c.s(iArr, e9);
        h(e9, iArr2);
    }

    public static void k(int[] iArr, int i9, int[] iArr2) {
        int[] e9 = I8.c.e();
        I8.c.s(iArr, e9);
        h(e9, iArr2);
        while (true) {
            i9--;
            if (i9 <= 0) {
                return;
            }
            I8.c.s(iArr2, e9);
            h(e9, iArr2);
        }
    }

    private static void l(int[] iArr) {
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
        iArr[3] = (int) (j10 + ((4294967295L & iArr[3]) - 2));
    }

    public static void m(int[] iArr, int[] iArr2, int[] iArr3) {
        if (I8.c.t(iArr, iArr2, iArr3) != 0) {
            l(iArr3);
        }
    }

    public static void n(int[] iArr, int[] iArr2) {
        if (I8.m.D(4, iArr, 0, iArr2) != 0 || ((iArr2[3] >>> 1) >= 2147483646 && I8.c.l(iArr2, f805a))) {
            c(iArr2);
        }
    }
}
