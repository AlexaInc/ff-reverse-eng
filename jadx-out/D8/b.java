package D8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    static final int[] f569a = {-19, -1, -1, -1, -1, -1, -1, com.google.protobuf.Reader.READ_DONE};

    /* renamed from: b, reason: collision with root package name */
    private static final int[] f570b = {361, 0, 0, 0, 0, 0, 0, 0, -19, -1, -1, -1, -1, -1, -1, 1073741823};

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        I8.g.a(iArr, iArr2, iArr3);
        if (I8.g.q(iArr3, f569a)) {
            m(iArr3);
        }
    }

    public static void b(int[] iArr, int[] iArr2) {
        I8.m.r(8, iArr, iArr2);
        if (I8.g.q(iArr2, f569a)) {
            m(iArr2);
        }
    }

    private static int c(int[] iArr) {
        long j9 = (iArr[0] & 4294967295L) - 19;
        iArr[0] = (int) j9;
        long j10 = j9 >> 32;
        if (j10 != 0) {
            j10 = I8.m.l(7, iArr, 1);
        }
        long j11 = j10 + (4294967295L & iArr[7]) + 2147483648L;
        iArr[7] = (int) j11;
        return (int) (j11 >> 32);
    }

    public static int[] d(java.math.BigInteger bigInteger) {
        int[] m9 = I8.g.m(bigInteger);
        while (true) {
            int[] iArr = f569a;
            if (!I8.g.q(m9, iArr)) {
                return m9;
            }
            I8.g.G(iArr, m9);
        }
    }

    public static void e(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] h9 = I8.g.h();
        I8.g.w(iArr, iArr2, h9);
        h(h9, iArr3);
    }

    public static void f(int[] iArr, int[] iArr2, int[] iArr3) {
        I8.g.A(iArr, iArr2, iArr3);
        if (I8.m.p(16, iArr3, f570b)) {
            l(iArr3);
        }
    }

    public static void g(int[] iArr, int[] iArr2) {
        if (I8.g.t(iArr)) {
            I8.g.J(iArr2);
        } else {
            I8.g.F(f569a, iArr, iArr2);
        }
    }

    public static void h(int[] iArr, int[] iArr2) {
        int i9 = iArr[7];
        I8.m.C(8, iArr, 8, i9, iArr2, 0);
        int B9 = I8.g.B(19, iArr, iArr2) << 1;
        int i10 = iArr2[7];
        iArr2[7] = (i10 & com.google.protobuf.Reader.READ_DONE) + I8.m.g(7, (B9 + ((i10 >>> 31) - (i9 >>> 31))) * 19, iArr2);
        if (I8.g.q(iArr2, f569a)) {
            m(iArr2);
        }
    }

    public static void i(int i9, int[] iArr) {
        int i10 = iArr[7];
        iArr[7] = (i10 & com.google.protobuf.Reader.READ_DONE) + I8.m.g(7, ((i9 << 1) | (i10 >>> 31)) * 19, iArr);
        if (I8.g.q(iArr, f569a)) {
            m(iArr);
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

    private static int l(int[] iArr) {
        int[] iArr2 = f570b;
        long j9 = (iArr[0] & 4294967295L) - (iArr2[0] & 4294967295L);
        iArr[0] = (int) j9;
        long j10 = j9 >> 32;
        if (j10 != 0) {
            j10 = I8.m.l(8, iArr, 1);
        }
        long j11 = j10 + (iArr[8] & 4294967295L) + 19;
        iArr[8] = (int) j11;
        long j12 = j11 >> 32;
        if (j12 != 0) {
            j12 = I8.m.s(15, iArr, 9);
        }
        long j13 = j12 + ((iArr[15] & 4294967295L) - (4294967295L & (iArr2[15] + 1)));
        iArr[15] = (int) j13;
        return (int) (j13 >> 32);
    }

    private static int m(int[] iArr) {
        long j9 = (iArr[0] & 4294967295L) + 19;
        iArr[0] = (int) j9;
        long j10 = j9 >> 32;
        if (j10 != 0) {
            j10 = I8.m.s(7, iArr, 1);
        }
        long j11 = j10 + ((4294967295L & iArr[7]) - 2147483648L);
        iArr[7] = (int) j11;
        return (int) (j11 >> 32);
    }

    public static void n(int[] iArr, int[] iArr2, int[] iArr3) {
        if (I8.g.F(iArr, iArr2, iArr3) != 0) {
            c(iArr3);
        }
    }

    public static void o(int[] iArr, int[] iArr2) {
        I8.m.D(8, iArr, 0, iArr2);
        if (I8.g.q(iArr2, f569a)) {
            m(iArr2);
        }
    }
}
