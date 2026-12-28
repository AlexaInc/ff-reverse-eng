package com.appsflyer.internal;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class AFk1gSDK {
    public int getCurrencyIso4217Code;
    public int getMediationNetwork;

    public static char[] getCurrencyIso4217Code(long j5, char[] cArr, int i5) {
        int length = cArr.length;
        char[] cArr2 = new char[length];
        int i6 = 0;
        int i7 = 4;
        for (int i8 = 0; i8 < cArr.length; i8++) {
            if (((j5 >>> i8) & 1) == i5 && i6 < 4) {
                cArr2[i6] = cArr[i8];
            } else if (i7 < length) {
                cArr2[i7] = cArr[i8];
                i7++;
            } else {
                cArr2[i6] = cArr[i8];
            }
            i6++;
        }
        return cArr2;
    }
}
