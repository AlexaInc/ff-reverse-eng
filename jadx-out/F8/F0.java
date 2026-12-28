package F8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class F0 {

    /* renamed from: a, reason: collision with root package name */
    private static final long[] f767a = {878416384462358536L, 3513665537849438403L, -9076969306111048948L, 585610922974906400L, 34087042};

    public static void a(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr[3] ^ jArr2[3];
        jArr3[4] = jArr2[4] ^ jArr[4];
    }

    public static void b(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr[3] ^ jArr2[3];
        jArr3[4] = jArr[4] ^ jArr2[4];
        jArr3[5] = jArr[5] ^ jArr2[5];
        jArr3[6] = jArr[6] ^ jArr2[6];
        jArr3[7] = jArr[7] ^ jArr2[7];
        jArr3[8] = jArr2[8] ^ jArr[8];
    }

    public static void c(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr[0] ^ 1;
        jArr2[1] = jArr[1];
        jArr2[2] = jArr[2];
        jArr2[3] = jArr[3];
        jArr2[4] = jArr[4];
    }

    public static long[] d(java.math.BigInteger bigInteger) {
        long[] d9 = I8.h.d(bigInteger);
        n(d9, 0);
        return d9;
    }

    protected static void e(long[] jArr) {
        long j9 = jArr[0];
        long j10 = jArr[1];
        long j11 = jArr[2];
        long j12 = jArr[3];
        long j13 = jArr[4];
        long j14 = jArr[5];
        long j15 = jArr[6];
        long j16 = jArr[7];
        long j17 = jArr[8];
        long j18 = jArr[9];
        jArr[0] = j9 ^ (j10 << 57);
        jArr[1] = (j10 >>> 7) ^ (j11 << 50);
        jArr[2] = (j11 >>> 14) ^ (j12 << 43);
        jArr[3] = (j12 >>> 21) ^ (j13 << 36);
        jArr[4] = (j13 >>> 28) ^ (j14 << 29);
        jArr[5] = (j14 >>> 35) ^ (j15 << 22);
        jArr[6] = (j15 >>> 42) ^ (j16 << 15);
        jArr[7] = (j16 >>> 49) ^ (j17 << 8);
        jArr[8] = (j17 >>> 56) ^ (j18 << 1);
        jArr[9] = j18 >>> 63;
    }

    protected static void f(long[] jArr, long[] jArr2) {
        long j9 = jArr[0];
        long j10 = jArr[1];
        long j11 = jArr[2];
        long j12 = jArr[3];
        long j13 = jArr[4];
        jArr2[0] = j9 & 144115188075855871L;
        jArr2[1] = ((j9 >>> 57) ^ (j10 << 7)) & 144115188075855871L;
        jArr2[2] = ((j10 >>> 50) ^ (j11 << 14)) & 144115188075855871L;
        jArr2[3] = ((j11 >>> 43) ^ (j12 << 21)) & 144115188075855871L;
        jArr2[4] = (j12 >>> 36) ^ (j13 << 28);
    }

    protected static void g(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[5];
        long[] jArr5 = new long[5];
        f(jArr, jArr4);
        f(jArr2, jArr5);
        long[] jArr6 = new long[26];
        h(jArr4[0], jArr5[0], jArr6, 0);
        h(jArr4[1], jArr5[1], jArr6, 2);
        h(jArr4[2], jArr5[2], jArr6, 4);
        h(jArr4[3], jArr5[3], jArr6, 6);
        h(jArr4[4], jArr5[4], jArr6, 8);
        long j9 = jArr4[0];
        long j10 = j9 ^ jArr4[1];
        long j11 = jArr5[0];
        long j12 = j11 ^ jArr5[1];
        long j13 = jArr4[2];
        long j14 = j9 ^ j13;
        long j15 = jArr5[2];
        long j16 = j11 ^ j15;
        long j17 = jArr4[4];
        long j18 = j13 ^ j17;
        long j19 = jArr5[4];
        long j20 = j15 ^ j19;
        long j21 = jArr4[3];
        long j22 = j21 ^ j17;
        long j23 = jArr5[3];
        long j24 = j23 ^ j19;
        h(j14 ^ j21, j16 ^ j23, jArr6, 18);
        h(j18 ^ jArr4[1], j20 ^ jArr5[1], jArr6, 20);
        long j25 = j10 ^ j22;
        long j26 = j12 ^ j24;
        long j27 = j25 ^ jArr4[2];
        long j28 = jArr5[2] ^ j26;
        h(j25, j26, jArr6, 22);
        h(j27, j28, jArr6, 24);
        h(j10, j12, jArr6, 10);
        h(j14, j16, jArr6, 12);
        h(j18, j20, jArr6, 14);
        h(j22, j24, jArr6, 16);
        jArr3[0] = jArr6[0];
        jArr3[9] = jArr6[9];
        long j29 = jArr6[0];
        long j30 = jArr6[1] ^ j29;
        long j31 = jArr6[2] ^ j30;
        long j32 = jArr6[10] ^ j31;
        jArr3[1] = j32;
        long j33 = jArr6[3] ^ jArr6[4];
        long j34 = j31 ^ (j33 ^ (jArr6[11] ^ jArr6[12]));
        jArr3[2] = j34;
        long j35 = j30 ^ j33;
        long j36 = jArr6[5] ^ jArr6[6];
        long j37 = jArr6[8];
        long j38 = (j35 ^ j36) ^ j37;
        long j39 = jArr6[13] ^ jArr6[14];
        long j40 = jArr6[18];
        long j41 = jArr6[22];
        long j42 = jArr6[24];
        jArr3[3] = (j38 ^ j39) ^ ((j40 ^ j41) ^ j42);
        long j43 = jArr6[7] ^ j37;
        long j44 = jArr6[9];
        long j45 = j43 ^ j44;
        long j46 = j45 ^ jArr6[17];
        jArr3[8] = j46;
        long j47 = (j45 ^ j36) ^ (jArr6[15] ^ jArr6[16]);
        jArr3[7] = j47;
        long j48 = j47 ^ j32;
        long j49 = jArr6[19] ^ jArr6[20];
        long j50 = jArr6[25];
        long j51 = jArr6[23];
        long j52 = j49 ^ (j50 ^ j42);
        jArr3[4] = (j52 ^ (j40 ^ j51)) ^ j48;
        long j53 = jArr6[21];
        jArr3[5] = ((j34 ^ j46) ^ j52) ^ (j53 ^ j41);
        jArr3[6] = (((((j38 ^ j29) ^ j44) ^ j39) ^ j53) ^ j51) ^ j50;
        e(jArr3);
    }

    protected static void h(long j9, long j10, long[] jArr, int i9) {
        long j11 = j10 << 1;
        long j12 = j11 ^ j10;
        long j13 = j10 << 2;
        long j14 = j12 << 1;
        long[] jArr2 = {0, j10, j11, j12, j13, j13 ^ j10, j14, j14 ^ j10};
        long j15 = jArr2[((int) j9) & 7];
        long j16 = 0;
        int i10 = 48;
        do {
            int i11 = (int) (j9 >>> i10);
            long j17 = (jArr2[(i11 >>> 6) & 7] << 6) ^ (jArr2[i11 & 7] ^ (jArr2[(i11 >>> 3) & 7] << 3));
            j15 ^= j17 << i10;
            j16 ^= j17 >>> (-i10);
            i10 -= 9;
        } while (i10 > 0);
        jArr[i9] = 144115188075855871L & j15;
        jArr[i9 + 1] = (((((j9 & 72198606942111744L) & ((j10 << 7) >> 63)) >>> 8) ^ j16) << 7) ^ (j15 >>> 57);
    }

    protected static void i(long[] jArr, long[] jArr2) {
        for (int i9 = 0; i9 < 4; i9++) {
            I8.a.c(jArr[i9], jArr2, i9 << 1);
        }
        jArr2[8] = I8.a.b((int) jArr[4]);
    }

    public static void j(long[] jArr, long[] jArr2) {
        if (I8.h.f(jArr)) {
            throw new java.lang.IllegalStateException();
        }
        long[] a9 = I8.h.a();
        long[] a10 = I8.h.a();
        p(jArr, a9);
        k(a9, jArr, a9);
        r(a9, 2, a10);
        k(a10, a9, a10);
        r(a10, 4, a9);
        k(a9, a10, a9);
        r(a9, 8, a10);
        k(a10, a9, a10);
        p(a10, a10);
        k(a10, jArr, a10);
        r(a10, 17, a9);
        k(a9, a10, a9);
        p(a9, a9);
        k(a9, jArr, a9);
        r(a9, 35, a10);
        k(a10, a9, a10);
        r(a10, 70, a9);
        k(a9, a10, a9);
        p(a9, a9);
        k(a9, jArr, a9);
        r(a9, com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor.MODULE_VERSION, a10);
        k(a10, a9, a10);
        p(a10, jArr2);
    }

    public static void k(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] b9 = I8.h.b();
        g(jArr, jArr2, b9);
        m(b9, jArr3);
    }

    public static void l(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] b9 = I8.h.b();
        g(jArr, jArr2, b9);
        b(jArr3, b9, jArr3);
    }

    public static void m(long[] jArr, long[] jArr2) {
        long j9 = jArr[0];
        long j10 = jArr[1];
        long j11 = jArr[2];
        long j12 = jArr[3];
        long j13 = jArr[4];
        long j14 = jArr[5];
        long j15 = jArr[6];
        long j16 = jArr[7];
        long j17 = jArr[8];
        long j18 = j13 ^ ((((j17 >>> 27) ^ (j17 >>> 22)) ^ (j17 >>> 20)) ^ (j17 >>> 15));
        long j19 = j9 ^ ((((j14 << 37) ^ (j14 << 42)) ^ (j14 << 44)) ^ (j14 << 49));
        long j20 = (j10 ^ ((((j15 << 37) ^ (j15 << 42)) ^ (j15 << 44)) ^ (j15 << 49))) ^ ((((j14 >>> 27) ^ (j14 >>> 22)) ^ (j14 >>> 20)) ^ (j14 >>> 15));
        long j21 = j18 >>> 27;
        jArr2[0] = (((j19 ^ j21) ^ (j21 << 5)) ^ (j21 << 7)) ^ (j21 << 12);
        jArr2[1] = j20;
        jArr2[2] = (j11 ^ ((((j16 << 37) ^ (j16 << 42)) ^ (j16 << 44)) ^ (j16 << 49))) ^ ((((j15 >>> 27) ^ (j15 >>> 22)) ^ (j15 >>> 20)) ^ (j15 >>> 15));
        jArr2[3] = (j12 ^ ((((j17 << 37) ^ (j17 << 42)) ^ (j17 << 44)) ^ (j17 << 49))) ^ ((((j16 >>> 27) ^ (j16 >>> 22)) ^ (j16 >>> 20)) ^ (j16 >>> 15));
        jArr2[4] = 134217727 & j18;
    }

    public static void n(long[] jArr, int i9) {
        int i10 = i9 + 4;
        long j9 = jArr[i10];
        long j10 = j9 >>> 27;
        jArr[i9] = ((j10 << 12) ^ (((j10 << 5) ^ j10) ^ (j10 << 7))) ^ jArr[i9];
        jArr[i10] = j9 & 134217727;
    }

    public static void o(long[] jArr, long[] jArr2) {
        long[] a9 = I8.h.a();
        long e9 = I8.a.e(jArr[0]);
        long e10 = I8.a.e(jArr[1]);
        long j9 = (e9 & 4294967295L) | (e10 << 32);
        a9[0] = (e9 >>> 32) | (e10 & (-4294967296L));
        long e11 = I8.a.e(jArr[2]);
        long e12 = I8.a.e(jArr[3]);
        long j10 = (e11 & 4294967295L) | (e12 << 32);
        a9[1] = (e11 >>> 32) | ((-4294967296L) & e12);
        long e13 = I8.a.e(jArr[4]);
        a9[2] = e13 >>> 32;
        k(a9, f767a, jArr2);
        jArr2[0] = jArr2[0] ^ j9;
        jArr2[1] = jArr2[1] ^ j10;
        jArr2[2] = jArr2[2] ^ (4294967295L & e13);
    }

    public static void p(long[] jArr, long[] jArr2) {
        long[] j9 = I8.m.j(9);
        i(jArr, j9);
        m(j9, jArr2);
    }

    public static void q(long[] jArr, long[] jArr2) {
        long[] j9 = I8.m.j(9);
        i(jArr, j9);
        b(jArr2, j9, jArr2);
    }

    public static void r(long[] jArr, int i9, long[] jArr2) {
        long[] j9 = I8.m.j(9);
        i(jArr, j9);
        m(j9, jArr2);
        while (true) {
            i9--;
            if (i9 <= 0) {
                return;
            }
            i(jArr2, j9);
            m(j9, jArr2);
        }
    }
}
