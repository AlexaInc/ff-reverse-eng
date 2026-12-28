package I8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class e {
    public static void A(int[] iArr, int i9, int[] iArr2, int i10) {
        long j9 = iArr[i9] & 4294967295L;
        int i11 = 0;
        int i12 = 12;
        int i13 = 5;
        while (true) {
            int i14 = i13 - 1;
            long j10 = iArr[i9 + i13] & 4294967295L;
            long j11 = j10 * j10;
            iArr2[i10 + (i12 - 1)] = (i11 << 31) | ((int) (j11 >>> 33));
            i12 -= 2;
            iArr2[i10 + i12] = (int) (j11 >>> 1);
            i11 = (int) j11;
            if (i14 <= 0) {
                long j12 = j9 * j9;
                long j13 = (j12 >>> 33) | ((i11 << 31) & 4294967295L);
                iArr2[i10] = (int) j12;
                int i15 = ((int) (j12 >>> 32)) & 1;
                long j14 = iArr[i9 + 1] & 4294967295L;
                long j15 = j13 + (j14 * j9);
                int i16 = (int) j15;
                iArr2[i10 + 1] = (i16 << 1) | i15;
                int i17 = i16 >>> 31;
                long j16 = (iArr2[r12] & 4294967295L) + (j15 >>> 32);
                long j17 = iArr[i9 + 2] & 4294967295L;
                long j18 = j16 + (j17 * j9);
                int i18 = (int) j18;
                iArr2[i10 + 2] = (i18 << 1) | i17;
                long j19 = (iArr2[r15] & 4294967295L) + (j18 >>> 32) + (j17 * j14);
                long j20 = (iArr2[r18] & 4294967295L) + (j19 >>> 32);
                long j21 = iArr[i9 + 3] & 4294967295L;
                long j22 = (iArr2[r14] & 4294967295L) + (j20 >>> 32);
                long j23 = (iArr2[r7] & 4294967295L) + (j22 >>> 32);
                long j24 = j22 & 4294967295L;
                long j25 = (j19 & 4294967295L) + (j21 * j9);
                int i19 = (int) j25;
                iArr2[i10 + 3] = (i19 << 1) | (i18 >>> 31);
                int i20 = i19 >>> 31;
                long j26 = (j20 & 4294967295L) + (j25 >>> 32) + (j21 * j14);
                long j27 = j24 + (j26 >>> 32) + (j21 * j17);
                long j28 = j23 + (j27 >>> 32);
                long j29 = iArr[i9 + 4] & 4294967295L;
                long j30 = (iArr2[r2] & 4294967295L) + (j28 >>> 32);
                long j31 = (iArr2[r15] & 4294967295L) + (j30 >>> 32);
                long j32 = j30 & 4294967295L;
                long j33 = (j26 & 4294967295L) + (j29 * j9);
                int i21 = (int) j33;
                iArr2[i10 + 4] = (i21 << 1) | i20;
                int i22 = i21 >>> 31;
                long j34 = (j27 & 4294967295L) + (j33 >>> 32) + (j29 * j14);
                long j35 = (j28 & 4294967295L) + (j34 >>> 32) + (j29 * j17);
                long j36 = j34 & 4294967295L;
                long j37 = j32 + (j35 >>> 32) + (j29 * j21);
                long j38 = j31 + (j37 >>> 32);
                long j39 = iArr[i9 + 5] & 4294967295L;
                long j40 = (iArr2[r18] & 4294967295L) + (j38 >>> 32);
                long j41 = (iArr2[r20] & 4294967295L) + (j40 >>> 32);
                long j42 = j40 & 4294967295L;
                long j43 = j36 + (j9 * j39);
                int i23 = (int) j43;
                iArr2[i10 + 5] = (i23 << 1) | i22;
                long j44 = (j35 & 4294967295L) + (j43 >>> 32) + (j14 * j39);
                long j45 = (j37 & 4294967295L) + (j44 >>> 32) + (j39 * j17);
                long j46 = (j38 & 4294967295L) + (j45 >>> 32) + (j39 * j21);
                long j47 = j42 + (j46 >>> 32) + (j39 * j29);
                long j48 = j41 + (j47 >>> 32);
                int i24 = (int) j44;
                iArr2[i10 + 6] = (i23 >>> 31) | (i24 << 1);
                int i25 = (int) j45;
                iArr2[i10 + 7] = (i25 << 1) | (i24 >>> 31);
                int i26 = i25 >>> 31;
                int i27 = (int) j46;
                iArr2[i10 + 8] = i26 | (i27 << 1);
                int i28 = i27 >>> 31;
                int i29 = (int) j47;
                iArr2[i10 + 9] = i28 | (i29 << 1);
                int i30 = i29 >>> 31;
                int i31 = (int) j48;
                iArr2[i10 + 10] = i30 | (i31 << 1);
                int i32 = i31 >>> 31;
                int i33 = i10 + 11;
                iArr2[i33] = i32 | ((iArr2[i33] + ((int) (j48 >>> 32))) << 1);
                return;
            }
            i13 = i14;
        }
    }

    public static void B(int[] iArr, int[] iArr2) {
        long j9 = iArr[0] & 4294967295L;
        int i9 = 12;
        int i10 = 5;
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
                long j32 = j27 + (j30 * j9);
                int i17 = (int) j32;
                iArr2[4] = (i17 << 1) | i16;
                int i18 = i17 >>> 31;
                long j33 = j29 + (j32 >>> 32) + (j30 * j14);
                long j34 = (j28 & 4294967295L) + (j33 >>> 32) + (j30 * j17);
                long j35 = j33 & 4294967295L;
                long j36 = (j31 & 4294967295L) + (j34 >>> 32) + (j30 * j21);
                long j37 = j34 & 4294967295L;
                long j38 = (iArr2[8] & 4294967295L) + (j31 >>> 32) + (j36 >>> 32);
                long j39 = j36 & 4294967295L;
                long j40 = iArr[5] & 4294967295L;
                long j41 = (iArr2[9] & 4294967295L) + (j38 >>> 32);
                long j42 = j38 & 4294967295L;
                long j43 = j35 + (j9 * j40);
                int i19 = (int) j43;
                iArr2[5] = (i19 << 1) | i18;
                long j44 = j37 + (j43 >>> 32) + (j14 * j40);
                long j45 = j39 + (j44 >>> 32) + (j17 * j40);
                long j46 = j42 + (j45 >>> 32) + (j40 * j21);
                long j47 = (j41 & 4294967295L) + (j46 >>> 32) + (j30 * j40);
                long j48 = (iArr2[10] & 4294967295L) + (j41 >>> 32) + (j47 >>> 32);
                int i20 = (int) j44;
                iArr2[6] = (i19 >>> 31) | (i20 << 1);
                int i21 = (int) j45;
                iArr2[7] = (i20 >>> 31) | (i21 << 1);
                int i22 = (int) j46;
                iArr2[8] = (i21 >>> 31) | (i22 << 1);
                int i23 = (int) j47;
                iArr2[9] = (i22 >>> 31) | (i23 << 1);
                int i24 = i23 >>> 31;
                int i25 = (int) j48;
                iArr2[10] = i24 | (i25 << 1);
                iArr2[11] = ((iArr2[11] + ((int) (j48 >>> 32))) << 1) | (i25 >>> 31);
                return;
            }
            i10 = i12;
        }
    }

    public static int C(int[] iArr, int i9, int[] iArr2, int i10, int[] iArr3, int i11) {
        long j9 = (iArr[i9] & 4294967295L) - (iArr2[i10] & 4294967295L);
        iArr3[i11] = (int) j9;
        long j10 = (j9 >> 32) + ((iArr[i9 + 1] & 4294967295L) - (iArr2[i10 + 1] & 4294967295L));
        iArr3[i11 + 1] = (int) j10;
        long j11 = (j10 >> 32) + ((iArr[i9 + 2] & 4294967295L) - (iArr2[i10 + 2] & 4294967295L));
        iArr3[i11 + 2] = (int) j11;
        long j12 = (j11 >> 32) + ((iArr[i9 + 3] & 4294967295L) - (iArr2[i10 + 3] & 4294967295L));
        iArr3[i11 + 3] = (int) j12;
        long j13 = (j12 >> 32) + ((iArr[i9 + 4] & 4294967295L) - (iArr2[i10 + 4] & 4294967295L));
        iArr3[i11 + 4] = (int) j13;
        long j14 = (j13 >> 32) + ((iArr[i9 + 5] & 4294967295L) - (iArr2[i10 + 5] & 4294967295L));
        iArr3[i11 + 5] = (int) j14;
        return (int) (j14 >> 32);
    }

    public static int D(int[] iArr, int[] iArr2, int[] iArr3) {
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
        long j14 = (j13 >> 32) + ((iArr[5] & 4294967295L) - (iArr2[5] & 4294967295L));
        iArr3[5] = (int) j14;
        return (int) (j14 >> 32);
    }

    public static int E(int[] iArr, int[] iArr2) {
        long j9 = (iArr2[0] & 4294967295L) - (iArr[0] & 4294967295L);
        iArr2[0] = (int) j9;
        long j10 = (j9 >> 32) + ((iArr2[1] & 4294967295L) - (iArr[1] & 4294967295L));
        iArr2[1] = (int) j10;
        long j11 = (j10 >> 32) + ((iArr2[2] & 4294967295L) - (iArr[2] & 4294967295L));
        iArr2[2] = (int) j11;
        long j12 = (j11 >> 32) + ((iArr2[3] & 4294967295L) - (iArr[3] & 4294967295L));
        iArr2[3] = (int) j12;
        long j13 = (j12 >> 32) + ((iArr2[4] & 4294967295L) - (iArr[4] & 4294967295L));
        iArr2[4] = (int) j13;
        long j14 = (j13 >> 32) + ((iArr2[5] & 4294967295L) - (4294967295L & iArr[5]));
        iArr2[5] = (int) j14;
        return (int) (j14 >> 32);
    }

    public static java.math.BigInteger F(int[] iArr) {
        byte[] bArr = new byte[24];
        for (int i9 = 0; i9 < 6; i9++) {
            int i10 = iArr[i9];
            if (i10 != 0) {
                J8.d.a(i10, bArr, (5 - i9) << 2);
            }
        }
        return new java.math.BigInteger(1, bArr);
    }

    public static java.math.BigInteger G(long[] jArr) {
        byte[] bArr = new byte[24];
        for (int i9 = 0; i9 < 3; i9++) {
            long j9 = jArr[i9];
            if (j9 != 0) {
                J8.d.b(j9, bArr, (2 - i9) << 3);
            }
        }
        return new java.math.BigInteger(1, bArr);
    }

    public static void H(int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        iArr[3] = 0;
        iArr[4] = 0;
        iArr[5] = 0;
    }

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
        long j14 = (j13 >>> 32) + (iArr[5] & 4294967295L) + (iArr2[5] & 4294967295L);
        iArr3[5] = (int) j14;
        return (int) (j14 >>> 32);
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
        long j14 = (j13 >>> 32) + (iArr[5] & 4294967295L) + (iArr2[5] & 4294967295L) + (iArr3[5] & 4294967295L);
        iArr3[5] = (int) j14;
        return (int) (j14 >>> 32);
    }

    public static int c(int[] iArr, int i9, int[] iArr2, int i10, int i11) {
        long j9 = (i11 & 4294967295L) + (iArr[i9] & 4294967295L) + (iArr2[i10] & 4294967295L);
        iArr2[i10] = (int) j9;
        long j10 = (j9 >>> 32) + (iArr[i9 + 1] & 4294967295L) + (iArr2[r6] & 4294967295L);
        iArr2[i10 + 1] = (int) j10;
        long j11 = (j10 >>> 32) + (iArr[i9 + 2] & 4294967295L) + (iArr2[r6] & 4294967295L);
        iArr2[i10 + 2] = (int) j11;
        long j12 = (j11 >>> 32) + (iArr[i9 + 3] & 4294967295L) + (iArr2[r6] & 4294967295L);
        iArr2[i10 + 3] = (int) j12;
        long j13 = (j12 >>> 32) + (iArr[i9 + 4] & 4294967295L) + (iArr2[r6] & 4294967295L);
        iArr2[i10 + 4] = (int) j13;
        long j14 = (j13 >>> 32) + (iArr[i9 + 5] & 4294967295L) + (4294967295L & iArr2[r12]);
        iArr2[i10 + 5] = (int) j14;
        return (int) (j14 >>> 32);
    }

    public static int d(int[] iArr, int i9, int[] iArr2, int i10) {
        long j9 = (iArr[i9] & 4294967295L) + (iArr2[i10] & 4294967295L);
        int i11 = (int) j9;
        iArr[i9] = i11;
        iArr2[i10] = i11;
        long j10 = (j9 >>> 32) + (iArr[r5] & 4294967295L) + (iArr2[r8] & 4294967295L);
        int i12 = (int) j10;
        iArr[i9 + 1] = i12;
        iArr2[i10 + 1] = i12;
        long j11 = (j10 >>> 32) + (iArr[r5] & 4294967295L) + (iArr2[r8] & 4294967295L);
        int i13 = (int) j11;
        iArr[i9 + 2] = i13;
        iArr2[i10 + 2] = i13;
        long j12 = (j11 >>> 32) + (iArr[r5] & 4294967295L) + (iArr2[r8] & 4294967295L);
        int i14 = (int) j12;
        iArr[i9 + 3] = i14;
        iArr2[i10 + 3] = i14;
        long j13 = (j12 >>> 32) + (iArr[r5] & 4294967295L) + (iArr2[r8] & 4294967295L);
        int i15 = (int) j13;
        iArr[i9 + 4] = i15;
        iArr2[i10 + 4] = i15;
        long j14 = (j13 >>> 32) + (iArr[r12] & 4294967295L) + (4294967295L & iArr2[r14]);
        int i16 = (int) j14;
        iArr[i9 + 5] = i16;
        iArr2[i10 + 5] = i16;
        return (int) (j14 >>> 32);
    }

    public static int[] e() {
        return new int[6];
    }

    public static long[] f() {
        return new long[3];
    }

    public static int[] g() {
        return new int[12];
    }

    public static long[] h() {
        return new long[6];
    }

    public static boolean i(int[] iArr, int i9, int[] iArr2, int i10, int[] iArr3, int i11) {
        boolean o9 = o(iArr, i9, iArr2, i10);
        if (o9) {
            C(iArr, i9, iArr2, i10, iArr3, i11);
            return o9;
        }
        C(iArr2, i10, iArr, i9, iArr3, i11);
        return o9;
    }

    public static boolean j(int[] iArr, int[] iArr2) {
        for (int i9 = 5; i9 >= 0; i9--) {
            if (iArr[i9] != iArr2[i9]) {
                return false;
            }
        }
        return true;
    }

    public static boolean k(long[] jArr, long[] jArr2) {
        for (int i9 = 2; i9 >= 0; i9--) {
            if (jArr[i9] != jArr2[i9]) {
                return false;
            }
        }
        return true;
    }

    public static int[] l(java.math.BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 192) {
            throw new java.lang.IllegalArgumentException();
        }
        int[] e9 = e();
        int i9 = 0;
        while (bigInteger.signum() != 0) {
            e9[i9] = bigInteger.intValue();
            bigInteger = bigInteger.shiftRight(32);
            i9++;
        }
        return e9;
    }

    public static long[] m(java.math.BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 192) {
            throw new java.lang.IllegalArgumentException();
        }
        long[] f9 = f();
        int i9 = 0;
        while (bigInteger.signum() != 0) {
            f9[i9] = bigInteger.longValue();
            bigInteger = bigInteger.shiftRight(64);
            i9++;
        }
        return f9;
    }

    public static int n(int[] iArr, int i9) {
        int i10;
        if (i9 == 0) {
            i10 = iArr[0];
        } else {
            int i11 = i9 >> 5;
            if (i11 < 0 || i11 >= 6) {
                return 0;
            }
            i10 = iArr[i11] >>> (i9 & 31);
        }
        return i10 & 1;
    }

    public static boolean o(int[] iArr, int i9, int[] iArr2, int i10) {
        for (int i11 = 5; i11 >= 0; i11--) {
            int i12 = iArr[i9 + i11] ^ Integer.MIN_VALUE;
            int i13 = Integer.MIN_VALUE ^ iArr2[i10 + i11];
            if (i12 < i13) {
                return false;
            }
            if (i12 > i13) {
                return true;
            }
        }
        return true;
    }

    public static boolean p(int[] iArr, int[] iArr2) {
        for (int i9 = 5; i9 >= 0; i9--) {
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

    public static boolean q(int[] iArr) {
        if (iArr[0] != 1) {
            return false;
        }
        for (int i9 = 1; i9 < 6; i9++) {
            if (iArr[i9] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean r(long[] jArr) {
        if (jArr[0] != 1) {
            return false;
        }
        for (int i9 = 1; i9 < 3; i9++) {
            if (jArr[i9] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean s(int[] iArr) {
        for (int i9 = 0; i9 < 6; i9++) {
            if (iArr[i9] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean t(long[] jArr) {
        for (int i9 = 0; i9 < 3; i9++) {
            if (jArr[i9] != 0) {
                return false;
            }
        }
        return true;
    }

    public static void u(int[] iArr, int i9, int[] iArr2, int i10, int[] iArr3, int i11) {
        long j9 = iArr2[i10] & 4294967295L;
        long j10 = iArr2[i10 + 1] & 4294967295L;
        long j11 = iArr2[i10 + 2] & 4294967295L;
        long j12 = iArr2[i10 + 3] & 4294967295L;
        long j13 = iArr2[i10 + 4] & 4294967295L;
        long j14 = iArr2[i10 + 5] & 4294967295L;
        long j15 = iArr[i9] & 4294967295L;
        long j16 = j15 * j9;
        iArr3[i11] = (int) j16;
        long j17 = (j16 >>> 32) + (j15 * j10);
        iArr3[i11 + 1] = (int) j17;
        long j18 = (j17 >>> 32) + (j15 * j11);
        iArr3[i11 + 2] = (int) j18;
        long j19 = (j18 >>> 32) + (j15 * j12);
        iArr3[i11 + 3] = (int) j19;
        long j20 = (j19 >>> 32) + (j15 * j13);
        iArr3[i11 + 4] = (int) j20;
        long j21 = (j20 >>> 32) + (j15 * j14);
        iArr3[i11 + 5] = (int) j21;
        iArr3[i11 + 6] = (int) (j21 >>> 32);
        int i12 = i11;
        int i13 = 1;
        while (i13 < 6) {
            int i14 = i12 + 1;
            long j22 = iArr[i9 + i13] & 4294967295L;
            int i15 = i12;
            long j23 = (j22 * j9) + (iArr3[i14] & 4294967295L);
            iArr3[i14] = (int) j23;
            long j24 = (j23 >>> 32) + (j22 * j10) + (iArr3[r3] & 4294967295L);
            iArr3[i15 + 2] = (int) j24;
            long j25 = (j24 >>> 32) + (j22 * j11) + (iArr3[r21] & 4294967295L);
            iArr3[i15 + 3] = (int) j25;
            long j26 = (j25 >>> 32) + (j22 * j12) + (iArr3[r21] & 4294967295L);
            iArr3[i15 + 4] = (int) j26;
            long j27 = (j26 >>> 32) + (j22 * j13) + (iArr3[r21] & 4294967295L);
            iArr3[i15 + 5] = (int) j27;
            long j28 = (j27 >>> 32) + (j22 * j14) + (iArr3[r2] & 4294967295L);
            iArr3[i15 + 6] = (int) j28;
            iArr3[i15 + 7] = (int) (j28 >>> 32);
            i13++;
            i12 = i14;
        }
    }

    public static void v(int[] iArr, int[] iArr2, int[] iArr3) {
        long j9 = iArr2[0] & 4294967295L;
        long j10 = iArr2[1] & 4294967295L;
        long j11 = iArr2[2] & 4294967295L;
        long j12 = iArr2[3] & 4294967295L;
        long j13 = iArr2[4] & 4294967295L;
        long j14 = iArr2[5] & 4294967295L;
        long j15 = iArr[0] & 4294967295L;
        long j16 = j15 * j9;
        iArr3[0] = (int) j16;
        long j17 = (j16 >>> 32) + (j15 * j10);
        iArr3[1] = (int) j17;
        long j18 = (j17 >>> 32) + (j15 * j11);
        iArr3[2] = (int) j18;
        long j19 = (j18 >>> 32) + (j15 * j12);
        iArr3[3] = (int) j19;
        long j20 = (j19 >>> 32) + (j15 * j13);
        iArr3[4] = (int) j20;
        long j21 = (j20 >>> 32) + (j15 * j14);
        iArr3[5] = (int) j21;
        iArr3[6] = (int) (j21 >>> 32);
        int i9 = 1;
        for (int i10 = 6; i9 < i10; i10 = 6) {
            long j22 = iArr[i9] & 4294967295L;
            long j23 = (j22 * j9) + (iArr3[i9] & 4294967295L);
            iArr3[i9] = (int) j23;
            int i11 = i9 + 1;
            long j24 = j13;
            long j25 = (j23 >>> 32) + (j22 * j10) + (iArr3[i11] & 4294967295L);
            iArr3[i11] = (int) j25;
            long j26 = (j25 >>> 32) + (j22 * j11) + (iArr3[r4] & 4294967295L);
            iArr3[i9 + 2] = (int) j26;
            long j27 = (j26 >>> 32) + (j22 * j12) + (iArr3[r4] & 4294967295L);
            iArr3[i9 + 3] = (int) j27;
            long j28 = (j27 >>> 32) + (j22 * j24) + (iArr3[r4] & 4294967295L);
            iArr3[i9 + 4] = (int) j28;
            long j29 = (j28 >>> 32) + (j22 * j14) + (iArr3[r4] & 4294967295L);
            iArr3[i9 + 5] = (int) j29;
            iArr3[i9 + 6] = (int) (j29 >>> 32);
            i9 = i11;
            j13 = j24;
        }
    }

    public static long w(int i9, int[] iArr, int i10, int[] iArr2, int i11, int[] iArr3, int i12) {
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
        long j20 = (j18 >>> 32) + (j9 * j19) + j17 + (iArr2[i11 + 4] & 4294967295L);
        iArr3[i12 + 4] = (int) j20;
        long j21 = iArr[i10 + 5] & 4294967295L;
        long j22 = (j20 >>> 32) + (j9 * j21) + j19 + (4294967295L & iArr2[i11 + 5]);
        iArr3[i12 + 5] = (int) j22;
        return (j22 >>> 32) + j21;
    }

    public static int x(int i9, long j9, int[] iArr, int i10) {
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
        return I8.m.t(6, iArr, i10, 4);
    }

    public static int y(int i9, int i10, int[] iArr, int i11) {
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
        return I8.m.t(6, iArr, i11, 3);
    }

    public static int z(int[] iArr, int[] iArr2, int[] iArr3) {
        int i9 = 0;
        long j9 = iArr2[0] & 4294967295L;
        long j10 = iArr2[1] & 4294967295L;
        long j11 = iArr2[2] & 4294967295L;
        long j12 = iArr2[3] & 4294967295L;
        long j13 = iArr2[4] & 4294967295L;
        long j14 = iArr2[5] & 4294967295L;
        long j15 = 0;
        while (i9 < 6) {
            long j16 = j9;
            int i10 = i9;
            long j17 = iArr[i9] & 4294967295L;
            long j18 = (iArr3[i10] & 4294967295L) + (j17 * j16);
            iArr3[i10] = (int) j18;
            int i11 = i10 + 1;
            long j19 = (j18 >>> 32) + (j17 * j10) + (iArr3[i11] & 4294967295L);
            iArr3[i11] = (int) j19;
            long j20 = (j19 >>> 32) + (j17 * j11) + (iArr3[r15] & 4294967295L);
            iArr3[i10 + 2] = (int) j20;
            long j21 = (j20 >>> 32) + (j17 * j12) + (iArr3[r2] & 4294967295L);
            iArr3[i10 + 3] = (int) j21;
            long j22 = (j21 >>> 32) + (j17 * j13) + (iArr3[r2] & 4294967295L);
            iArr3[i10 + 4] = (int) j22;
            long j23 = (j22 >>> 32) + (j17 * j14) + (iArr3[r2] & 4294967295L);
            iArr3[i10 + 5] = (int) j23;
            long j24 = (j23 >>> 32) + j15 + (iArr3[r2] & 4294967295L);
            iArr3[i10 + 6] = (int) j24;
            j15 = j24 >>> 32;
            i9 = i11;
            j9 = j16;
        }
        return (int) j15;
    }
}
