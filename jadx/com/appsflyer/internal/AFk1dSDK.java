package com.appsflyer.internal;

import com.appff.haptic.base.Utils;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class AFk1dSDK {
    public int AFAdRevenueData;
    public int getCurrencyIso4217Code;
    public int getMonetizationNetwork;

    public static void AFAdRevenueData(int[] iArr) {
        for (int i5 = 0; i5 < iArr.length / 2; i5++) {
            int i6 = iArr[i5];
            iArr[i5] = iArr[(iArr.length - i5) - 1];
            iArr[(iArr.length - i5) - 1] = i6;
        }
    }

    public static int getCurrencyIso4217Code(int i5) {
        AFk1tSDK aFk1tSDK = AFk1tSDK.getMediationNetwork;
        int i6 = (i5 >>> 24) & Utils.MAX_STRENGTH_VALUE;
        int i7 = (i5 >>> 16) & Utils.MAX_STRENGTH_VALUE;
        int i8 = (i5 >>> 8) & Utils.MAX_STRENGTH_VALUE;
        int i9 = i5 & Utils.MAX_STRENGTH_VALUE;
        int[][] iArr = aFk1tSDK.getMonetizationNetwork;
        return ((iArr[0][i6] + iArr[1][i7]) ^ iArr[2][i8]) + iArr[3][i9];
    }
}
