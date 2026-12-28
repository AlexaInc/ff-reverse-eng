package com.appsflyer.internal;

import com.appff.haptic.base.Utils;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class AFk1nSDK {
    private static byte[] component2 = new byte[256];
    static final byte[] getMonetizationNetwork = new byte[256];
    static final int[] AFAdRevenueData = new int[256];
    static final int[] getRevenue = new int[256];
    static final int[] getCurrencyIso4217Code = new int[256];
    static final int[] getMediationNetwork = new int[256];
    private static int[] areAllFieldsValid = new int[10];

    static {
        byte[] bArr;
        int i5;
        byte b5 = 1;
        byte b6 = 1;
        do {
            b5 = (byte) (((b5 & 128) != 0 ? 27 : 0) ^ ((b5 << 1) ^ b5));
            byte b7 = (byte) (b6 ^ (b6 << 1));
            byte b8 = (byte) (b7 ^ (b7 << 2));
            byte b9 = (byte) (b8 ^ (b8 << 4));
            b6 = (byte) (b9 ^ ((b9 & 128) != 0 ? (byte) 9 : (byte) 0));
            bArr = component2;
            i5 = b5 & 255;
            int i6 = b6 & 255;
            bArr[i5] = (byte) (((((b6 ^ 99) ^ ((i6 << 1) | (i6 >> 7))) ^ ((i6 << 2) | (i6 >> 6))) ^ ((i6 << 3) | (i6 >> 5))) ^ ((i6 >> 4) | (i6 << 4)));
        } while (i5 != 1);
        bArr[0] = 99;
        for (int i7 = 0; i7 < 256; i7++) {
            int i8 = component2[i7] & 255;
            getMonetizationNetwork[i8] = (byte) i7;
            int i9 = i7 << 1;
            if (i9 >= 256) {
                i9 ^= 283;
            }
            int i10 = i9 << 1;
            if (i10 >= 256) {
                i10 ^= 283;
            }
            int i11 = i10 << 1;
            if (i11 >= 256) {
                i11 ^= 283;
            }
            int i12 = i11 ^ i7;
            int i13 = ((i9 ^ (i10 ^ i11)) << 24) | (i12 << 16) | ((i12 ^ i10) << 8) | (i12 ^ i9);
            AFAdRevenueData[i8] = i13;
            getRevenue[i8] = (i13 >>> 8) | (i13 << 24);
            getCurrencyIso4217Code[i8] = (i13 >>> 16) | (i13 << 16);
            getMediationNetwork[i8] = (i13 << 8) | (i13 >>> 24);
        }
        areAllFieldsValid[0] = 16777216;
        int i14 = 1;
        for (int i15 = 1; i15 < 10; i15++) {
            i14 <<= 1;
            if (i14 >= 256) {
                i14 ^= 283;
            }
            areAllFieldsValid[i15] = i14 << 24;
        }
    }

    public static byte[][] getMediationNetwork(int i5) {
        byte[][] bArr = new byte[4][];
        for (int i6 = 0; i6 < 4; i6++) {
            int i7 = i5 >>> (i6 << 3);
            bArr[i6] = new byte[]{(byte) (i7 & 3), (byte) ((i7 >> 2) & 3), (byte) ((i7 >> 4) & 3), (byte) ((i7 >> 6) & 3)};
        }
        return bArr;
    }

    static int[] getMonetizationNetwork(byte[] bArr, int i5) throws IllegalArgumentException {
        if (bArr.length != 16) {
            throw new IllegalArgumentException();
        }
        int i6 = 4;
        int i7 = (i5 + 1) * 4;
        int[] iArr = new int[i7];
        int i8 = 0;
        for (int i9 = 0; i9 < 4; i9++) {
            int i10 = i8 + 3;
            int i11 = ((bArr[i8 + 1] & 255) << 16) | (bArr[i8] << 24) | ((bArr[i8 + 2] & 255) << 8);
            i8 += 4;
            iArr[i9] = i11 | (bArr[i10] & 255);
        }
        int i12 = 4;
        int i13 = 0;
        int i14 = 0;
        while (i12 < i7) {
            int i15 = iArr[i12 - 1];
            if (i13 == 0) {
                byte[] bArr2 = component2;
                i15 = ((bArr2[i15 >>> 24] & 255) | (((bArr2[(i15 >>> 16) & Utils.MAX_STRENGTH_VALUE] << 24) | ((bArr2[(i15 >>> 8) & Utils.MAX_STRENGTH_VALUE] & 255) << 16)) | ((bArr2[i15 & Utils.MAX_STRENGTH_VALUE] & 255) << 8))) ^ areAllFieldsValid[i14];
                i14++;
                i13 = 4;
            }
            iArr[i12] = i15 ^ iArr[i12 - 4];
            i12++;
            i13--;
        }
        if (bArr.length != 16) {
            throw new IllegalArgumentException();
        }
        int[] iArr2 = new int[i7];
        int i16 = i5 * 4;
        iArr2[0] = iArr[i16];
        int i17 = 1;
        iArr2[1] = iArr[i16 + 1];
        iArr2[2] = iArr[i16 + 2];
        iArr2[3] = iArr[i16 + 3];
        int i18 = i16 - 4;
        while (i17 < i5) {
            int i19 = iArr[i18];
            int[] iArr3 = AFAdRevenueData;
            byte[] bArr3 = component2;
            int i20 = iArr3[bArr3[i19 >>> 24] & 255];
            int[] iArr4 = getRevenue;
            int i21 = i20 ^ iArr4[bArr3[(i19 >>> 16) & Utils.MAX_STRENGTH_VALUE] & 255];
            int[] iArr5 = getCurrencyIso4217Code;
            int i22 = i21 ^ iArr5[bArr3[(i19 >>> 8) & Utils.MAX_STRENGTH_VALUE] & 255];
            int[] iArr6 = getMediationNetwork;
            iArr2[i6] = iArr6[bArr3[i19 & Utils.MAX_STRENGTH_VALUE] & 255] ^ i22;
            int i23 = iArr[i18 + 1];
            int[] iArr7 = iArr2;
            iArr7[i6 + 1] = ((iArr4[bArr3[(i23 >>> 16) & Utils.MAX_STRENGTH_VALUE] & 255] ^ iArr3[bArr3[i23 >>> 24] & 255]) ^ iArr5[bArr3[(i23 >>> 8) & Utils.MAX_STRENGTH_VALUE] & 255]) ^ iArr6[bArr3[i23 & Utils.MAX_STRENGTH_VALUE] & 255];
            int i24 = iArr[i18 + 2];
            int i25 = i6 + 3;
            iArr7[i6 + 2] = iArr6[bArr3[i24 & Utils.MAX_STRENGTH_VALUE] & 255] ^ ((iArr3[bArr3[i24 >>> 24] & 255] ^ iArr4[bArr3[(i24 >>> 16) & Utils.MAX_STRENGTH_VALUE] & 255]) ^ iArr5[bArr3[(i24 >>> 8) & Utils.MAX_STRENGTH_VALUE] & 255]);
            int i26 = iArr[i18 + 3];
            i6 += 4;
            iArr7[i25] = iArr6[bArr3[i26 & Utils.MAX_STRENGTH_VALUE] & 255] ^ ((iArr3[bArr3[i26 >>> 24] & 255] ^ iArr4[bArr3[(i26 >>> 16) & Utils.MAX_STRENGTH_VALUE] & 255]) ^ iArr5[bArr3[(i26 >>> 8) & Utils.MAX_STRENGTH_VALUE] & 255]);
            i18 -= 4;
            i17++;
            iArr2 = iArr7;
        }
        int[] iArr8 = iArr2;
        iArr8[i6] = iArr[i18];
        iArr8[i6 + 1] = iArr[i18 + 1];
        iArr8[i6 + 2] = iArr[i18 + 2];
        iArr8[i6 + 3] = iArr[i18 + 3];
        return iArr8;
    }
}
