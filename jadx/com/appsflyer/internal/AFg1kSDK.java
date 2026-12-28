package com.appsflyer.internal;

import android.content.Context;
import android.os.Build;
import com.appsflyer.AFLogger;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class AFg1kSDK {
    public static boolean AFAdRevenueData(Context context) {
        boolean isInstantApp;
        if (Build.VERSION.SDK_INT >= 26) {
            isInstantApp = context.getPackageManager().isInstantApp();
            return isInstantApp;
        }
        try {
            context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
            return true;
        } catch (ClassNotFoundException e5) {
            AFLogger.afErrorLogForExcManagerOnly("InstantAppsRuntime not found", e5, true);
            return false;
        }
    }
}
