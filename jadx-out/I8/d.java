package I8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class d {
    public static int a(int[] iArr, int[] iArr2, int[] iArr3) {
        long j9 = (iArr[0] & 4294967295L) + (iArr2[0] & 4294967295L);
        iArr3[0] = (int) j9;
        long j10 = (j9 >>> 32) + (iArr[1] & 4294967295L) + (iArr2[1] & 4294967295L);
        iArr3[1] = (int) j10;
        long j11 = (j10 >>> 32) + (iArr[2] & 4294967295L) + (iArr2[2] & 4294967295L);
        iArr3[2] = (int) j11;
        long j12 = (j11 >>> 32) + (iArr[3] & 4294967295L) + (iArr2[3] & 4294967295L);
        iArr3[3] = (int) j12;
        long j13 = (j12 >>> 32) + (iArr[4] & 4294967295L) + (iArr2[4] & 4294967295L);
        iArr3[4] = (int) j13;
        return (int) (j13 >>> 32);
    }

    public static int b(int[] iArr, int[] iArr2, int[] iArr3) {
        long j9 = (iArr[0] & 4294967295L) + (iArr2[0] & 4294967295L) + (iArr3[0] & 4294967295L);
        iArr3[0] = (int) j9;
        long j10 = (j9 >>> 32) + (iArr[1] & 4294967295L) + (iArr2[1] & 4294967295L) + (iArr3[1] & 4294967295L);
        iArr3[1] = (int) j10;
        long j11 = (j10 >>> 32) + (iArr[2] & 4294967295L) + (iArr2[2] & 4294967295L) + (iArr3[2] & 4294967295L);
        iArr3[2] = (int) j11;
        long j12 = (j11 >>> 32) + (iArr[3] & 4294967295L) + (iArr2[3] & 4294967295L) + (iArr3[3] & 4294967295L);
        iArr3[3] = (int) j12;
        long j13 = (j12 >>> 32) + (iArr[4] & 4294967295L) + (iArr2[4] & 4294967295L) + (iArr3[4] & 4294967295L);
        iArr3[4] = (int) j13;
        return (int) (j13 >>> 32);
    }

    public static int[] c() {
        return new int[5];
    }

    public static int[] d() {
        return new int[10];
    }

    public static boolean e(int[] iArr, int[] iArr2) {
        for (int i9 = 4; i9 >= 0; i9--) {
            if (iArr[i9] != iArr2[i9]) {
                return false;
            }
        }
        return true;
    }

    public static int[] f(java.math.BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 160) {
            throw new java.lang.IllegalArgumentException();
        }
        int[] c9 = c();
        int i9 = 0;
        while (bigInteger.signum() != 0) {
            c9[i9] = bigInteger.intValue();
            bigInteger = bigInteger.shiftRight(32);
            i9++;
        }
        return c9;
    }

    public static int g(int[] iArr, int i9) {
        int i10;
        if (i9 == 0) {
            i10 = iArr[0];
        } else {
            int i11 = i9 >> 5;
            if (i11 < 0 || i11 >= 5) {
                return 0;
            }
            i10 = iArr[i11] >>> (i9 & 31);
        }
        return i10 & 1;
    }

    public static boolean h(int[] iArr, int[] iArr2) {
        for (int i9 = 4; i9 >= 0; i9--) {
            int i10 = iArr[i9] ^ Integer.MIN_VALUE;
            int i11 = Integer.MIN_VALUE ^ iArr2[i9];
            if (i10 < i11) {
                return false;
            }
            if (i10 > i11) {
                return true;
            }
        }
        return true;
    }

    public static boolean i(int[] iArr) {
        if (iArr[0] != 1) {
            return false;
        }
        for (int i9 = 1; i9 < 5; i9++) {
            if (iArr[i9] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean j(int[] iArr) {
        for (int i9 = 0; i9 < 5; i9++) {
            if (iArr[i9] != 0) {
                return false;
            }
        }
        return true;
    }

    public static void k(int[] iArr, int[] iArr2, int[] iArr3) {
        long j9 = iArr2[0] & 4294967295L;
        long j10 = iArr2[1] & 4294967295L;
        long j11 = iArr2[2] & 4294967295L;
        long j12 = iArr2[3] & 4294967295L;
        long j13 = iArr2[4] & 4294967295L;
        long j14 = iArr[0] & 4294967295L;
        long j15 = j14 * j9;
        iArr3[0] = (int) j15;
        char c9 = ' ';
        long j16 = (j15 >>> 32) + (j14 * j10);
        iArr3[1] = (int) j16;
        long j17 = (j16 >>> 32) + (j14 * j11);
        iArr3[2] = (int) j17;
        long j18 = (j17 >>> 32) + (j14 * j12);
        iArr3[3] = (int) j18;
        long j19 = (j18 >>> 32) + (j14 * j13);
        iArr3[4] = (int) j19;
        int i9 = 5;
        iArr3[5] = (int) (j19 >>> 32);
        int i10 = 1;
        while (i10 < i9) {
            long j20 = iArr[i10] & 4294967295L;
            long j21 = (j20 * j9) + (iArr3[i10] & 4294967295L);
            iArr3[i10] = (int) j21;
            int i11 = i10 + 1;
            long j22 = (j21 >>> c9) + (j20 * j10) + (iArr3[i11] & 4294967295L);
            iArr3[i11] = (int) j22;
            long j23 = j13;
            long j24 = (j22 >>> 32) + (j20 * j11) + (iArr3[r8] & 4294967295L);
            iArr3[i10 + 2] = (int) j24;
            long j25 = (j24 >>> 32) + (j20 * j12) + (iArr3[r6] & 4294967295L);
            iArr3[i10 + 3] = (int) j25;
            long j26 = (j25 >>> 32) + (j20 * j23) + (iArr3[r2] & 4294967295L);
            iArr3[i10 + 4] = (int) j26;
            iArr3[i10 + 5] = (int) (j26 >>> 32);
            i10 = i11;
            j13 = j23;
            i9 = 5;
            c9 = ' ';
        }
    }

    public static long l(int i9, int[] iArr, int i10, int[] iArr2, int i11, int[] iArr3, int i12) {
        long j9 = i9 & 4294967295L;
        long j10 = iArr[i10] & 4294967295L;
        long j11 = (j9 * j10) + (iArr2[i11] & 4294967295L);
        iArr3[i12] = (int) j11;
        long j12 = iArr[i10 + 1] & 4294967295L;
        long j13 = (j11 >>> 32) + (j9 * j12) + j10 + (iArr2[i11 + 1] & 4294967295L);
        iArr3[i12 + 1] = (int) j13;
        long j14 = j13 >>> 32;
        long j15 = iArr[i10 + 2] & 4294967295L;
        long j16 = j14 + (j9 * j15) + j12 + (iArr2[i11 + 2] & 4294967295L);
        iArr3[i12 + 2] = (int) j16;
        long j17 = iArr[i10 + 3] & 4294967295L;
        long j18 = (j16 >>> 32) + (j9 * j17) + j15 + (iArr2[i11 + 3] & 4294967295L);
        iArr3[i12 + 3] = (int) j18;
        long j19 = iArr[i10 + 4] & 4294967295L;
        long j20 = (j18 >>> 32) + (j9 * j19) + j17 + (4294967295L & iArr2[i11 + 4]);
        iArr3[i12 + 4] = (int) j20;
        return (j20 >>> 32) + j19;
    }

    public static int m(int i9, long j9, int[] iArr, int i10) {
        long j10 = i9 & 4294967295L;
        long j11 = j9 & 4294967295L;
        long j12 = (j10 * j11) + (iArr[i10] & 4294967295L);
        iArr[i10] = (int) j12;
        long j13 = j9 >>> 32;
        long j14 = (j10 * j13) + j11;
        long j15 = (j12 >>> 32) + j14 + (iArr[r4] & 4294967295L);
        iArr[i10 + 1] = (int) j15;
        long j16 = (j15 >>> 32) + j13 + (iArr[r4] & 4294967295L);
        iArr[i10 + 2] = (int) j16;
        long j17 = j16 >>> 32;
        long j18 = j17 + (4294967295L & iArr[r0]);
        iArr[i10 + 3] = (int) j18;
        if ((j18 >>> 32) == 0) {
            return 0;
        }
        return I8.m.t(5, iArr, i10, 4);
    }

    public static int n(int i9, int i10, int[] iArr, int i11) {
        long j9 = i9 & 4294967295L;
        long j10 = i10 & 4294967295L;
        long j11 = (j9 * j10) + (iArr[i11] & 4294967295L);
        iArr[i11] = (int) j11;
        long j12 = (j11 >>> 32) + j10 + (iArr[r5] & 4294967295L);
        iArr[i11 + 1] = (int) j12;
        long j13 = j12 >>> 32;
        long j14 = j13 + (4294967295L & iArr[r0]);
        iArr[i11 + 2] = (int) j14;
        if ((j14 >>> 32) == 0) {
            return 0;
        }
        return I8.m.t(5, iArr, i11, 3);
    }

    public static int o(int[] iArr, int[] iArr2, int[] iArr3) {
        int i9 = 0;
        long j9 = 4294967295L;
        long j10 = iArr2[0] & 4294967295L;
        long j11 = iArr2[1] & 4294967295L;
        long j12 = iArr2[2] & 4294967295L;
        long j13 = iArr2[3] & 4294967295L;
        long j14 = iArr2[4] & 4294967295L;
        long j15 = 0;
        while (i9 < 5) {
            long j16 = j9;
            long j17 = iArr[i9] & j16;
            int i10 = i9;
            long j18 = (j17 * j10) + (iArr3[i9] & j16);
            iArr3[i10] = (int) j18;
            int i11 = i10 + 1;
            long j19 = (j18 >>> 32) + (j17 * j11) + (iArr3[i11] & j16);
            iArr3[i11] = (int) j19;
            long j20 = (j19 >>> 32) + (j17 * j12) + (iArr3[r15] & j16);
            iArr3[i10 + 2] = (int) j20;
            long j21 = (j20 >>> 32) + (j17 * j13) + (iArr3[r2] & j16);
            iArr3[i10 + 3] = (int) j21;
            long j22 = (j21 >>> 32) + (j17 * j14) + (iArr3[r2] & j16);
            iArr3[i10 + 4] = (int) j22;
            long j23 = (j22 >>> 32) + j15 + (iArr3[r2] & j16);
            iArr3[i10 + 5] = (int) j23;
            j15 = j23 >>> 32;
            j9 = j16;
            j10 = j10;
            i9 = i11;
        }
        return (int) j15;
    }

    public static int p(int i9, int i10, int[] iArr, int i11) {
        long j9 = ((i10 & 4294967295L) * (i9 & 4294967295L)) + (iArr[i11] & 4294967295L);
        iArr[i11] = (int) j9;
        long j10 = (j9 >>> 32) + (4294967295L & iArr[r1]);
        iArr[i11 + 1] = (int) j10;
        if ((j10 >>> 32) == 0) {
            return 0;
        }
        return I8.m.t(5, iArr, i11, 2);
    }

    public static void q(int[] iArr, int[] iArr2) {
        long j9 = iArr[0] & 4294967295L;
        int i9 = 10;
        int i10 = 4;
        int i11 = 0;
        while (true) {
            int i12 = i10 - 1;
            long j10 = iArr[i10] & 4294967295L;
            long j11 = j10 * j10;
            iArr2[i9 - 1] = (i11 << 31) | ((int) (j11 >>> 33));
            i9 -= 2;
            iArr2[i9] = (int) (j11 >>> 1);
            i11 = (int) j11;
            if (i12 <= 0) {
                long j12 = j9 * j9;
                long j13 = (j12 >>> 33) | ((i11 << 31) & 4294967295L);
                iArr2[0] = (int) j12;
                long j14 = iArr[1] & 4294967295L;
                long j15 = j13 + (j14 * j9);
                int i13 = (int) j15;
                iArr2[1] = (i13 << 1) | (((int) (j12 >>> 32)) & 1);
                long j16 = (iArr2[2] & 4294967295L) + (j15 >>> 32);
                long j17 = iArr[2] & 4294967295L;
                long j18 = j16 + (j17 * j9);
                int i14 = (int) j18;
                iArr2[2] = (i14 << 1) | (i13 >>> 31);
                long j19 = (iArr2[3] & 4294967295L) + (j18 >>> 32) + (j17 * j14);
                long j20 = (iArr2[4] & 4294967295L) + (j19 >>> 32);
                long j21 = iArr[3] & 4294967295L;
                long j22 = (iArr2[5] & 4294967295L) + (j20 >>> 32);
                long j23 = (iArr2[6] & 4294967295L) + (j22 >>> 32);
                long j24 = (j19 & 4294967295L) + (j21 * j9);
                int i15 = (int) j24;
                iArr2[3] = (i15 << 1) | (i14 >>> 31);
                int i16 = i15 >>> 31;
                long j25 = (j20 & 4294967295L) + (j24 >>> 32) + (j21 * j14);
                long j26 = (j22 & 4294967295L) + (j25 >>> 32) + (j21 * j17);
                long j27 = j25 & 4294967295L;
                long j28 = j23 + (j26 >>> 32);
                long j29 = j26 & 4294967295L;
                long j30 = iArr[4] & 4294967295L;
                long j31 = (iArr2[7] & 4294967295L) + (j28 >>> 32);
                long j32 = (iArr2[8] & 4294967295L) + (j31 >>> 32);
                long j33 = j27 + (j9 * j30);
                int i17 = (int) j33;
                iArr2[4] = i16 | (i17 << 1);
                int i18 = i17 >>> 31;
                long j34 = j29 + (j33 >>> 32) + (j30 * j14);
                long j35 = (j28 & 4294967295L) + (j34 >>> 32) + (j30 * j17);
                long j36 = (j31 & 4294967295L) + (j35 >>> 32) + (j30 * j21);
                long j37 = j32 + (j36 >>> 32);
                int i19 = (int) j34;
                iArr2[5] = i18 | (i19 << 1);
                int i20 = i19 >>> 31;
                int i21 = (int) j35;
                iArr2[6] = i20 | (i21 << 1);
                int i22 = i21 >>> 31;
                int i23 = (int) j36;
                iArr2[7] = i22 | (i23 << 1);
                int i24 = i23 >>> 31;
                int i25 = (int) j37;
                iArr2[8] = i24 | (i25 << 1);
                iArr2[9] = (i25 >>> 31) | ((iArr2[9] + ((int) (j37 >>> 32))) << 1);
                return;
            }
            i10 = i12;
        }
    }

    public static int r(int[] iArr, int[] iArr2, int[] iArr3) {
        long j9 = (iArr[0] & 4294967295L) - (iArr2[0] & 4294967295L);
        iArr3[0] = (int) j9;
        long j10 = (j9 >> 32) + ((iArr[1] & 4294967295L) - (iArr2[1] & 4294967295L));
        iArr3[1] = (int) j10;
        long j11 = (j10 >> 32) + ((iArr[2] & 4294967295L) - (iArr2[2] & 4294967295L));
        iArr3[2] = (int) j11;
        long j12 = (j11 >> 32) + ((iArr[3] & 4294967295L) - (iArr2[3] & 4294967295L));
        iArr3[3] = (int) j12;
        long j13 = (j12 >> 32) + ((iArr[4] & 4294967295L) - (iArr2[4] & 4294967295L));
        iArr3[4] = (int) j13;
        return (int) (j13 >> 32);
    }

    public static int s(int[] iArr, int[] iArr2) {
        long j9 = (iArr2[0] & 4294967295L) - (iArr[0] & 4294967295L);
        iArr2[0] = (int) j9;
        long j10 = (j9 >> 32) + ((iArr2[1] & 4294967295L) - (iArr[1] & 4294967295L));
        iArr2[1] = (int) j10;
        long j11 = (j10 >> 32) + ((iArr2[2] & 4294967295L) - (iArr[2] & 4294967295L));
        iArr2[2] = (int) j11;
        long j12 = (j11 >> 32) + ((iArr2[3] & 4294967295L) - (iArr[3] & 4294967295L));
        iArr2[3] = (int) j12;
        long j13 = (j12 >> 32) + ((iArr2[4] & 4294967295L) - (4294967295L & iArr[4]));
        iArr2[4] = (int) j13;
        return (int) (j13 >> 32);
    }

    public static java.math.BigInteger t(int[] iArr) {
        byte[] bArr = new byte[20];
        for (int i9 = 0; i9 < 5; i9++) {
            int i10 = iArr[i9];
            if (i10 != 0) {
                J8.d.a(i10, bArr, (4 - i9) << 2);
            }
        }
        return new java.math.BigInteger(1, bArr);
    }

    public static void u(int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        iArr[3] = 0;
        iArr[4] = 0;
    }
}
