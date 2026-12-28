package com.appsflyer.internal;

import com.appsflyer.migration.AppsFlyerMigrationHelper;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class AFh1sSDK {
    public static final boolean getMonetizationNetwork() {
        try {
            AppsFlyerMigrationHelper appsFlyerMigrationHelper = AppsFlyerMigrationHelper.INSTANCE;
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
