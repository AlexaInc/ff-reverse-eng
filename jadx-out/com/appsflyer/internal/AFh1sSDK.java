package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFh1sSDK {
    public static final boolean getMonetizationNetwork() {
        try {
            com.appsflyer.migration.AppsFlyerMigrationHelper appsFlyerMigrationHelper = com.appsflyer.migration.AppsFlyerMigrationHelper.INSTANCE;
            return true;
        } catch (java.lang.Throwable unused) {
            return false;
        }
    }
}
