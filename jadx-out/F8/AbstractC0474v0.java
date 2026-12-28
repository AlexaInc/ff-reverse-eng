package F8;

/* renamed from: F8.v0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC0474v0 {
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
        jArr[0] = j9 ^ (j10 << 59);
        jArr[1] = (j10 >>> 5) ^ (j11 << 54);
        jArr[2] = (j11 >>> 10) ^ (j12 << 49);
        jArr[3] = (j12 >>> 15) ^ (j13 << 44);
        jArr[4] = (j13 >>> 20) ^ (j14 << 39);
        jArr[5] = (j14 >>> 25) ^ (j15 << 34);
        jArr[6] = (j15 >>> 30) ^ (j16 << 29);
        jArr[7] = j16 >>> 35;
    }

    protected static void f(long[] jArr, long[] jArr2) {
        long j9 = jArr[0];
        long j10 = jArr[1];
        long j11 = jArr[2];
        long j12 = jArr[3];
        jArr2[0] = j9 & 576460752303423487L;
        jArr2[1] = ((j9 >>> 59) ^ (j10 << 5)) & 576460752303423487L;
        jArr2[2] = ((j10 >>> 54) ^ (j11 << 10)) & 576460752303423487L;
        jArr2[3] = (j11 >>> 49) ^ (j12 << 15);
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
        jArr[i9] = jArr[i9] ^ (576460752303423487L & j15);
        int i13 = i9 + 1;
        jArr[i13] = jArr[i13] ^ ((j15 >>> 59) ^ (j16 << 5));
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
        r(g9, 58, g10);
        k(g10, g9, g10);
        r(g10, 116, g9);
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
        long j17 = j14 ^ (j16 >>> 31);
        long j18 = (j13 ^ ((j16 >>> 41) ^ (j16 << 33))) ^ (j15 >>> 31);
        long j19 = ((j12 ^ (j16 << 23)) ^ ((j15 >>> 41) ^ (j15 << 33))) ^ (j17 >>> 31);
        long j20 = j9 ^ (j18 << 23);
        long j21 = (j10 ^ (j17 << 23)) ^ ((j18 >>> 41) ^ (j18 << 33));
        long j22 = ((j11 ^ (j15 << 23)) ^ ((j17 >>> 41) ^ (j17 << 33))) ^ (j18 >>> 31);
        long j23 = j19 >>> 41;
        jArr2[0] = j20 ^ j23;
        jArr2[1] = (j23 << 10) ^ j21;
        jArr2[2] = j22;
        jArr2[3] = 2199023255551L & j19;
    }

    public static void n(long[] jArr, int i9) {
        int i10 = i9 + 3;
        long j9 = jArr[i10];
        long j10 = j9 >>> 41;
        jArr[i9] = jArr[i9] ^ j10;
        int i11 = i9 + 1;
        jArr[i11] = (j10 << 10) ^ jArr[i11];
        jArr[i10] = j9 & 2199023255551L;
    }

    public static void o(long[] jArr, long[] jArr2) {
        long e9 = I8.a.e(jArr[0]);
        long e10 = I8.a.e(jArr[1]);
        long j9 = (e9 & 4294967295L) | (e10 << 32);
        long j10 = (e9 >>> 32) | (e10 & (-4294967296L));
        long e11 = I8.a.e(jArr[2]);
        long e12 = I8.a.e(jArr[3]);
        long j11 = (4294967295L & e11) | (e12 << 32);
        long j12 = (e11 >>> 32) | ((-4294967296L) & e12);
        long j13 = j12 >>> 27;
        long j14 = j12 ^ ((j10 >>> 27) | (j12 << 37));
        long j15 = j10 ^ (j10 << 37);
        long[] i9 = I8.g.i();
        int[] iArr = {32, 117, 191};
        for (int i10 = 0; i10 < 3; i10++) {
            int i11 = iArr[i10];
            int i12 = i11 >>> 6;
            int i13 = i11 & 63;
            i9[i12] = i9[i12] ^ (j15 << i13);
            int i14 = i12 + 1;
            int i15 = -i13;
            i9[i14] = i9[i14] ^ ((j14 << i13) | (j15 >>> i15));
            int i16 = i12 + 2;
            i9[i16] = i9[i16] ^ ((j13 << i13) | (j14 >>> i15));
            int i17 = i12 + 3;
            i9[i17] = i9[i17] ^ (j13 >>> i15);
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
