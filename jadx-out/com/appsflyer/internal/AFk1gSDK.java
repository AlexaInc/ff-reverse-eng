package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFk1gSDK {
    public int getCurrencyIso4217Code;
    public int getMediationNetwork;

    public static char[] getCurrencyIso4217Code(long j9, char[] cArr, int i9) {
        int length = cArr.length;
        char[] cArr2 = new char[length];
        int i10 = 0;
        int i11 = 4;
        for (int i12 = 0; i12 < cArr.length; i12++) {
            if (((j9 >>> i12) & 1) == i9 && i10 < 4) {
                cArr2[i10] = cArr[i12];
            } else if (i11 < length) {
                cArr2[i11] = cArr[i12];
                i11++;
            } else {
                cArr2[i10] = cArr[i12];
            }
            i10++;
        }
        return cArr2;
    }
}
