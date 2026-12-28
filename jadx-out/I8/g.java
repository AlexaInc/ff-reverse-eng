package I8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class g {
    public static int A(int[] iArr, int[] iArr2, int[] iArr3) {
        long j9 = iArr2[0] & 4294967295L;
        long j10 = iArr2[1] & 4294967295L;
        long j11 = iArr2[2] & 4294967295L;
        long j12 = iArr2[3] & 4294967295L;
        long j13 = iArr2[4] & 4294967295L;
        long j14 = iArr2[5] & 4294967295L;
        long j15 = iArr2[6] & 4294967295L;
        long j16 = iArr2[7] & 4294967295L;
        long j17 = 0;
        int i9 = 0;
        while (i9 < 8) {
            long j18 = iArr[i9] & 4294967295L;
            int i10 = i9;
            long j19 = (j18 * j9) + (iArr3[i10] & 4294967295L);
            iArr3[i10] = (int) j19;
            int i11 = i10 + 1;
            long j20 = (j19 >>> 32) + (j18 * j10) + (iArr3[i11] & 4294967295L);
            iArr3[i11] = (int) j20;
            long j21 = (j20 >>> 32) + (j18 * j11) + (iArr3[r4] & 4294967295L);
            iArr3[i10 + 2] = (int) j21;
            long j22 = (j21 >>> 32) + (j18 * j12) + (iArr3[r4] & 4294967295L);
            iArr3[i10 + 3] = (int) j22;
            long j23 = (j22 >>> 32) + (j18 * j13) + (iArr3[r4] & 4294967295L);
            iArr3[i10 + 4] = (int) j23;
            long j24 = (j23 >>> 32) + (j18 * j14) + (iArr3[r4] & 4294967295L);
            iArr3[i10 + 5] = (int) j24;
            long j25 = (j24 >>> 32) + (j18 * j15) + (iArr3[r4] & 4294967295L);
            iArr3[i10 + 6] = (int) j25;
            long j26 = (j25 >>> 32) + (j18 * j16) + (iArr3[r4] & 4294967295L);
            iArr3[i10 + 7] = (int) j26;
            long j27 = (j26 >>> 32) + j17 + (iArr3[r4] & 4294967295L);
            iArr3[i10 + 8] = (int) j27;
            j17 = j27 >>> 32;
            i9 = i11;
        }
        return (int) j17;
    }

    public static int B(int i9, int[] iArr, int[] iArr2) {
        long j9 = i9 & 4294967295L;
        long j10 = ((iArr2[0] & 4294967295L) * j9) + (iArr[0] & 4294967295L);
        iArr2[0] = (int) j10;
        long j11 = (j10 >>> 32) + ((iArr2[1] & 4294967295L) * j9) + (iArr[1] & 4294967295L);
        iArr2[1] = (int) j11;
        long j12 = (j11 >>> 32) + ((iArr2[2] & 4294967295L) * j9) + (iArr[2] & 4294967295L);
        iArr2[2] = (int) j12;
        long j13 = (j12 >>> 32) + ((iArr2[3] & 4294967295L) * j9) + (iArr[3] & 4294967295L);
        iArr2[3] = (int) j13;
        long j14 = (j13 >>> 32) + ((iArr2[4] & 4294967295L) * j9) + (iArr[4] & 4294967295L);
        iArr2[4] = (int) j14;
        long j15 = (j14 >>> 32) + ((iArr2[5] & 4294967295L) * j9) + (iArr[5] & 4294967295L);
        iArr2[5] = (int) j15;
        long j16 = (j15 >>> 32) + ((iArr2[6] & 4294967295L) * j9) + (iArr[6] & 4294967295L);
        iArr2[6] = (int) j16;
        long j17 = (j16 >>> 32) + (j9 * (iArr2[7] & 4294967295L)) + (4294967295L & iArr[7]);
        iArr2[7] = (int) j17;
        return (int) (j17 >>> 32);
    }

    public static void C(int[] iArr, int i9, int[] iArr2, int i10) {
        long j9 = iArr[i9] & 4294967295L;
        int i11 = 0;
        int i12 = 16;
        int i13 = 7;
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
                long j41 = (iArr2[r24] & 4294967295L) + (j40 >>> 32);
                long j42 = j40 & 4294967295L;
                long j43 = j36 + (j39 * j9);
                int i23 = (int) j43;
                iArr2[i10 + 5] = (i23 << 1) | i22;
                int i24 = i23 >>> 31;
                long j44 = (j35 & 4294967295L) + (j43 >>> 32) + (j39 * j14);
                long j45 = (j37 & 4294967295L) + (j44 >>> 32) + (j39 * j17);
                long j46 = j44 & 4294967295L;
                long j47 = (j38 & 4294967295L) + (j45 >>> 32) + (j39 * j21);
                long j48 = j45 & 4294967295L;
                long j49 = j42 + (j47 >>> 32) + (j39 * j29);
                long j50 = j41 + (j49 >>> 32);
                long j51 = iArr[i9 + 6] & 4294967295L;
                long j52 = (iArr2[r14] & 4294967295L) + (j50 >>> 32);
                long j53 = (iArr2[r26] & 4294967295L) + (j52 >>> 32);
                long j54 = j52 & 4294967295L;
                long j55 = j46 + (j51 * j9);
                int i25 = (int) j55;
                iArr2[i10 + 6] = (i25 << 1) | i24;
                int i26 = i25 >>> 31;
                long j56 = j48 + (j55 >>> 32) + (j51 * j14);
                long j57 = (j47 & 4294967295L) + (j56 >>> 32) + (j51 * j17);
                long j58 = j56 & 4294967295L;
                long j59 = (j49 & 4294967295L) + (j57 >>> 32) + (j51 * j21);
                long j60 = j57 & 4294967295L;
                long j61 = (j50 & 4294967295L) + (j59 >>> 32) + (j51 * j29);
                long j62 = j59 & 4294967295L;
                long j63 = j54 + (j61 >>> 32) + (j51 * j39);
                long j64 = j53 + (j63 >>> 32);
                long j65 = iArr[i9 + 7] & 4294967295L;
                long j66 = (iArr2[r7] & 4294967295L) + (j64 >>> 32);
                long j67 = (iArr2[r20] & 4294967295L) + (j66 >>> 32);
                long j68 = j66 & 4294967295L;
                long j69 = j58 + (j9 * j65);
                int i27 = (int) j69;
                iArr2[i10 + 7] = (i27 << 1) | i26;
                long j70 = j60 + (j69 >>> 32) + (j14 * j65);
                long j71 = j62 + (j70 >>> 32) + (j65 * j17);
                long j72 = (j61 & 4294967295L) + (j71 >>> 32) + (j65 * j21);
                long j73 = (j63 & 4294967295L) + (j72 >>> 32) + (j65 * j29);
                long j74 = (j64 & 4294967295L) + (j73 >>> 32) + (j65 * j39);
                long j75 = j68 + (j74 >>> 32) + (j65 * j51);
                long j76 = j67 + (j75 >>> 32);
                int i28 = (int) j70;
                iArr2[i10 + 8] = (i27 >>> 31) | (i28 << 1);
                int i29 = (int) j71;
                iArr2[i10 + 9] = (i28 >>> 31) | (i29 << 1);
                int i30 = (int) j72;
                iArr2[i10 + 10] = (i30 << 1) | (i29 >>> 31);
                int i31 = i30 >>> 31;
                int i32 = (int) j73;
                iArr2[i10 + 11] = i31 | (i32 << 1);
                int i33 = i32 >>> 31;
                int i34 = (int) j74;
                iArr2[i10 + 12] = i33 | (i34 << 1);
                int i35 = i34 >>> 31;
                int i36 = (int) j75;
                iArr2[i10 + 13] = i35 | (i36 << 1);
                int i37 = i36 >>> 31;
                int i38 = (int) j76;
                iArr2[i10 + 14] = i37 | (i38 << 1);
                int i39 = i38 >>> 31;
                int i40 = i10 + 15;
                iArr2[i40] = i39 | ((iArr2[i40] + ((int) (j76 >>> 32))) << 1);
                return;
            }
            i13 = i14;
        }
    }

    public static void D(int[] iArr, int[] iArr2) {
        long j9 = iArr[0] & 4294967295L;
        int i9 = 16;
        int i10 = 7;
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
                long j40 = j37 & 4294967295L;
                long j41 = iArr[5] & 4294967295L;
                long j42 = (iArr2[9] & 4294967295L) + (j39 >>> 32);
                long j43 = j39 & 4294967295L;
                long j44 = j36 + (j41 * j9);
                int i19 = (int) j44;
                iArr2[5] = (i19 << 1) | i18;
                int i20 = i19 >>> 31;
                long j45 = j38 + (j44 >>> 32) + (j41 * j14);
                long j46 = j40 + (j45 >>> 32) + (j41 * j17);
                long j47 = j45 & 4294967295L;
                long j48 = j43 + (j46 >>> 32) + (j41 * j21);
                long j49 = j46 & 4294967295L;
                long j50 = (j42 & 4294967295L) + (j48 >>> 32) + (j41 * j30);
                long j51 = j48 & 4294967295L;
                long j52 = (iArr2[10] & 4294967295L) + (j42 >>> 32) + (j50 >>> 32);
                long j53 = j50 & 4294967295L;
                long j54 = iArr[6] & 4294967295L;
                long j55 = (iArr2[11] & 4294967295L) + (j52 >>> 32);
                long j56 = j52 & 4294967295L;
                long j57 = j47 + (j54 * j9);
                int i21 = (int) j57;
                iArr2[6] = (i21 << 1) | i20;
                int i22 = i21 >>> 31;
                long j58 = j49 + (j57 >>> 32) + (j54 * j14);
                long j59 = j51 + (j58 >>> 32) + (j54 * j17);
                long j60 = j58 & 4294967295L;
                long j61 = j53 + (j59 >>> 32) + (j54 * j21);
                long j62 = j59 & 4294967295L;
                long j63 = j56 + (j61 >>> 32) + (j54 * j30);
                long j64 = j61 & 4294967295L;
                long j65 = (j55 & 4294967295L) + (j63 >>> 32) + (j54 * j41);
                long j66 = j63 & 4294967295L;
                long j67 = (iArr2[12] & 4294967295L) + (j55 >>> 32) + (j65 >>> 32);
                long j68 = j65 & 4294967295L;
                long j69 = iArr[7] & 4294967295L;
                long j70 = (iArr2[13] & 4294967295L) + (j67 >>> 32);
                long j71 = j67 & 4294967295L;
                long j72 = j60 + (j9 * j69);
                int i23 = (int) j72;
                iArr2[7] = (i23 << 1) | i22;
                int i24 = i23 >>> 31;
                long j73 = j62 + (j72 >>> 32) + (j69 * j14);
                long j74 = j64 + (j73 >>> 32) + (j69 * j17);
                long j75 = j66 + (j74 >>> 32) + (j69 * j21);
                long j76 = j68 + (j75 >>> 32) + (j69 * j30);
                long j77 = j71 + (j76 >>> 32) + (j41 * j69);
                long j78 = (j70 & 4294967295L) + (j77 >>> 32) + (j69 * j54);
                long j79 = (iArr2[14] & 4294967295L) + (j70 >>> 32) + (j78 >>> 32);
                int i25 = (int) j73;
                iArr2[8] = i24 | (i25 << 1);
                int i26 = (int) j74;
                iArr2[9] = (i25 >>> 31) | (i26 << 1);
                int i27 = (int) j75;
                iArr2[10] = (i26 >>> 31) | (i27 << 1);
                int i28 = (int) j76;
                iArr2[11] = (i27 >>> 31) | (i28 << 1);
                int i29 = i28 >>> 31;
                int i30 = (int) j77;
                iArr2[12] = i29 | (i30 << 1);
                int i31 = i30 >>> 31;
                int i32 = (int) j78;
                iArr2[13] = i31 | (i32 << 1);
                int i33 = i32 >>> 31;
                int i34 = (int) j79;
                iArr2[14] = i33 | (i34 << 1);
                iArr2[15] = ((iArr2[15] + ((int) (j79 >>> 32))) << 1) | (i34 >>> 31);
                return;
            }
            i10 = i12;
        }
    }

    public static int E(int[] iArr, int i9, int[] iArr2, int i10, int[] iArr3, int i11) {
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
        long j15 = (j14 >> 32) + ((iArr[i9 + 6] & 4294967295L) - (iArr2[i10 + 6] & 4294967295L));
        iArr3[i11 + 6] = (int) j15;
        long j16 = (j15 >> 32) + ((iArr[i9 + 7] & 4294967295L) - (iArr2[i10 + 7] & 4294967295L));
        iArr3[i11 + 7] = (int) j16;
        return (int) (j16 >> 32);
    }

    public static int F(int[] iArr, int[] iArr2, int[] iArr3) {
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
        long j16 = (j15 >> 32) + ((iArr[7] & 4294967295L) - (iArr2[7] & 4294967295L));
        iArr3[7] = (int) j16;
        return (int) (j16 >> 32);
    }

    public static int G(int[] iArr, int[] iArr2) {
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
        long j15 = (j14 >> 32) + ((iArr2[6] & 4294967295L) - (iArr[6] & 4294967295L));
        iArr2[6] = (int) j15;
        long j16 = (j15 >> 32) + ((iArr2[7] & 4294967295L) - (4294967295L & iArr[7]));
        iArr2[7] = (int) j16;
        return (int) (j16 >> 32);
    }

    public static java.math.BigInteger H(int[] iArr) {
        byte[] bArr = new byte[32];
        for (int i9 = 0; i9 < 8; i9++) {
            int i10 = iArr[i9];
            if (i10 != 0) {
                J8.d.a(i10, bArr, (7 - i9) << 2);
            }
        }
        return new java.math.BigInteger(1, bArr);
    }

    public static java.math.BigInteger I(long[] jArr) {
        byte[] bArr = new byte[32];
        for (int i9 = 0; i9 < 4; i9++) {
            long j9 = jArr[i9];
            if (j9 != 0) {
                J8.d.b(j9, bArr, (3 - i9) << 3);
            }
        }
        return new java.math.BigInteger(1, bArr);
    }

    public static void J(int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        iArr[3] = 0;
        iArr[4] = 0;
        iArr[5] = 0;
        iArr[6] = 0;
        iArr[7] = 0;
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
        long j15 = (j14 >>> 32) + (iArr[6] & 4294967295L) + (iArr2[6] & 4294967295L);
        iArr3[6] = (int) j15;
        long j16 = (j15 >>> 32) + (iArr[7] & 4294967295L) + (iArr2[7] & 4294967295L);
        iArr3[7] = (int) j16;
        return (int) (j16 >>> 32);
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
        long j16 = (j15 >>> 32) + (iArr[7] & 4294967295L) + (iArr2[7] & 4294967295L) + (iArr3[7] & 4294967295L);
        iArr3[7] = (int) j16;
        return (int) (j16 >>> 32);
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
        long j14 = (j13 >>> 32) + (iArr[i9 + 5] & 4294967295L) + (iArr2[r6] & 4294967295L);
        iArr2[i10 + 5] = (int) j14;
        long j15 = (j14 >>> 32) + (iArr[i9 + 6] & 4294967295L) + (iArr2[r6] & 4294967295L);
        iArr2[i10 + 6] = (int) j15;
        long j16 = (j15 >>> 32) + (iArr[i9 + 7] & 4294967295L) + (4294967295L & iArr2[r12]);
        iArr2[i10 + 7] = (int) j16;
        return (int) (j16 >>> 32);
    }

    public static int d(int[] iArr, int[] iArr2) {
        long j9 = (iArr[0] & 4294967295L) + (iArr2[0] & 4294967295L);
        iArr2[0] = (int) j9;
        long j10 = (j9 >>> 32) + (iArr[1] & 4294967295L) + (iArr2[1] & 4294967295L);
        iArr2[1] = (int) j10;
        long j11 = (j10 >>> 32) + (iArr[2] & 4294967295L) + (iArr2[2] & 4294967295L);
        iArr2[2] = (int) j11;
        long j12 = (j11 >>> 32) + (iArr[3] & 4294967295L) + (iArr2[3] & 4294967295L);
        iArr2[3] = (int) j12;
        long j13 = (j12 >>> 32) + (iArr[4] & 4294967295L) + (iArr2[4] & 4294967295L);
        iArr2[4] = (int) j13;
        long j14 = (j13 >>> 32) + (iArr[5] & 4294967295L) + (iArr2[5] & 4294967295L);
        iArr2[5] = (int) j14;
        long j15 = (j14 >>> 32) + (iArr[6] & 4294967295L) + (iArr2[6] & 4294967295L);
        iArr2[6] = (int) j15;
        long j16 = (j15 >>> 32) + (iArr[7] & 4294967295L) + (4294967295L & iArr2[7]);
        iArr2[7] = (int) j16;
        return (int) (j16 >>> 32);
    }

    public static int e(int[] iArr, int i9, int[] iArr2, int i10) {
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
        long j14 = (j13 >>> 32) + (iArr[r5] & 4294967295L) + (iArr2[r8] & 4294967295L);
        int i16 = (int) j14;
        iArr[i9 + 5] = i16;
        iArr2[i10 + 5] = i16;
        long j15 = (j14 >>> 32) + (iArr[r5] & 4294967295L) + (iArr2[r8] & 4294967295L);
        int i17 = (int) j15;
        iArr[i9 + 6] = i17;
        iArr2[i10 + 6] = i17;
        long j16 = (j15 >>> 32) + (iArr[r12] & 4294967295L) + (4294967295L & iArr2[r14]);
        int i18 = (int) j16;
        iArr[i9 + 7] = i18;
        iArr2[i10 + 7] = i18;
        return (int) (j16 >>> 32);
    }

    public static int[] f() {
        return new int[8];
    }

    public static long[] g() {
        return new long[4];
    }

    public static int[] h() {
        return new int[16];
    }

    public static long[] i() {
        return new long[8];
    }

    public static boolean j(int[] iArr, int i9, int[] iArr2, int i10, int[] iArr3, int i11) {
        boolean p9 = p(iArr, i9, iArr2, i10);
        if (p9) {
            E(iArr, i9, iArr2, i10, iArr3, i11);
            return p9;
        }
        E(iArr2, i10, iArr, i9, iArr3, i11);
        return p9;
    }

    public static boolean k(int[] iArr, int[] iArr2) {
        for (int i9 = 7; i9 >= 0; i9--) {
            if (iArr[i9] != iArr2[i9]) {
                return false;
            }
        }
        return true;
    }

    public static boolean l(long[] jArr, long[] jArr2) {
        for (int i9 = 3; i9 >= 0; i9--) {
            if (jArr[i9] != jArr2[i9]) {
                return false;
            }
        }
        return true;
    }

    public static int[] m(java.math.BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 256) {
            throw new java.lang.IllegalArgumentException();
        }
        int[] f9 = f();
        int i9 = 0;
        while (bigInteger.signum() != 0) {
            f9[i9] = bigInteger.intValue();
            bigInteger = bigInteger.shiftRight(32);
            i9++;
        }
        return f9;
    }

    public static long[] n(java.math.BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 256) {
            throw new java.lang.IllegalArgumentException();
        }
        long[] g9 = g();
        int i9 = 0;
        while (bigInteger.signum() != 0) {
            g9[i9] = bigInteger.longValue();
            bigInteger = bigInteger.shiftRight(64);
            i9++;
        }
        return g9;
    }

    public static int o(int[] iArr, int i9) {
        int i10;
        if (i9 == 0) {
            i10 = iArr[0];
        } else {
            if ((i9 & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE) != i9) {
                return 0;
            }
            i10 = iArr[i9 >>> 5] >>> (i9 & 31);
        }
        return i10 & 1;
    }

    public static boolean p(int[] iArr, int i9, int[] iArr2, int i10) {
        for (int i11 = 7; i11 >= 0; i11--) {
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

    public static boolean q(int[] iArr, int[] iArr2) {
        for (int i9 = 7; i9 >= 0; i9--) {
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

    public static boolean r(int[] iArr) {
        if (iArr[0] != 1) {
            return false;
        }
        for (int i9 = 1; i9 < 8; i9++) {
            if (iArr[i9] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean s(long[] jArr) {
        if (jArr[0] != 1) {
            return false;
        }
        for (int i9 = 1; i9 < 4; i9++) {
            if (jArr[i9] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean t(int[] iArr) {
        for (int i9 = 0; i9 < 8; i9++) {
            if (iArr[i9] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean u(long[] jArr) {
        for (int i9 = 0; i9 < 4; i9++) {
            if (jArr[i9] != 0) {
                return false;
            }
        }
        return true;
    }

    public static void v(int[] iArr, int i9, int[] iArr2, int i10, int[] iArr3, int i11) {
        long j9 = iArr2[i10] & 4294967295L;
        long j10 = iArr2[i10 + 1] & 4294967295L;
        long j11 = iArr2[i10 + 2] & 4294967295L;
        long j12 = iArr2[i10 + 3] & 4294967295L;
        long j13 = iArr2[i10 + 4] & 4294967295L;
        long j14 = iArr2[i10 + 5] & 4294967295L;
        long j15 = iArr2[i10 + 6] & 4294967295L;
        long j16 = iArr2[i10 + 7] & 4294967295L;
        long j17 = iArr[i9] & 4294967295L;
        long j18 = j17 * j9;
        iArr3[i11] = (int) j18;
        long j19 = (j18 >>> 32) + (j17 * j10);
        iArr3[i11 + 1] = (int) j19;
        long j20 = (j19 >>> 32) + (j17 * j11);
        iArr3[i11 + 2] = (int) j20;
        long j21 = (j20 >>> 32) + (j17 * j12);
        iArr3[i11 + 3] = (int) j21;
        long j22 = (j21 >>> 32) + (j17 * j13);
        iArr3[i11 + 4] = (int) j22;
        long j23 = (j22 >>> 32) + (j17 * j14);
        iArr3[i11 + 5] = (int) j23;
        long j24 = (j23 >>> 32) + (j17 * j15);
        iArr3[i11 + 6] = (int) j24;
        long j25 = (j24 >>> 32) + (j17 * j16);
        iArr3[i11 + 7] = (int) j25;
        iArr3[i11 + 8] = (int) (j25 >>> 32);
        int i12 = i11;
        int i13 = 1;
        while (i13 < 8) {
            int i14 = i12 + 1;
            int i15 = i12;
            long j26 = iArr[i9 + i13] & 4294967295L;
            long j27 = (j26 * j9) + (iArr3[i14] & 4294967295L);
            iArr3[i14] = (int) j27;
            long j28 = (j27 >>> 32) + (j26 * j10) + (iArr3[r3] & 4294967295L);
            iArr3[i15 + 2] = (int) j28;
            long j29 = (j28 >>> 32) + (j26 * j11) + (iArr3[r24] & 4294967295L);
            iArr3[i15 + 3] = (int) j29;
            long j30 = (j29 >>> 32) + (j26 * j12) + (iArr3[r24] & 4294967295L);
            iArr3[i15 + 4] = (int) j30;
            long j31 = (j30 >>> 32) + (j26 * j13) + (iArr3[r24] & 4294967295L);
            iArr3[i15 + 5] = (int) j31;
            long j32 = (j31 >>> 32) + (j26 * j14) + (iArr3[r24] & 4294967295L);
            iArr3[i15 + 6] = (int) j32;
            long j33 = (j32 >>> 32) + (j26 * j15) + (iArr3[r24] & 4294967295L);
            iArr3[i15 + 7] = (int) j33;
            long j34 = (j33 >>> 32) + (j26 * j16) + (iArr3[r24] & 4294967295L);
            iArr3[i15 + 8] = (int) j34;
            iArr3[i15 + 9] = (int) (j34 >>> 32);
            i13++;
            i12 = i14;
        }
    }

    public static void w(int[] iArr, int[] iArr2, int[] iArr3) {
        long j9 = iArr2[0] & 4294967295L;
        long j10 = iArr2[1] & 4294967295L;
        long j11 = iArr2[2] & 4294967295L;
        long j12 = iArr2[3] & 4294967295L;
        long j13 = iArr2[4] & 4294967295L;
        long j14 = iArr2[5] & 4294967295L;
        long j15 = iArr2[6] & 4294967295L;
        long j16 = iArr2[7] & 4294967295L;
        long j17 = iArr[0] & 4294967295L;
        long j18 = j17 * j9;
        iArr3[0] = (int) j18;
        long j19 = (j18 >>> 32) + (j17 * j10);
        iArr3[1] = (int) j19;
        long j20 = (j19 >>> 32) + (j17 * j11);
        iArr3[2] = (int) j20;
        long j21 = (j20 >>> 32) + (j17 * j12);
        iArr3[3] = (int) j21;
        long j22 = (j21 >>> 32) + (j17 * j13);
        iArr3[4] = (int) j22;
        long j23 = (j22 >>> 32) + (j17 * j14);
        iArr3[5] = (int) j23;
        long j24 = (j23 >>> 32) + (j17 * j15);
        iArr3[6] = (int) j24;
        long j25 = (j24 >>> 32) + (j17 * j16);
        iArr3[7] = (int) j25;
        iArr3[8] = (int) (j25 >>> 32);
        int i9 = 1;
        for (int i10 = 8; i9 < i10; i10 = 8) {
            long j26 = iArr[i9] & 4294967295L;
            long j27 = (j26 * j9) + (iArr3[i9] & 4294967295L);
            iArr3[i9] = (int) j27;
            int i11 = i9 + 1;
            long j28 = j13;
            long j29 = (j27 >>> 32) + (j26 * j10) + (iArr3[i11] & 4294967295L);
            iArr3[i11] = (int) j29;
            long j30 = (j29 >>> 32) + (j26 * j11) + (iArr3[r6] & 4294967295L);
            iArr3[i9 + 2] = (int) j30;
            long j31 = (j30 >>> 32) + (j26 * j12) + (iArr3[r6] & 4294967295L);
            iArr3[i9 + 3] = (int) j31;
            long j32 = (j31 >>> 32) + (j26 * j28) + (iArr3[r6] & 4294967295L);
            iArr3[i9 + 4] = (int) j32;
            long j33 = (j32 >>> 32) + (j26 * j14) + (iArr3[r6] & 4294967295L);
            iArr3[i9 + 5] = (int) j33;
            long j34 = (j33 >>> 32) + (j26 * j15) + (iArr3[r6] & 4294967295L);
            iArr3[i9 + 6] = (int) j34;
            long j35 = (j34 >>> 32) + (j26 * j16) + (iArr3[r6] & 4294967295L);
            iArr3[i9 + 7] = (int) j35;
            iArr3[i9 + 8] = (int) (j35 >>> 32);
            i9 = i11;
            j13 = j28;
        }
    }

    public static long x(int i9, int[] iArr, int i10, int[] iArr2, int i11, int[] iArr3, int i12) {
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
        long j24 = (j22 >>> 32) + (j9 * j23) + j21 + (iArr2[i11 + 6] & 4294967295L);
        iArr3[i12 + 6] = (int) j24;
        long j25 = iArr[i10 + 7] & 4294967295L;
        long j26 = (j24 >>> 32) + (j9 * j25) + j23 + (4294967295L & iArr2[i11 + 7]);
        iArr3[i12 + 7] = (int) j26;
        return (j26 >>> 32) + j25;
    }

    public static int y(int i9, long j9, int[] iArr, int i10) {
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
        return I8.m.t(8, iArr, i10, 4);
    }

    public static int z(int i9, int i10, int[] iArr, int i11) {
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
        return I8.m.t(8, iArr, i11, 3);
    }
}
