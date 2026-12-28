package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFg1wSDK implements com.appsflyer.internal.AFg1sSDK {
    private static android.content.IntentFilter getMediationNetwork = new android.content.IntentFilter("android.intent.action.BATTERY_CHANGED");

    @Override // com.appsflyer.internal.AFg1sSDK
    @androidx.annotation.NonNull
    public final com.appsflyer.internal.AFg1sSDK.AFa1uSDK AFAdRevenueData(@androidx.annotation.NonNull android.content.Context context) {
        java.lang.String str = null;
        float f9 = 0.0f;
        try {
            android.content.Intent registerReceiver = context.registerReceiver(null, getMediationNetwork);
            if (registerReceiver != null) {
                if (2 == registerReceiver.getIntExtra("status", -1)) {
                    int intExtra = registerReceiver.getIntExtra("plugged", -1);
                    str = intExtra != 1 ? intExtra != 2 ? intExtra != 4 ? "other" : "wireless" : "usb" : "ac";
                } else {
                    str = "no";
                }
                int intExtra2 = registerReceiver.getIntExtra("level", -1);
                int intExtra3 = registerReceiver.getIntExtra("scale", -1);
                if (-1 != intExtra2 && -1 != intExtra3) {
                    f9 = (intExtra2 * 100.0f) / intExtra3;
                }
            }
        } catch (java.lang.Throwable th) {
            com.appsflyer.AFLogger.afErrorLogForExcManagerOnly("Device that failed to register receiver", th);
        }
        return new com.appsflyer.internal.AFg1sSDK.AFa1uSDK(f9, str);
    }
}
