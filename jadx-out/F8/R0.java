package F8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class R0 {

    /* renamed from: a, reason: collision with root package name */
    private static final long[] f791a = {3161836309350906777L, -7642453882179322845L, -3821226941089661423L, 7312758566309945096L, -556661012383879292L, 8945041530681231562L, -4750851271514160027L, 6847946401097695794L, 541669439031730457L};

    private static void a(long[] jArr, int i9, long[] jArr2, int i10, long[] jArr3, int i11) {
        for (int i12 = 0; i12 < 9; i12++) {
            jArr3[i11 + i12] = jArr[i9 + i12] ^ jArr2[i10 + i12];
        }
    }

    public static void b(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i9 = 0; i9 < 9; i9++) {
            jArr3[i9] = jArr[i9] ^ jArr2[i9];
        }
    }

    private static void c(long[] jArr, int i9, long[] jArr2, int i10, long[] jArr3, int i11) {
        for (int i12 = 0; i12 < 9; i12++) {
            int i13 = i11 + i12;
            jArr3[i13] = jArr3[i13] ^ (jArr[i9 + i12] ^ jArr2[i10 + i12]);
        }
    }

    public static void d(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i9 = 0; i9 < 9; i9++) {
            jArr3[i9] = jArr3[i9] ^ (jArr[i9] ^ jArr2[i9]);
        }
    }

    public static void e(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i9 = 0; i9 < 18; i9++) {
            jArr3[i9] = jArr[i9] ^ jArr2[i9];
        }
    }

    public static void f(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr[0] ^ 1;
        for (int i9 = 1; i9 < 9; i9++) {
            jArr2[i9] = jArr[i9];
        }
    }

    public static long[] g(java.math.BigInteger bigInteger) {
        long[] d9 = I8.l.d(bigInteger);
        q(d9, 0);
        return d9;
    }

    protected static void h(long[] jArr, long[] jArr2, long[] jArr3) {
        i(jArr, o(jArr2), jArr3);
    }

    protected static void i(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i9 = 56; i9 >= 0; i9 -= 8) {
            for (int i10 = 1; i10 < 9; i10 += 2) {
                int i11 = (int) (jArr[i10] >>> i9);
                c(jArr2, (i11 & 15) * 9, jArr2, (((i11 >>> 4) & 15) + 16) * 9, jArr3, i10 - 1);
            }
            I8.m.H(16, jArr3, 0, 8, 0L);
        }
        for (int i12 = 56; i12 >= 0; i12 -= 8) {
            int i13 = 0;
            while (i13 < 9) {
                int i14 = (int) (jArr[i13] >>> i12);
                int i15 = i13;
                c(jArr2, (i14 & 15) * 9, jArr2, (((i14 >>> 4) & 15) + 16) * 9, jArr3, i15);
                i13 = i15 + 2;
            }
            if (i12 > 0) {
                I8.m.H(18, jArr3, 0, 8, 0L);
            }
        }
    }

    protected static void j(long[] jArr, long[] jArr2) {
        for (int i9 = 0; i9 < 9; i9++) {
            I8.a.c(jArr[i9], jArr2, i9 << 1);
        }
    }

    public static void k(long[] jArr, long[] jArr2) {
        if (I8.l.f(jArr)) {
            throw new java.lang.IllegalStateException();
        }
        long[] a9 = I8.l.a();
        long[] a10 = I8.l.a();
        long[] a11 = I8.l.a();
        s(jArr, a11);
        s(a11, a9);
        s(a9, a10);
        l(a9, a10, a9);
        u(a9, 2, a10);
        l(a9, a10, a9);
        l(a9, a11, a9);
        u(a9, 5, a10);
        l(a9, a10, a9);
        u(a10, 5, a10);
        l(a9, a10, a9);
        u(a9, 15, a10);
        l(a9, a10, a11);
        u(a11, 30, a9);
        u(a9, 30, a10);
        l(a9, a10, a9);
        u(a9, 60, a10);
        l(a9, a10, a9);
        u(a10, 60, a10);
        l(a9, a10, a9);
        u(a9, 180, a10);
        l(a9, a10, a9);
        u(a10, 180, a10);
        l(a9, a10, a9);
        l(a9, a11, jArr2);
    }

    public static void l(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] b9 = I8.l.b();
        h(jArr, jArr2, b9);
        p(b9, jArr3);
    }

    public static void m(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] b9 = I8.l.b();
        h(jArr, jArr2, b9);
        e(jArr3, b9, jArr3);
    }

    public static void n(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] b9 = I8.l.b();
        i(jArr, jArr2, b9);
        p(b9, jArr3);
    }

    public static long[] o(long[] jArr) {
        long[] jArr2 = new long[288];
        java.lang.System.arraycopy(jArr, 0, jArr2, 9, 9);
        int i9 = 7;
        int i10 = 0;
        while (i9 > 0) {
            int i11 = i10 + 18;
            I8.m.E(9, jArr2, i11 >>> 1, 0L, jArr2, i11);
            q(jArr2, i11);
            long[] jArr3 = jArr2;
            a(jArr3, 9, jArr3, i11, jArr3, i10 + 27);
            jArr2 = jArr3;
            i9--;
            i10 = i11;
        }
        I8.m.I(144, jArr2, 0, 4, 0L, jArr2, 144);
        return jArr2;
    }

    public static void p(long[] jArr, long[] jArr2) {
        long j9 = jArr[9];
        long j10 = jArr[17];
        long j11 = (((j9 ^ (j10 >>> 59)) ^ (j10 >>> 57)) ^ (j10 >>> 54)) ^ (j10 >>> 49);
        long j12 = (j10 << 15) ^ (((jArr[8] ^ (j10 << 5)) ^ (j10 << 7)) ^ (j10 << 10));
        for (int i9 = 16; i9 >= 10; i9--) {
            long j13 = jArr[i9];
            jArr2[i9 - 8] = (((j12 ^ (j13 >>> 59)) ^ (j13 >>> 57)) ^ (j13 >>> 54)) ^ (j13 >>> 49);
            j12 = (((jArr[i9 - 9] ^ (j13 << 5)) ^ (j13 << 7)) ^ (j13 << 10)) ^ (j13 << 15);
        }
        jArr2[1] = (((j12 ^ (j11 >>> 59)) ^ (j11 >>> 57)) ^ (j11 >>> 54)) ^ (j11 >>> 49);
        long j14 = (j11 << 15) ^ (((jArr[0] ^ (j11 << 5)) ^ (j11 << 7)) ^ (j11 << 10));
        long j15 = jArr2[8];
        long j16 = j15 >>> 59;
        jArr2[0] = (((j14 ^ j16) ^ (j16 << 2)) ^ (j16 << 5)) ^ (j16 << 10);
        jArr2[8] = 576460752303423487L & j15;
    }

    public static void q(long[] jArr, int i9) {
        int i10 = i9 + 8;
        long j9 = jArr[i10];
        long j10 = j9 >>> 59;
        jArr[i9] = ((j10 << 10) ^ (((j10 << 2) ^ j10) ^ (j10 << 5))) ^ jArr[i9];
        jArr[i10] = j9 & 576460752303423487L;
    }

    public static void r(long[] jArr, long[] jArr2) {
        long[] a9 = I8.l.a();
        long[] a10 = I8.l.a();
        int i9 = 0;
        for (int i10 = 0; i10 < 4; i10++) {
            int i11 = i9 + 1;
            long e9 = I8.a.e(jArr[i9]);
            i9 += 2;
            long e10 = I8.a.e(jArr[i11]);
            a9[i10] = (4294967295L & e9) | (e10 << 32);
            a10[i10] = (e9 >>> 32) | ((-4294967296L) & e10);
        }
        long e11 = I8.a.e(jArr[i9]);
        a9[4] = 4294967295L & e11;
        a10[4] = e11 >>> 32;
        l(a10, f791a, jArr2);
        b(jArr2, a9, jArr2);
    }

    public static void s(long[] jArr, long[] jArr2) {
        long[] b9 = I8.l.b();
        j(jArr, b9);
        p(b9, jArr2);
    }

    public static void t(long[] jArr, long[] jArr2) {
        long[] b9 = I8.l.b();
        j(jArr, b9);
        e(jArr2, b9, jArr2);
    }

    public static void u(long[] jArr, int i9, long[] jArr2) {
        long[] b9 = I8.l.b();
        j(jArr, b9);
        p(b9, jArr2);
        while (true) {
            i9--;
            if (i9 <= 0) {
                return;
            }
            j(jArr2, b9);
            p(b9, jArr2);
        }
    }
}
