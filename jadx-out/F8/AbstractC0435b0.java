package F8;

/* renamed from: F8.b0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC0435b0 {

    /* renamed from: a, reason: collision with root package name */
    private static final long[] f808a = {2791191049453778211L, 2791191049453778402L, 6};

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
        jArr3[4] = jArr2[4] ^ jArr[4];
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
        jArr[0] = j9 ^ (j10 << 44);
        jArr[1] = (j10 >>> 20) ^ (j11 << 24);
        jArr[2] = ((j11 >>> 40) ^ (j12 << 4)) ^ (j13 << 48);
        jArr[3] = ((j12 >>> 60) ^ (j14 << 28)) ^ (j13 >>> 16);
        jArr[4] = j14 >>> 36;
        jArr[5] = 0;
    }

    protected static void f(long[] jArr, long[] jArr2, long[] jArr3) {
        long j9 = jArr[0];
        long j10 = jArr[1];
        long j11 = ((jArr[2] << 40) ^ (j10 >>> 24)) & 17592186044415L;
        long j12 = ((j10 << 20) ^ (j9 >>> 44)) & 17592186044415L;
        long j13 = j9 & 17592186044415L;
        long j14 = jArr2[0];
        long j15 = jArr2[1];
        long j16 = ((j15 >>> 24) ^ (jArr2[2] << 40)) & 17592186044415L;
        long j17 = ((j14 >>> 44) ^ (j15 << 20)) & 17592186044415L;
        long j18 = j14 & 17592186044415L;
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
        long j36 = (((j31 ^ j28) ^ (j35 << 4)) ^ (j35 << 1)) ^ (j34 >>> 44);
        long j37 = (j32 ^ j26) ^ (j36 >>> 44);
        long j38 = ((j34 & 17592186044415L) >>> 1) ^ ((j36 & 1) << 43);
        long j39 = j38 ^ (j38 << 1);
        long j40 = j39 ^ (j39 << 2);
        long j41 = j40 ^ (j40 << 4);
        long j42 = j41 ^ (j41 << 8);
        long j43 = j42 ^ (j42 << 16);
        long j44 = (j43 ^ (j43 << 32)) & 17592186044415L;
        long j45 = (((j36 & 17592186044415L) >>> 1) ^ ((j37 & 1) << 43)) ^ (j44 >>> 43);
        long j46 = j45 ^ (j45 << 1);
        long j47 = j46 ^ (j46 << 2);
        long j48 = j47 ^ (j47 << 4);
        long j49 = j48 ^ (j48 << 8);
        long j50 = j49 ^ (j49 << 16);
        long j51 = (j50 ^ (j50 << 32)) & 17592186044415L;
        long j52 = (j51 >>> 43) ^ (j37 >>> 1);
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
        int i10 = (int) j9;
        long j15 = (jArr2[(i10 >>> 6) & 7] << 6) ^ (jArr2[i10 & 7] ^ (jArr2[(i10 >>> 3) & 7] << 3));
        long j16 = 0;
        int i11 = 33;
        do {
            int i12 = (int) (j9 >>> i11);
            long j17 = (jArr2[(i12 >>> 9) & 7] << 9) ^ ((jArr2[i12 & 7] ^ (jArr2[(i12 >>> 3) & 7] << 3)) ^ (jArr2[(i12 >>> 6) & 7] << 6));
            j15 ^= j17 << i11;
            j16 ^= j17 >>> (-i11);
            i11 -= 12;
        } while (i11 > 0);
        jArr[i9] = 17592186044415L & j15;
        jArr[i9 + 1] = (j15 >>> 44) ^ (j16 << 20);
    }

    protected static void h(long[] jArr, long[] jArr2) {
        I8.a.c(jArr[0], jArr2, 0);
        I8.a.c(jArr[1], jArr2, 2);
        jArr2[4] = I8.a.d((int) jArr[2]) & 4294967295L;
    }

    public static void i(long[] jArr, long[] jArr2) {
        if (I8.e.t(jArr)) {
            throw new java.lang.IllegalStateException();
        }
        long[] f9 = I8.e.f();
        long[] f10 = I8.e.f();
        o(jArr, f9);
        j(f9, jArr, f9);
        q(f9, 2, f10);
        j(f10, f9, f10);
        q(f10, 4, f9);
        j(f9, f10, f9);
        q(f9, 8, f10);
        j(f10, f9, f10);
        q(f10, 16, f9);
        j(f9, f10, f9);
        q(f9, 32, f10);
        j(f10, f9, f10);
        o(f10, f10);
        j(f10, jArr, f10);
        q(f10, 65, f9);
        j(f9, f10, f9);
        o(f9, jArr2);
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
        long j14 = j12 ^ (j13 >>> 59);
        long j15 = j9 ^ ((j14 << 61) ^ (j14 << 63));
        long j16 = (j10 ^ ((j13 << 61) ^ (j13 << 63))) ^ ((((j14 >>> 3) ^ (j14 >>> 1)) ^ j14) ^ (j14 << 5));
        long j17 = (j11 ^ ((((j13 >>> 3) ^ (j13 >>> 1)) ^ j13) ^ (j13 << 5))) ^ (j14 >>> 59);
        long j18 = j17 >>> 3;
        jArr2[0] = (((j15 ^ j18) ^ (j18 << 2)) ^ (j18 << 3)) ^ (j18 << 8);
        jArr2[1] = (j17 >>> 59) ^ j16;
        jArr2[2] = 7 & j17;
    }

    public static void m(long[] jArr, int i9) {
        int i10 = i9 + 2;
        long j9 = jArr[i10];
        long j10 = j9 >>> 3;
        jArr[i9] = ((j10 << 8) ^ (((j10 << 2) ^ j10) ^ (j10 << 3))) ^ jArr[i9];
        int i11 = i9 + 1;
        jArr[i11] = jArr[i11] ^ (j9 >>> 59);
        jArr[i10] = j9 & 7;
    }

    public static void n(long[] jArr, long[] jArr2) {
        long[] f9 = I8.e.f();
        long e9 = I8.a.e(jArr[0]);
        long e10 = I8.a.e(jArr[1]);
        long j9 = (e9 & 4294967295L) | (e10 << 32);
        f9[0] = (e9 >>> 32) | (e10 & (-4294967296L));
        long e11 = I8.a.e(jArr[2]);
        f9[1] = e11 >>> 32;
        j(f9, f808a, jArr2);
        jArr2[0] = jArr2[0] ^ j9;
        jArr2[1] = jArr2[1] ^ (e11 & 4294967295L);
    }

    public static void o(long[] jArr, long[] jArr2) {
        long[] j9 = I8.m.j(5);
        h(jArr, j9);
        l(j9, jArr2);
    }

    public static void p(long[] jArr, long[] jArr2) {
        long[] j9 = I8.m.j(5);
        h(jArr, j9);
        b(jArr2, j9, jArr2);
    }

    public static void q(long[] jArr, int i9, long[] jArr2) {
        long[] j9 = I8.m.j(5);
        h(jArr, j9);
        l(j9, jArr2);
        while (true) {
            i9--;
            if (i9 <= 0) {
                return;
            }
            h(jArr2, j9);
            l(j9, jArr2);
        }
    }
}
