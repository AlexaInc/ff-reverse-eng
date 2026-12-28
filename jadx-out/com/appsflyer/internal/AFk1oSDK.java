package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public class AFk1oSDK {
    public static void AFAdRevenueData(byte[] bArr, byte b9, long j9) {
        for (int i9 = 0; i9 < bArr.length; i9++) {
            if (((1 << i9) & j9) != 0) {
                bArr[i9] = (byte) (bArr[i9] ^ b9);
            }
        }
    }
}
