package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFg1kSDK {
    public static boolean AFAdRevenueData(android.content.Context context) {
        boolean isInstantApp;
        if (android.os.Build.VERSION.SDK_INT >= 26) {
            isInstantApp = context.getPackageManager().isInstantApp();
            return isInstantApp;
        }
        try {
            context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
            return true;
        } catch (java.lang.ClassNotFoundException e9) {
            com.appsflyer.AFLogger.afErrorLogForExcManagerOnly("InstantAppsRuntime not found", e9, true);
            return false;
        }
    }
}
