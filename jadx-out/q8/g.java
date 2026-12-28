package q8;

/* loaded from: /home/user/ff_apk/classes3.dex */
abstract class g {
    static void a(int[] iArr, int i9, int i10, int[] iArr2, int i11) {
        int[] iArr3 = new int[i11];
        int[] iArr4 = new int[16];
        int[] iArr5 = new int[16];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            int i14 = iArr2[i13];
            iArr4[i14] = iArr4[i14] + 1;
        }
        iArr5[1] = 0;
        int i15 = 1;
        while (i15 < 15) {
            int i16 = i15 + 1;
            iArr5[i16] = iArr5[i15] + iArr4[i15];
            i15 = i16;
        }
        for (int i17 = 0; i17 < i11; i17++) {
            int i18 = iArr2[i17];
            if (i18 != 0) {
                int i19 = iArr5[i18];
                iArr5[i18] = i19 + 1;
                iArr3[i19] = i17;
            }
        }
        int i20 = 1 << i10;
        if (iArr5[15] == 1) {
            for (int i21 = 0; i21 < i20; i21++) {
                iArr[i9 + i21] = iArr3[0];
            }
            return;
        }
        int i22 = 2;
        int i23 = 0;
        int i24 = 1;
        int i25 = 2;
        while (i24 <= i10) {
            while (iArr4[i24] > 0) {
                d(iArr, i9 + i12, i25, i20, iArr3[i23] | (i24 << 16));
                i12 = b(i12, i24);
                iArr4[i24] = iArr4[i24] - 1;
                i23++;
            }
            i24++;
            i25 <<= 1;
        }
        int i26 = i20 - 1;
        int i27 = i10 + 1;
        int i28 = -1;
        int i29 = i9;
        while (i27 <= 15) {
            while (iArr4[i27] > 0) {
                int i30 = i12 & i26;
                if (i30 != i28) {
                    i29 += i20;
                    int c9 = c(iArr4, i27, i10);
                    iArr[i9 + i30] = ((c9 + i10) << 16) | ((i29 - i9) - i30);
                    i20 = 1 << c9;
                    i28 = i30;
                }
                d(iArr, (i12 >> i10) + i29, i22, i20, ((i27 - i10) << 16) | iArr3[i23]);
                i12 = b(i12, i27);
                iArr4[i27] = iArr4[i27] - 1;
                i23++;
            }
            i27++;
            i22 <<= 1;
        }
    }

    private static int b(int i9, int i10) {
        int i11 = 1 << (i10 - 1);
        while ((i9 & i11) != 0) {
            i11 >>= 1;
        }
        return (i9 & (i11 - 1)) + i11;
    }

    private static int c(int[] iArr, int i9, int i10) {
        int i11;
        int i12 = 1 << (i9 - i10);
        while (i9 < 15 && (i11 = i12 - iArr[i9]) > 0) {
            i9++;
            i12 = i11 << 1;
        }
        return i9 - i10;
    }

    private static void d(int[] iArr, int i9, int i10, int i11, int i12) {
        do {
            i11 -= i10;
            iArr[i9 + i11] = i12;
        } while (i11 > 0);
    }
}
