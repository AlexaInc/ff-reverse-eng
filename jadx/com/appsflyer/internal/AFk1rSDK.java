package com.appsflyer.internal;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class AFk1rSDK {
    static long[] AFAdRevenueData(int i5, int i6) {
        long[] jArr = new long[4];
        jArr[0] = (i6 & 4294967295L) | ((i5 & 4294967295L) << 32);
        for (int i7 = 1; i7 < 4; i7++) {
            long j5 = jArr[i7 - 1];
            jArr[i7] = ((j5 ^ (j5 >> 30)) * 1812433253) + i7;
        }
        return jArr;
    }
}
