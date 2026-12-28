package I8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class f {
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
        long j15 = (j14 >>> 32) + (iArr[6] & 4294967295L) + (iArr2[6] & 4294967295L);
        iArr3[6] = (int) j15;
        return (int) (j15 >>> 32);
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
        long j15 = (j14 >>> 32) + (iArr[6] & 4294967295L) + (iArr2[6] & 4294967295L) + (iArr3[6] & 4294967295L);
        iArr3[6] = (int) j15;
        return (int) (j15 >>> 32);
    }

    public static void c(int[] iArr, int[] iArr2) {
        iArr2[0] = iArr[0];
        iArr2[1] = iArr[1];
        iArr2[2] = iArr[2];
        iArr2[3] = iArr[3];
        iArr2[4] = iArr[4];
        iArr2[5] = iArr[5];
        iArr2[6] = iArr[6];
    }

    public static int[] d() {
        return new int[7];
    }

    public static int[] e() {
        return new int[14];
    }

    public static boolean f(int[] iArr, int[] iArr2) {
        for (int i9 = 6; i9 >= 0; i9--) {
            if (iArr[i9] != iArr2[i9]) {
                return false;
            }
        }
        return true;
    }

    public static int[] g(java.math.BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 224) {
            throw new java.lang.IllegalArgumentException();
        }
        int[] d9 = d();
        int i9 = 0;
        while (bigInteger.signum() != 0) {
            d9[i9] = bigInteger.intValue();
            bigInteger = bigInteger.shiftRight(32);
            i9++;
        }
        return d9;
    }

    public static int h(int[] iArr, int i9) {
        int i10;
        if (i9 == 0) {
            i10 = iArr[0];
        } else {
            int i11 = i9 >> 5;
            if (i11 < 0 || i11 >= 7) {
                return 0;
            }
            i10 = iArr[i11] >>> (i9 & 31);
        }
        return i10 & 1;
    }

    public static boolean i(int[] iArr, int[] iArr2) {
        for (int i9 = 6; i9 >= 0; i9--) {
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

    public static boolean j(int[] iArr) {
        if (iArr[0] != 1) {
            return false;
        }
        for (int i9 = 1; i9 < 7; i9++) {
            if (iArr[i9] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean k(int[] iArr) {
        for (int i9 = 0; i9 < 7; i9++) {
            if (iArr[i9] != 0) {
                return false;
            }
        }
        return true;
    }

    public static void l(int[] iArr, int[] iArr2, int[] iArr3) {
        long j9 = iArr2[0] & 4294967295L;
        long j10 = iArr2[1] & 4294967295L;
        long j11 = iArr2[2] & 4294967295L;
        long j12 = iArr2[3] & 4294967295L;
        long j13 = iArr2[4] & 4294967295L;
        long j14 = iArr2[5] & 4294967295L;
        long j15 = iArr2[6] & 4294967295L;
        long j16 = iArr[0] & 4294967295L;
        long j17 = j16 * j9;
        iArr3[0] = (int) j17;
        long j18 = (j17 >>> 32) + (j16 * j10);
        iArr3[1] = (int) j18;
        long j19 = (j18 >>> 32) + (j16 * j11);
        iArr3[2] = (int) j19;
        long j20 = (j19 >>> 32) + (j16 * j12);
        iArr3[3] = (int) j20;
        long j21 = (j20 >>> 32) + (j16 * j13);
        iArr3[4] = (int) j21;
        long j22 = (j21 >>> 32) + (j16 * j14);
        iArr3[5] = (int) j22;
        long j23 = (j22 >>> 32) + (j16 * j15);
        iArr3[6] = (int) j23;
        int i9 = (int) (j23 >>> 32);
        iArr3[7] = i9;
        int i10 = 1;
        for (int i11 = 7; i10 < i11; i11 = 7) {
            long j24 = iArr[i10] & 4294967295L;
            long j25 = j15;
            long j26 = (j24 * j9) + (iArr3[i10] & 4294967295L);
            iArr3[i10] = (int) j26;
            long j27 = j26 >>> 32;
            long j28 = j24 * j10;
            int i12 = i10 + 1;
            int i13 = i10;
            long j29 = j27 + j28 + (iArr3[i12] & 4294967295L);
            iArr3[i12] = (int) j29;
            long j30 = (j29 >>> 32) + (j24 * j11) + (iArr3[r11] & 4294967295L);
            iArr3[i13 + 2] = (int) j30;
            long j31 = (j30 >>> 32) + (j24 * j12) + (iArr3[r11] & 4294967295L);
            iArr3[i13 + 3] = (int) j31;
            long j32 = (j31 >>> 32) + (j24 * j13) + (iArr3[r11] & 4294967295L);
            iArr3[i13 + 4] = (int) j32;
            long j33 = (j32 >>> 32) + (j24 * j14) + (iArr3[r11] & 4294967295L);
            iArr3[i13 + 5] = (int) j33;
            long j34 = (j33 >>> 32) + (j24 * j25) + (iArr3[r8] & 4294967295L);
            iArr3[i13 + 6] = (int) j34;
            iArr3[i13 + 7] = (int) (j34 >>> 32);
            i10 = i12;
            j15 = j25;
        }
    }

    public static long m(int i9, int[] iArr, int i10, int[] iArr2, int i11, int[] iArr3, int i12) {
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
        long j22 = (j20 >>> 32) + (j9 * j21) + j19 + (iArr2[i11 + 5] & 4294967295L);
        iArr3[i12 + 5] = (int) j22;
        long j23 = iArr[i10 + 6] & 4294967295L;
        long j24 = (j22 >>> 32) + (j9 * j23) + j21 + (4294967295L & iArr2[i11 + 6]);
        iArr3[i12 + 6] = (int) j24;
        return (j24 >>> 32) + j23;
    }

    public static int n(int i9, long j9, int[] iArr, int i10) {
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
        return I8.m.t(7, iArr, i10, 4);
    }

    public static int o(int i9, int i10, int[] iArr, int i11) {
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
        return I8.m.t(7, iArr, i11, 3);
    }

    public static int p(int[] iArr, int[] iArr2, int[] iArr3) {
        long j9 = iArr2[0] & 4294967295L;
        long j10 = iArr2[1] & 4294967295L;
        long j11 = iArr2[2] & 4294967295L;
        long j12 = iArr2[3] & 4294967295L;
        long j13 = iArr2[4] & 4294967295L;
        long j14 = iArr2[5] & 4294967295L;
        long j15 = iArr2[6] & 4294967295L;
        long j16 = 0;
        int i9 = 0;
        while (i9 < 7) {
            long j17 = j15;
            long j18 = iArr[i9] & 4294967295L;
            long j19 = (iArr3[i9] & 4294967295L) + (j18 * j9);
            iArr3[i9] = (int) j19;
            int i10 = i9 + 1;
            long j20 = (j19 >>> 32) + (j18 * j10) + (iArr3[i10] & 4294967295L);
            iArr3[i10] = (int) j20;
            long j21 = (j20 >>> 32) + (j18 * j11) + (iArr3[r15] & 4294967295L);
            int i11 = i9;
            iArr3[i9 + 2] = (int) j21;
            long j22 = (j21 >>> 32) + (j18 * j12) + (iArr3[r2] & 4294967295L);
            iArr3[i11 + 3] = (int) j22;
            long j23 = (j22 >>> 32) + (j18 * j13) + (iArr3[r2] & 4294967295L);
            iArr3[i11 + 4] = (int) j23;
            long j24 = (j23 >>> 32) + (j18 * j14) + (iArr3[r2] & 4294967295L);
            iArr3[i11 + 5] = (int) j24;
            long j25 = (j24 >>> 32) + (j18 * j17) + (iArr3[r2] & 4294967295L);
            iArr3[i11 + 6] = (int) j25;
            long j26 = (j25 >>> 32) + j16 + (iArr3[r2] & 4294967295L);
            iArr3[i11 + 7] = (int) j26;
            j16 = j26 >>> 32;
            i9 = i10;
            j15 = j17;
        }
        return (int) j16;
    }

    public static void q(int[] iArr, int[] iArr2) {
        long j9 = iArr[0] & 4294967295L;
        int i9 = 14;
        int i10 = 6;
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
                long j33 = j27 + (j30 * j9);
                int i17 = (int) j33;
                iArr2[4] = (i17 << 1) | i16;
                int i18 = i17 >>> 31;
                long j34 = j29 + (j33 >>> 32) + (j30 * j14);
                long j35 = (j28 & 4294967295L) + (j34 >>> 32) + (j30 * j17);
                long j36 = j34 & 4294967295L;
                long j37 = (j31 & 4294967295L) + (j35 >>> 32) + (j30 * j21);
                long j38 = j35 & 4294967295L;
                long j39 = j32 + (j37 >>> 32);
                long j40 = iArr[5] & 4294967295L;
                long j41 = (iArr2[9] & 4294967295L) + (j39 >>> 32);
                long j42 = j36 + (j40 * j9);
                int i19 = (int) j42;
                iArr2[5] = (i19 << 1) | i18;
                int i20 = i19 >>> 31;
                long j43 = j38 + (j42 >>> 32) + (j40 * j14);
                long j44 = (j37 & 4294967295L) + (j43 >>> 32) + (j40 * j17);
                long j45 = j43 & 4294967295L;
                long j46 = (j39 & 4294967295L) + (j44 >>> 32) + (j40 * j21);
                long j47 = j44 & 4294967295L;
                long j48 = (j41 & 4294967295L) + (j46 >>> 32) + (j40 * j30);
                long j49 = j46 & 4294967295L;
                long j50 = (iArr2[10] & 4294967295L) + (j41 >>> 32) + (j48 >>> 32);
                long j51 = j48 & 4294967295L;
                long j52 = iArr[6] & 4294967295L;
                long j53 = (iArr2[11] & 4294967295L) + (j50 >>> 32);
                long j54 = j50 & 4294967295L;
                long j55 = j45 + (j9 * j52);
                int i21 = (int) j55;
                iArr2[6] = (i21 << 1) | i20;
                int i22 = i21 >>> 31;
                long j56 = j47 + (j55 >>> 32) + (j14 * j52);
                long j57 = j49 + (j56 >>> 32) + (j17 * j52);
                long j58 = j51 + (j57 >>> 32) + (j52 * j21);
                long j59 = j54 + (j58 >>> 32) + (j52 * j30);
                long j60 = (j53 & 4294967295L) + (j59 >>> 32) + (j52 * j40);
                long j61 = (iArr2[12] & 4294967295L) + (j53 >>> 32) + (j60 >>> 32);
                int i23 = (int) j56;
                iArr2[7] = i22 | (i23 << 1);
                int i24 = (int) j57;
                iArr2[8] = (i23 >>> 31) | (i24 << 1);
                int i25 = i24 >>> 31;
                int i26 = (int) j58;
                iArr2[9] = i25 | (i26 << 1);
                int i27 = (int) j59;
                iArr2[10] = (i26 >>> 31) | (i27 << 1);
                int i28 = (int) j60;
                iArr2[11] = (i27 >>> 31) | (i28 << 1);
                int i29 = i28 >>> 31;
                int i30 = (int) j61;
                iArr2[12] = i29 | (i30 << 1);
                iArr2[13] = ((iArr2[13] + ((int) (j61 >>> 32))) << 1) | (i30 >>> 31);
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
        long j14 = (j13 >> 32) + ((iArr[5] & 4294967295L) - (iArr2[5] & 4294967295L));
        iArr3[5] = (int) j14;
        long j15 = (j14 >> 32) + ((iArr[6] & 4294967295L) - (iArr2[6] & 4294967295L));
        iArr3[6] = (int) j15;
        return (int) (j15 >> 32);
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
        long j13 = (j12 >> 32) + ((iArr2[4] & 4294967295L) - (iArr[4] & 4294967295L));
        iArr2[4] = (int) j13;
        long j14 = (j13 >> 32) + ((iArr2[5] & 4294967295L) - (iArr[5] & 4294967295L));
        iArr2[5] = (int) j14;
        long j15 = (j14 >> 32) + ((iArr2[6] & 4294967295L) - (4294967295L & iArr[6]));
        iArr2[6] = (int) j15;
        return (int) (j15 >> 32);
    }

    public static java.math.BigInteger t(int[] iArr) {
        byte[] bArr = new byte[28];
        for (int i9 = 0; i9 < 7; i9++) {
            int i10 = iArr[i9];
            if (i10 != 0) {
                J8.d.a(i10, bArr, (6 - i9) << 2);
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
        iArr[5] = 0;
        iArr[6] = 0;
    }
}
