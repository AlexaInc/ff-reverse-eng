package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFk1dSDK {
    public int AFAdRevenueData;
    public int getCurrencyIso4217Code;
    public int getMonetizationNetwork;

    public static void AFAdRevenueData(int[] iArr) {
        for (int i9 = 0; i9 < iArr.length / 2; i9++) {
            int i10 = iArr[i9];
            iArr[i9] = iArr[(iArr.length - i9) - 1];
            iArr[(iArr.length - i9) - 1] = i10;
        }
    }

    public static int getCurrencyIso4217Code(int i9) {
        com.appsflyer.internal.AFk1tSDK aFk1tSDK = com.appsflyer.internal.AFk1tSDK.getMediationNetwork;
        int i10 = (i9 >>> 24) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE;
        int i11 = (i9 >>> 16) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE;
        int i12 = (i9 >>> 8) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE;
        int i13 = i9 & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE;
        int[][] iArr = aFk1tSDK.getMonetizationNetwork;
        return ((iArr[0][i10] + iArr[1][i11]) ^ iArr[2][i12]) + iArr[3][i13];
    }
}
