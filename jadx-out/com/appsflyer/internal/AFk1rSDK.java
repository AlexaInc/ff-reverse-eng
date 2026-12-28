package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFk1rSDK {
    static long[] AFAdRevenueData(int i9, int i10) {
        long[] jArr = new long[4];
        jArr[0] = (i10 & 4294967295L) | ((i9 & 4294967295L) << 32);
        for (int i11 = 1; i11 < 4; i11++) {
            long j9 = jArr[i11 - 1];
            jArr[i11] = ((j9 ^ (j9 >> 30)) * 1812433253) + i11;
        }
        return jArr;
    }
}
