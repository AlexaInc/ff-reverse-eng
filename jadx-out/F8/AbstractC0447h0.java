package F8;

/* renamed from: F8.h0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC0447h0 {

    /* renamed from: a, reason: collision with root package name */
    private static final long[] f821a = {-5270498306774157648L, 5270498306774195053L, 19634136210L};

    public static void a(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr2[2] ^ jArr[2];
    }

    public static void b(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr[3] ^ jArr2[3];
        jArr3[4] = jArr[4] ^ jArr2[4];
        jArr3[5] = jArr2[5] ^ jArr[5];
    }

    public static void c(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr[0] ^ 1;
        jArr2[1] = jArr[1];
        jArr2[2] = jArr[2];
    }

    public static long[] d(java.math.BigInteger bigInteger) {
        long[] m9 = I8.e.m(bigInteger);
        m(m9, 0);
        return m9;
    }

    protected static void e(long[] jArr) {
        long j9 = jArr[0];
        long j10 = jArr[1];
        long j11 = jArr[2];
        long j12 = jArr[3];
        long j13 = jArr[4];
        long j14 = jArr[5];
        jArr[0] = j9 ^ (j10 << 55);
        jArr[1] = (j10 >>> 9) ^ (j11 << 46);
        jArr[2] = (j11 >>> 18) ^ (j12 << 37);
        jArr[3] = (j12 >>> 27) ^ (j13 << 28);
        jArr[4] = (j13 >>> 36) ^ (j14 << 19);
        jArr[5] = j14 >>> 45;
    }

    protected static void f(long[] jArr, long[] jArr2, long[] jArr3) {
        long j9 = jArr[0];
        long j10 = jArr[1];
        long j11 = (j10 >>> 46) ^ (jArr[2] << 18);
        long j12 = ((j10 << 9) ^ (j9 >>> 55)) & 36028797018963967L;
        long j13 = j9 & 36028797018963967L;
        long j14 = jArr2[0];
        long j15 = jArr2[1];
        long j16 = (j15 >>> 46) ^ (jArr2[2] << 18);
        long j17 = ((j14 >>> 55) ^ (j15 << 9)) & 36028797018963967L;
        long j18 = j14 & 36028797018963967L;
        long[] jArr4 = new long[10];
        g(j13, j18, jArr4, 0);
        g(j11, j16, jArr4, 2);
        long j19 = (j13 ^ j12) ^ j11;
        long j20 = (j18 ^ j17) ^ j16;
        g(j19, j20, jArr4, 4);
        long j21 = (j12 << 1) ^ (j11 << 2);
        long j22 = (j17 << 1) ^ (j16 << 2);
        g(j13 ^ j21, j18 ^ j22, jArr4, 6);
        g(j19 ^ j21, j20 ^ j22, jArr4, 8);
        long j23 = jArr4[6];
        long j24 = jArr4[8] ^ j23;
        long j25 = jArr4[7];
        long j26 = jArr4[9] ^ j25;
        long j27 = (j24 << 1) ^ j23;
        long j28 = (j24 ^ (j26 << 1)) ^ j25;
        long j29 = jArr4[0];
        long j30 = jArr4[1];
        long j31 = (j30 ^ j29) ^ jArr4[4];
        long j32 = j30 ^ jArr4[5];
        long j33 = jArr4[2];
        long j34 = ((j27 ^ j29) ^ (j33 << 4)) ^ (j33 << 1);
        long j35 = jArr4[3];
        long j36 = (((j31 ^ j28) ^ (j35 << 4)) ^ (j35 << 1)) ^ (j34 >>> 55);
        long j37 = (j32 ^ j26) ^ (j36 >>> 55);
        long j38 = ((j34 & 36028797018963967L) >>> 1) ^ ((j36 & 1) << 54);
        long j39 = j38 ^ (j38 << 1);
        long j40 = j39 ^ (j39 << 2);
        long j41 = j40 ^ (j40 << 4);
        long j42 = j41 ^ (j41 << 8);
        long j43 = j42 ^ (j42 << 16);
        long j44 = (j43 ^ (j43 << 32)) & 36028797018963967L;
        long j45 = (((j36 & 36028797018963967L) >>> 1) ^ ((j37 & 1) << 54)) ^ (j44 >>> 54);
        long j46 = j45 ^ (j45 << 1);
        long j47 = j46 ^ (j46 << 2);
        long j48 = j47 ^ (j47 << 4);
        long j49 = j48 ^ (j48 << 8);
        long j50 = j49 ^ (j49 << 16);
        long j51 = 36028797018963967L & (j50 ^ (j50 << 32));
        long j52 = (j37 >>> 1) ^ (j51 >>> 54);
        long j53 = j52 ^ (j52 << 1);
        long j54 = j53 ^ (j53 << 2);
        long j55 = j54 ^ (j54 << 4);
        long j56 = j55 ^ (j55 << 8);
        long j57 = j56 ^ (j56 << 16);
        long j58 = j57 ^ (j57 << 32);
        jArr3[0] = j29;
        jArr3[1] = (j31 ^ j44) ^ j33;
        jArr3[2] = (j44 ^ (j32 ^ j51)) ^ j35;
        jArr3[3] = j58 ^ j51;
        jArr3[4] = jArr4[2] ^ j58;
        jArr3[5] = jArr4[3];
        e(jArr3);
    }

    protected static void g(long j9, long j10, long[] jArr, int i9) {
        long j11 = j10 << 1;
        long j12 = j11 ^ j10;
        long j13 = j10 << 2;
        long j14 = j12 << 1;
        long[] jArr2 = {0, j10, j11, j12, j13, j13 ^ j10, j14, j14 ^ j10};
        long j15 = jArr2[((int) j9) & 3];
        long j16 = 0;
        int i10 = 47;
        do {
            int i11 = (int) (j9 >>> i10);
            long j17 = (jArr2[(i11 >>> 6) & 7] << 6) ^ (jArr2[i11 & 7] ^ (jArr2[(i11 >>> 3) & 7] << 3));
            j15 ^= j17 << i10;
            j16 ^= j17 >>> (-i10);
            i10 -= 9;
        } while (i10 > 0);
        jArr[i9] = 36028797018963967L & j15;
        jArr[i9 + 1] = (j15 >>> 55) ^ (j16 << 9);
    }

    protected static void h(long[] jArr, long[] jArr2) {
        I8.a.c(jArr[0], jArr2, 0);
        I8.a.c(jArr[1], jArr2, 2);
        jArr2[4] = I8.a.b((int) jArr[2]);
        jArr2[5] = I8.a.d((int) (r0 >>> 32)) & 4294967295L;
    }

    public static void i(long[] jArr, long[] jArr2) {
        if (I8.e.t(jArr)) {
            throw new java.lang.IllegalStateException();
        }
        long[] f9 = I8.e.f();
        long[] f10 = I8.e.f();
        o(jArr, f9);
        q(f9, 1, f10);
        j(f9, f10, f9);
        q(f10, 1, f10);
        j(f9, f10, f9);
        q(f9, 3, f10);
        j(f9, f10, f9);
        q(f10, 3, f10);
        j(f9, f10, f9);
        q(f9, 9, f10);
        j(f9, f10, f9);
        q(f10, 9, f10);
        j(f9, f10, f9);
        q(f9, 27, f10);
        j(f9, f10, f9);
        q(f10, 27, f10);
        j(f9, f10, f9);
        q(f9, 81, f10);
        j(f9, f10, jArr2);
    }

    public static void j(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] h9 = I8.e.h();
        f(jArr, jArr2, h9);
        l(h9, jArr3);
    }

    public static void k(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] h9 = I8.e.h();
        f(jArr, jArr2, h9);
        b(jArr3, h9, jArr3);
    }

    public static void l(long[] jArr, long[] jArr2) {
        long j9 = jArr[0];
        long j10 = jArr[1];
        long j11 = jArr[2];
        long j12 = jArr[3];
        long j13 = jArr[4];
        long j14 = jArr[5];
        long j15 = j12 ^ ((((j14 >>> 35) ^ (j14 >>> 32)) ^ (j14 >>> 29)) ^ (j14 >>> 28));
        long j16 = (j11 ^ ((((j14 << 29) ^ (j14 << 32)) ^ (j14 << 35)) ^ (j14 << 36))) ^ ((j13 >>> 28) ^ (((j13 >>> 35) ^ (j13 >>> 32)) ^ (j13 >>> 29)));
        long j17 = j9 ^ ((((j15 << 29) ^ (j15 << 32)) ^ (j15 << 35)) ^ (j15 << 36));
        long j18 = (j10 ^ ((((j13 << 29) ^ (j13 << 32)) ^ (j13 << 35)) ^ (j13 << 36))) ^ ((j15 >>> 28) ^ (((j15 >>> 35) ^ (j15 >>> 32)) ^ (j15 >>> 29)));
        long j19 = j16 >>> 35;
        jArr2[0] = (((j17 ^ j19) ^ (j19 << 3)) ^ (j19 << 6)) ^ (j19 << 7);
        jArr2[1] = j18;
        jArr2[2] = 34359738367L & j16;
    }

    public static void m(long[] jArr, int i9) {
        int i10 = i9 + 2;
        long j9 = jArr[i10];
        long j10 = j9 >>> 35;
        jArr[i9] = ((j10 << 7) ^ (((j10 << 3) ^ j10) ^ (j10 << 6))) ^ jArr[i9];
        jArr[i10] = j9 & 34359738367L;
    }

    public static void n(long[] jArr, long[] jArr2) {
        long[] f9 = I8.e.f();
        long e9 = I8.a.e(jArr[0]);
        long e10 = I8.a.e(jArr[1]);
        long j9 = (e9 & 4294967295L) | (e10 << 32);
        f9[0] = (e9 >>> 32) | (e10 & (-4294967296L));
        long e11 = I8.a.e(jArr[2]);
        f9[1] = e11 >>> 32;
        j(f9, f821a, jArr2);
        jArr2[0] = jArr2[0] ^ j9;
        jArr2[1] = jArr2[1] ^ (e11 & 4294967295L);
    }

    public static void o(long[] jArr, long[] jArr2) {
        long[] h9 = I8.e.h();
        h(jArr, h9);
        l(h9, jArr2);
    }

    public static void p(long[] jArr, long[] jArr2) {
        long[] h9 = I8.e.h();
        h(jArr, h9);
        b(jArr2, h9, jArr2);
    }

    public static void q(long[] jArr, int i9, long[] jArr2) {
        long[] h9 = I8.e.h();
        h(jArr, h9);
        l(h9, jArr2);
        while (true) {
            i9--;
            if (i9 <= 0) {
                return;
            }
            h(jArr2, h9);
            l(h9, jArr2);
        }
    }
}
