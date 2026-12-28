package F8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class V {
    public static void a(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr2[1] ^ jArr[1];
    }

    public static void b(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr2[3] ^ jArr[3];
    }

    public static void c(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr[0] ^ 1;
        jArr2[1] = jArr[1];
    }

    public static long[] d(java.math.BigInteger bigInteger) {
        long[] j9 = I8.c.j(bigInteger);
        l(j9, 0);
        return j9;
    }

    protected static void e(long[] jArr, long[] jArr2, long[] jArr3) {
        long j9 = jArr[0];
        long j10 = ((jArr[1] << 7) ^ (j9 >>> 57)) & 144115188075855871L;
        long j11 = j9 & 144115188075855871L;
        long j12 = jArr2[0];
        long j13 = ((jArr2[1] << 7) ^ (j12 >>> 57)) & 144115188075855871L;
        long j14 = j12 & 144115188075855871L;
        long[] jArr4 = new long[6];
        f(j11, j14, jArr4, 0);
        f(j10, j13, jArr4, 2);
        f(j11 ^ j10, j14 ^ j13, jArr4, 4);
        long j15 = jArr4[1] ^ jArr4[2];
        long j16 = jArr4[0];
        long j17 = jArr4[3];
        long j18 = (jArr4[4] ^ j16) ^ j15;
        long j19 = j15 ^ (jArr4[5] ^ j17);
        jArr3[0] = j16 ^ (j18 << 57);
        jArr3[1] = (j18 >>> 7) ^ (j19 << 50);
        jArr3[2] = (j19 >>> 14) ^ (j17 << 43);
        jArr3[3] = j17 >>> 21;
    }

    protected static void f(long j9, long j10, long[] jArr, int i9) {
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

    protected static void g(long[] jArr, long[] jArr2) {
        I8.a.c(jArr[0], jArr2, 0);
        I8.a.c(jArr[1], jArr2, 2);
    }

    public static void h(long[] jArr, long[] jArr2) {
        if (I8.c.p(jArr)) {
            throw new java.lang.IllegalStateException();
        }
        long[] d9 = I8.c.d();
        long[] d10 = I8.c.d();
        n(jArr, d9);
        i(d9, jArr, d9);
        n(d9, d9);
        i(d9, jArr, d9);
        p(d9, 3, d10);
        i(d10, d9, d10);
        n(d10, d10);
        i(d10, jArr, d10);
        p(d10, 7, d9);
        i(d9, d10, d9);
        p(d9, 14, d10);
        i(d10, d9, d10);
        p(d10, 28, d9);
        i(d9, d10, d9);
        p(d9, 56, d10);
        i(d10, d9, d10);
        n(d10, jArr2);
    }

    public static void i(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] f9 = I8.c.f();
        e(jArr, jArr2, f9);
        k(f9, jArr3);
    }

    public static void j(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] f9 = I8.c.f();
        e(jArr, jArr2, f9);
        b(jArr3, f9, jArr3);
    }

    public static void k(long[] jArr, long[] jArr2) {
        long j9 = jArr[0];
        long j10 = jArr[1];
        long j11 = jArr[2];
        long j12 = jArr[3];
        long j13 = j11 ^ ((j12 >>> 40) ^ (j12 >>> 49));
        long j14 = j9 ^ ((j13 << 15) ^ (j13 << 24));
        long j15 = (j10 ^ ((j12 << 15) ^ (j12 << 24))) ^ ((j13 >>> 40) ^ (j13 >>> 49));
        long j16 = j15 >>> 49;
        jArr2[0] = (j14 ^ j16) ^ (j16 << 9);
        jArr2[1] = 562949953421311L & j15;
    }

    public static void l(long[] jArr, int i9) {
        int i10 = i9 + 1;
        long j9 = jArr[i10];
        long j10 = j9 >>> 49;
        jArr[i9] = (j10 ^ (j10 << 9)) ^ jArr[i9];
        jArr[i10] = j9 & 562949953421311L;
    }

    public static void m(long[] jArr, long[] jArr2) {
        long e9 = I8.a.e(jArr[0]);
        long e10 = I8.a.e(jArr[1]);
        long j9 = (4294967295L & e9) | (e10 << 32);
        long j10 = (e9 >>> 32) | (e10 & (-4294967296L));
        jArr2[0] = ((j10 << 57) ^ j9) ^ (j10 << 5);
        jArr2[1] = (j10 >>> 59) ^ (j10 >>> 7);
    }

    public static void n(long[] jArr, long[] jArr2) {
        long[] f9 = I8.c.f();
        g(jArr, f9);
        k(f9, jArr2);
    }

    public static void o(long[] jArr, long[] jArr2) {
        long[] f9 = I8.c.f();
        g(jArr, f9);
        b(jArr2, f9, jArr2);
    }

    public static void p(long[] jArr, int i9, long[] jArr2) {
        long[] f9 = I8.c.f();
        g(jArr, f9);
        k(f9, jArr2);
        while (true) {
            i9--;
            if (i9 <= 0) {
                return;
            }
            g(jArr2, f9);
            k(f9, jArr2);
        }
    }
}
