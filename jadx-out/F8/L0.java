package F8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class L0 {
    public static void a(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr[3] ^ jArr2[3];
        jArr3[4] = jArr[4] ^ jArr2[4];
        jArr3[5] = jArr[5] ^ jArr2[5];
        jArr3[6] = jArr2[6] ^ jArr[6];
    }

    public static void b(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i9 = 0; i9 < 13; i9++) {
            jArr3[i9] = jArr[i9] ^ jArr2[i9];
        }
    }

    public static void c(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr[0] ^ 1;
        jArr2[1] = jArr[1];
        jArr2[2] = jArr[2];
        jArr2[3] = jArr[3];
        jArr2[4] = jArr[4];
        jArr2[5] = jArr[5];
        jArr2[6] = jArr[6];
    }

    public static long[] d(java.math.BigInteger bigInteger) {
        long[] d9 = I8.j.d(bigInteger);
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
        long j19 = jArr[10];
        long j20 = jArr[11];
        long j21 = jArr[12];
        long j22 = jArr[13];
        jArr[0] = j9 ^ (j10 << 59);
        jArr[1] = (j10 >>> 5) ^ (j11 << 54);
        jArr[2] = (j11 >>> 10) ^ (j12 << 49);
        jArr[3] = (j12 >>> 15) ^ (j13 << 44);
        jArr[4] = (j13 >>> 20) ^ (j14 << 39);
        jArr[5] = (j14 >>> 25) ^ (j15 << 34);
        jArr[6] = (j15 >>> 30) ^ (j16 << 29);
        jArr[7] = (j16 >>> 35) ^ (j17 << 24);
        jArr[8] = (j17 >>> 40) ^ (j18 << 19);
        jArr[9] = (j18 >>> 45) ^ (j19 << 14);
        jArr[10] = (j19 >>> 50) ^ (j20 << 9);
        jArr[11] = ((j20 >>> 55) ^ (j21 << 4)) ^ (j22 << 63);
        jArr[12] = (j21 >>> 60) ^ (j22 >>> 1);
        jArr[13] = 0;
    }

    protected static void f(long[] jArr, long[] jArr2) {
        long j9 = jArr[0];
        long j10 = jArr[1];
        long j11 = jArr[2];
        long j12 = jArr[3];
        long j13 = jArr[4];
        long j14 = jArr[5];
        long j15 = jArr[6];
        jArr2[0] = j9 & 576460752303423487L;
        jArr2[1] = ((j9 >>> 59) ^ (j10 << 5)) & 576460752303423487L;
        jArr2[2] = ((j10 >>> 54) ^ (j11 << 10)) & 576460752303423487L;
        jArr2[3] = ((j11 >>> 49) ^ (j12 << 15)) & 576460752303423487L;
        jArr2[4] = ((j12 >>> 44) ^ (j13 << 20)) & 576460752303423487L;
        jArr2[5] = ((j13 >>> 39) ^ (j14 << 25)) & 576460752303423487L;
        jArr2[6] = (j14 >>> 34) ^ (j15 << 30);
    }

    protected static void g(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[7];
        long[] jArr5 = new long[7];
        f(jArr, jArr4);
        f(jArr2, jArr5);
        for (int i9 = 0; i9 < 7; i9++) {
            h(jArr4, jArr5[i9], jArr3, i9);
        }
        e(jArr3);
    }

    protected static void h(long[] jArr, long j9, long[] jArr2, int i9) {
        long j10 = j9 << 1;
        long j11 = j10 ^ j9;
        long j12 = j9 << 2;
        long j13 = j11 << 1;
        long[] jArr3 = {0, j9, j10, j11, j12, j12 ^ j9, j13, j13 ^ j9};
        for (int i10 = 0; i10 < 7; i10++) {
            long j14 = jArr[i10];
            int i11 = (int) j14;
            long j15 = jArr3[i11 & 7] ^ (jArr3[(i11 >>> 3) & 7] << 3);
            long j16 = 0;
            int i12 = 54;
            do {
                int i13 = (int) (j14 >>> i12);
                long j17 = (jArr3[(i13 >>> 3) & 7] << 3) ^ jArr3[i13 & 7];
                j15 ^= j17 << i12;
                j16 ^= j17 >>> (-i12);
                i12 -= 6;
            } while (i12 > 0);
            int i14 = i9 + i10;
            jArr2[i14] = jArr2[i14] ^ (576460752303423487L & j15);
            int i15 = i14 + 1;
            jArr2[i15] = jArr2[i15] ^ ((j15 >>> 59) ^ (j16 << 5));
        }
    }

    protected static void i(long[] jArr, long[] jArr2) {
        for (int i9 = 0; i9 < 6; i9++) {
            I8.a.c(jArr[i9], jArr2, i9 << 1);
        }
        jArr2[12] = I8.a.b((int) jArr[6]);
    }

    public static void j(long[] jArr, long[] jArr2) {
        if (I8.j.f(jArr)) {
            throw new java.lang.IllegalStateException();
        }
        long[] a9 = I8.j.a();
        long[] a10 = I8.j.a();
        long[] a11 = I8.j.a();
        p(jArr, a9);
        r(a9, 1, a10);
        k(a9, a10, a9);
        r(a10, 1, a10);
        k(a9, a10, a9);
        r(a9, 3, a10);
        k(a9, a10, a9);
        r(a9, 6, a10);
        k(a9, a10, a9);
        r(a9, 12, a10);
        k(a9, a10, a11);
        r(a11, 24, a9);
        r(a9, 24, a10);
        k(a9, a10, a9);
        r(a9, 48, a10);
        k(a9, a10, a9);
        r(a9, 96, a10);
        k(a9, a10, a9);
        r(a9, 192, a10);
        k(a9, a10, a9);
        k(a9, a11, jArr2);
    }

    public static void k(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] b9 = I8.j.b();
        g(jArr, jArr2, b9);
        m(b9, jArr3);
    }

    public static void l(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] b9 = I8.j.b();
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
        long j17 = jArr[12];
        long j18 = j14 ^ (j17 << 39);
        long j19 = j15 ^ ((j17 >>> 25) ^ (j17 << 62));
        long j20 = j16 ^ (j17 >>> 2);
        long j21 = jArr[11];
        long j22 = j13 ^ (j21 << 39);
        long j23 = j18 ^ ((j21 >>> 25) ^ (j21 << 62));
        long j24 = j19 ^ (j21 >>> 2);
        long j25 = jArr[10];
        long j26 = j12 ^ (j25 << 39);
        long j27 = j22 ^ ((j25 >>> 25) ^ (j25 << 62));
        long j28 = j23 ^ (j25 >>> 2);
        long j29 = jArr[9];
        long j30 = j11 ^ (j29 << 39);
        long j31 = j26 ^ ((j29 >>> 25) ^ (j29 << 62));
        long j32 = j27 ^ (j29 >>> 2);
        long j33 = jArr[8];
        long j34 = j9 ^ (j20 << 39);
        long j35 = (j10 ^ (j33 << 39)) ^ ((j20 >>> 25) ^ (j20 << 62));
        long j36 = (j30 ^ ((j33 >>> 25) ^ (j33 << 62))) ^ (j20 >>> 2);
        long j37 = j24 >>> 25;
        jArr2[0] = j34 ^ j37;
        jArr2[1] = (j37 << 23) ^ j35;
        jArr2[2] = j36;
        jArr2[3] = j31 ^ (j33 >>> 2);
        jArr2[4] = j32;
        jArr2[5] = j28;
        jArr2[6] = j24 & 33554431;
    }

    public static void n(long[] jArr, int i9) {
        int i10 = i9 + 6;
        long j9 = jArr[i10];
        long j10 = j9 >>> 25;
        jArr[i9] = jArr[i9] ^ j10;
        int i11 = i9 + 1;
        jArr[i11] = (j10 << 23) ^ jArr[i11];
        jArr[i10] = j9 & 33554431;
    }

    public static void o(long[] jArr, long[] jArr2) {
        long e9 = I8.a.e(jArr[0]);
        long e10 = I8.a.e(jArr[1]);
        long j9 = (e9 & 4294967295L) | (e10 << 32);
        long j10 = (e9 >>> 32) | (e10 & (-4294967296L));
        long e11 = I8.a.e(jArr[2]);
        long e12 = I8.a.e(jArr[3]);
        long j11 = (e11 & 4294967295L) | (e12 << 32);
        long j12 = (e11 >>> 32) | (e12 & (-4294967296L));
        long e13 = I8.a.e(jArr[4]);
        long e14 = I8.a.e(jArr[5]);
        long j13 = (e13 >>> 32) | (e14 & (-4294967296L));
        long e15 = I8.a.e(jArr[6]);
        long j14 = e15 >>> 32;
        jArr2[0] = j9 ^ (j10 << 44);
        jArr2[1] = (j11 ^ (j12 << 44)) ^ (j10 >>> 20);
        jArr2[2] = (((e13 & 4294967295L) | (e14 << 32)) ^ (j13 << 44)) ^ (j12 >>> 20);
        jArr2[3] = (((j14 << 44) ^ (e15 & 4294967295L)) ^ (j13 >>> 20)) ^ (j10 << 13);
        jArr2[4] = (j10 >>> 51) ^ ((e15 >>> 52) ^ (j12 << 13));
        jArr2[5] = (j13 << 13) ^ (j12 >>> 51);
        jArr2[6] = (j14 << 13) ^ (j13 >>> 51);
    }

    public static void p(long[] jArr, long[] jArr2) {
        long[] j9 = I8.m.j(13);
        i(jArr, j9);
        m(j9, jArr2);
    }

    public static void q(long[] jArr, long[] jArr2) {
        long[] j9 = I8.m.j(13);
        i(jArr, j9);
        b(jArr2, j9, jArr2);
    }

    public static void r(long[] jArr, int i9, long[] jArr2) {
        long[] j9 = I8.m.j(13);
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
