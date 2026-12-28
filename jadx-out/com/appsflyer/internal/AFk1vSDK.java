package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFk1vSDK {
    public static void getMonetizationNetwork(int i9, int i10, boolean z9, int i11, int[] iArr, int[][] iArr2, int[] iArr3) {
        if (!z9) {
            getRevenue(iArr);
        }
        int i12 = 0;
        while (i12 < i11) {
            int i13 = i9 ^ iArr[i12];
            int revenue = i10 ^ getRevenue(i13, iArr2);
            i12++;
            i10 = i13;
            i9 = revenue;
        }
        int i14 = i9 ^ iArr[iArr.length - 2];
        int i15 = i10 ^ iArr[iArr.length - 1];
        if (!z9) {
            getRevenue(iArr);
        }
        iArr3[0] = i15;
        iArr3[1] = i14;
    }

    private static void getRevenue(int[] iArr) {
        for (int i9 = 0; i9 < iArr.length / 2; i9++) {
            int i10 = iArr[i9];
            iArr[i9] = iArr[(iArr.length - i9) - 1];
            iArr[(iArr.length - i9) - 1] = i10;
        }
    }

    private static int getRevenue(int i9, int[][] iArr) {
        return ((iArr[0][i9 >>> 24] + iArr[1][(i9 >>> 16) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE]) ^ iArr[2][(i9 >>> 8) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE]) + iArr[3][i9 & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE];
    }
}
