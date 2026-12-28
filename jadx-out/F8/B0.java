package F8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class B0 {
    public static void a(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr2[3] ^ jArr[3];
    }

    public static void b(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr[3] ^ jArr2[3];
        jArr3[4] = jArr[4] ^ jArr2[4];
        jArr3[5] = jArr[5] ^ jArr2[5];
        jArr3[6] = jArr[6] ^ jArr2[6];
        jArr3[7] = jArr2[7] ^ jArr[7];
    }

    public static void c(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr[0] ^ 1;
        jArr2[1] = jArr[1];
        jArr2[2] = jArr[2];
        jArr2[3] = jArr[3];
    }

    public static long[] d(java.math.BigInteger bigInteger) {
        long[] n9 = I8.g.n(bigInteger);
        n(n9, 0);
        return n9;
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
        jArr[0] = j9 ^ (j10 << 60);
        jArr[1] = (j10 >>> 4) ^ (j11 << 56);
        jArr[2] = (j11 >>> 8) ^ (j12 << 52);
        jArr[3] = (j12 >>> 12) ^ (j13 << 48);
        jArr[4] = (j13 >>> 16) ^ (j14 << 44);
        jArr[5] = (j14 >>> 20) ^ (j15 << 40);
        jArr[6] = (j15 >>> 24) ^ (j16 << 36);
        jArr[7] = j16 >>> 28;
    }

    protected static void f(long[] jArr, long[] jArr2) {
        long j9 = jArr[0];
        long j10 = jArr[1];
        long j11 = jArr[2];
        long j12 = jArr[3];
        jArr2[0] = j9 & 1152921504606846975L;
        jArr2[1] = ((j9 >>> 60) ^ (j10 << 4)) & 1152921504606846975L;
        jArr2[2] = ((j10 >>> 56) ^ (j11 << 8)) & 1152921504606846975L;
        jArr2[3] = (j11 >>> 52) ^ (j12 << 12);
    }

    protected static void g(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[4];
        long[] jArr5 = new long[4];
        f(jArr, jArr4);
        f(jArr2, jArr5);
        h(jArr4[0], jArr5[0], jArr3, 0);
        h(jArr4[1], jArr5[1], jArr3, 1);
        h(jArr4[2], jArr5[2], jArr3, 2);
        h(jArr4[3], jArr5[3], jArr3, 3);
        for (int i9 = 5; i9 > 0; i9--) {
            jArr3[i9] = jArr3[i9] ^ jArr3[i9 - 1];
        }
        h(jArr4[1] ^ jArr4[0], jArr5[1] ^ jArr5[0], jArr3, 1);
        h(jArr4[3] ^ jArr4[2], jArr5[3] ^ jArr5[2], jArr3, 3);
        for (int i10 = 7; i10 > 1; i10--) {
            jArr3[i10] = jArr3[i10] ^ jArr3[i10 - 2];
        }
        long j9 = jArr4[0] ^ jArr4[2];
        long j10 = jArr4[1] ^ jArr4[3];
        long j11 = jArr5[0] ^ jArr5[2];
        long j12 = jArr5[3] ^ jArr5[1];
        h(j9 ^ j10, j11 ^ j12, jArr3, 3);
        long[] jArr6 = new long[3];
        h(j9, j11, jArr6, 0);
        h(j10, j12, jArr6, 1);
        long j13 = jArr6[0];
        long j14 = jArr6[1];
        long j15 = jArr6[2];
        jArr3[2] = jArr3[2] ^ j13;
        jArr3[3] = (j13 ^ j14) ^ jArr3[3];
        jArr3[4] = jArr3[4] ^ (j14 ^ j15);
        jArr3[5] = jArr3[5] ^ j15;
        e(jArr3);
    }

    protected static void h(long j9, long j10, long[] jArr, int i9) {
        long j11 = j10 << 1;
        long j12 = j11 ^ j10;
        long j13 = j10 << 2;
        long j14 = j12 << 1;
        long[] jArr2 = {0, j10, j11, j12, j13, j13 ^ j10, j14, j14 ^ j10};
        int i10 = (int) j9;
        long j15 = (jArr2[(i10 >>> 3) & 7] << 3) ^ jArr2[i10 & 7];
        long j16 = 0;
        int i11 = 54;
        do {
            int i12 = (int) (j9 >>> i11);
            long j17 = (jArr2[(i12 >>> 3) & 7] << 3) ^ jArr2[i12 & 7];
            j15 ^= j17 << i11;
            j16 ^= j17 >>> (-i11);
            i11 -= 6;
        } while (i11 > 0);
        jArr[i9] = jArr[i9] ^ (1152921504606846975L & j15);
        int i13 = i9 + 1;
        jArr[i13] = ((((((j9 & 585610922974906400L) & ((j10 << 4) >> 63)) >>> 5) ^ j16) << 4) ^ (j15 >>> 60)) ^ jArr[i13];
    }

    protected static void i(long[] jArr, long[] jArr2) {
        I8.a.c(jArr[0], jArr2, 0);
        I8.a.c(jArr[1], jArr2, 2);
        I8.a.c(jArr[2], jArr2, 4);
        jArr2[6] = I8.a.b((int) jArr[3]);
        jArr2[7] = I8.a.a((int) (r0 >>> 32)) & 4294967295L;
    }

    public static void j(long[] jArr, long[] jArr2) {
        if (I8.g.u(jArr)) {
            throw new java.lang.IllegalStateException();
        }
        long[] g9 = I8.g.g();
        long[] g10 = I8.g.g();
        p(jArr, g9);
        k(g9, jArr, g9);
        p(g9, g9);
        k(g9, jArr, g9);
        r(g9, 3, g10);
        k(g10, g9, g10);
        p(g10, g10);
        k(g10, jArr, g10);
        r(g10, 7, g9);
        k(g9, g10, g9);
        r(g9, 14, g10);
        k(g10, g9, g10);
        p(g10, g10);
        k(g10, jArr, g10);
        r(g10, 29, g9);
        k(g9, g10, g9);
        p(g9, g9);
        k(g9, jArr, g9);
        r(g9, 59, g10);
        k(g10, g9, g10);
        p(g10, g10);
        k(g10, jArr, g10);
        r(g10, 119, g9);
        k(g9, g10, g9);
        p(g9, jArr2);
    }

    public static void k(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] i9 = I8.g.i();
        g(jArr, jArr2, i9);
        m(i9, jArr3);
    }

    public static void l(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] i9 = I8.g.i();
        g(jArr, jArr2, i9);
        b(jArr3, i9, jArr3);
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
        long j17 = j15 ^ (j16 >>> 17);
        long j18 = (j14 ^ (j16 << 47)) ^ (j17 >>> 17);
        long j19 = ((j13 ^ (j16 >>> 47)) ^ (j17 << 47)) ^ (j18 >>> 17);
        long j20 = j9 ^ (j19 << 17);
        long j21 = (j10 ^ (j18 << 17)) ^ (j19 >>> 47);
        long j22 = ((j11 ^ (j17 << 17)) ^ (j18 >>> 47)) ^ (j19 << 47);
        long j23 = (((j12 ^ (j16 << 17)) ^ (j17 >>> 47)) ^ (j18 << 47)) ^ (j19 >>> 17);
        long j24 = j23 >>> 47;
        jArr2[0] = j20 ^ j24;
        jArr2[1] = j21;
        jArr2[2] = (j24 << 30) ^ j22;
        jArr2[3] = 140737488355327L & j23;
    }

    public static void n(long[] jArr, int i9) {
        int i10 = i9 + 3;
        long j9 = jArr[i10];
        long j10 = j9 >>> 47;
        jArr[i9] = jArr[i9] ^ j10;
        int i11 = i9 + 2;
        jArr[i11] = (j10 << 30) ^ jArr[i11];
        jArr[i10] = j9 & 140737488355327L;
    }

    public static void o(long[] jArr, long[] jArr2) {
        long e9 = I8.a.e(jArr[0]);
        long e10 = I8.a.e(jArr[1]);
        long j9 = (e9 & 4294967295L) | (e10 << 32);
        long j10 = (e9 >>> 32) | (e10 & (-4294967296L));
        long e11 = I8.a.e(jArr[2]);
        long e12 = I8.a.e(jArr[3]);
        long j11 = (4294967295L & e11) | (e12 << 32);
        long j12 = (e12 & (-4294967296L)) | (e11 >>> 32);
        long j13 = j12 >>> 49;
        long j14 = (j10 >>> 49) | (j12 << 15);
        long j15 = j12 ^ (j10 << 15);
        long[] i9 = I8.g.i();
        int[] iArr = {39, 120};
        int i10 = 0;
        for (int i11 = 2; i10 < i11; i11 = 2) {
            int i12 = iArr[i10];
            int i13 = i12 >>> 6;
            int i14 = i12 & 63;
            i9[i13] = i9[i13] ^ (j10 << i14);
            int i15 = i13 + 1;
            int i16 = -i14;
            i9[i15] = i9[i15] ^ ((j15 << i14) | (j10 >>> i16));
            int i17 = i13 + 2;
            i9[i17] = i9[i17] ^ ((j14 << i14) | (j15 >>> i16));
            int i18 = i13 + 3;
            i9[i18] = i9[i18] ^ ((j13 << i14) | (j14 >>> i16));
            int i19 = i13 + 4;
            i9[i19] = i9[i19] ^ (j13 >>> i16);
            i10++;
        }
        m(i9, jArr2);
        jArr2[0] = jArr2[0] ^ j9;
        jArr2[1] = jArr2[1] ^ j11;
    }

    public static void p(long[] jArr, long[] jArr2) {
        long[] i9 = I8.g.i();
        i(jArr, i9);
        m(i9, jArr2);
    }

    public static void q(long[] jArr, long[] jArr2) {
        long[] i9 = I8.g.i();
        i(jArr, i9);
        b(jArr2, i9, jArr2);
    }

    public static void r(long[] jArr, int i9, long[] jArr2) {
        long[] i10 = I8.g.i();
        i(jArr, i10);
        m(i10, jArr2);
        while (true) {
            i9--;
            if (i9 <= 0) {
                return;
            }
            i(jArr2, i10);
            m(i10, jArr2);
        }
    }
}
