package F8;

/* renamed from: F8.h, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC0446h {

    /* renamed from: a, reason: collision with root package name */
    static final int[] f818a = {com.google.protobuf.Reader.READ_DONE, -1, -1, -1, -1};

    /* renamed from: b, reason: collision with root package name */
    static final int[] f819b = {1, 1073741825, 0, 0, 0, -2, -2, -1, -1, -1};

    /* renamed from: c, reason: collision with root package name */
    private static final int[] f820c = {-1, -1073741826, -1, -1, -1, 1, 1};

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (I8.d.a(iArr, iArr2, iArr3) != 0 || (iArr3[4] == -1 && I8.d.h(iArr3, f818a))) {
            I8.m.g(5, -2147483647, iArr3);
        }
    }

    public static void b(int[] iArr, int[] iArr2) {
        if (I8.m.r(5, iArr, iArr2) != 0 || (iArr2[4] == -1 && I8.d.h(iArr2, f818a))) {
            I8.m.g(5, -2147483647, iArr2);
        }
    }

    public static int[] c(java.math.BigInteger bigInteger) {
        int[] f9 = I8.d.f(bigInteger);
        if (f9[4] == -1) {
            int[] iArr = f818a;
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
        if (I8.d.o(iArr, iArr2, iArr3) != 0 || (iArr3[9] == -1 && I8.m.p(10, iArr3, f819b))) {
            int[] iArr4 = f820c;
            if (I8.m.e(iArr4.length, iArr4, iArr3) != 0) {
                I8.m.s(10, iArr3, iArr4.length);
            }
        }
    }

    public static void f(int[] iArr, int[] iArr2) {
        if (I8.d.j(iArr)) {
            I8.d.u(iArr2);
        } else {
            I8.d.r(f818a, iArr, iArr2);
        }
    }

    public static void g(int[] iArr, int[] iArr2) {
        long j9 = iArr[5] & 4294967295L;
        long j10 = iArr[6] & 4294967295L;
        long j11 = iArr[7] & 4294967295L;
        long j12 = iArr[8] & 4294967295L;
        long j13 = iArr[9] & 4294967295L;
        long j14 = (iArr[0] & 4294967295L) + j9 + (j9 << 31);
        iArr2[0] = (int) j14;
        long j15 = (j14 >>> 32) + (iArr[1] & 4294967295L) + j10 + (j10 << 31);
        iArr2[1] = (int) j15;
        long j16 = (j15 >>> 32) + (iArr[2] & 4294967295L) + j11 + (j11 << 31);
        iArr2[2] = (int) j16;
        long j17 = (j16 >>> 32) + (iArr[3] & 4294967295L) + j12 + (j12 << 31);
        iArr2[3] = (int) j17;
        long j18 = (j17 >>> 32) + (4294967295L & iArr[4]) + j13 + (j13 << 31);
        iArr2[4] = (int) j18;
        h((int) (j18 >>> 32), iArr2);
    }

    public static void h(int i9, int[] iArr) {
        if ((i9 == 0 || I8.d.p(-2147483647, i9, iArr, 0) == 0) && !(iArr[4] == -1 && I8.d.h(iArr, f818a))) {
            return;
        }
        I8.m.g(5, -2147483647, iArr);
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
            I8.m.N(5, -2147483647, iArr3);
        }
    }

    public static void l(int[] iArr, int[] iArr2) {
        if (I8.m.D(5, iArr, 0, iArr2) != 0 || (iArr2[4] == -1 && I8.d.h(iArr2, f818a))) {
            I8.m.g(5, -2147483647, iArr2);
        }
    }
}
