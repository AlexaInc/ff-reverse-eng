package com.appsflyer.internal;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class AFk1oSDK {
    public static void AFAdRevenueData(byte[] bArr, byte b5, long j5) {
        for (int i5 = 0; i5 < bArr.length; i5++) {
            if (((1 << i5) & j5) != 0) {
                bArr[i5] = (byte) (bArr[i5] ^ b5);
            }
        }
    }
}
