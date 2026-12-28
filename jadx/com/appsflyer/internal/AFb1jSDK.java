package com.appsflyer.internal;

import java.security.SecureRandom;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class AFb1jSDK {

    @NotNull
    public static final AFb1jSDK INSTANCE = new AFb1jSDK();
    private static String getMediationNetwork;

    private AFb1jSDK() {
    }

    public static final synchronized void getCurrencyIso4217Code(@NotNull String str, @NotNull AFc1oSDK aFc1oSDK) {
        synchronized (AFb1jSDK.class) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(aFc1oSDK, "");
            getMediationNetwork = str;
            aFc1oSDK.getCurrencyIso4217Code("CUSTOM_INSTALL_ID_APPLIED", true);
            aFc1oSDK.AFAdRevenueData("AF_INSTALLATION", str);
        }
    }

    @NotNull
    public static final synchronized String getRevenue(@NotNull AFc1oSDK aFc1oSDK) {
        String str;
        synchronized (AFb1jSDK.class) {
            try {
                Intrinsics.checkNotNullParameter(aFc1oSDK, "");
                if (getMediationNetwork == null) {
                    String monetizationNetwork = aFc1oSDK.getMonetizationNetwork("AF_INSTALLATION", null);
                    if (monetizationNetwork == null) {
                        monetizationNetwork = System.currentTimeMillis() + "-" + Math.abs(new SecureRandom().nextLong());
                        aFc1oSDK.AFAdRevenueData("AF_INSTALLATION", monetizationNetwork);
                    }
                    getMediationNetwork = monetizationNetwork;
                }
                str = getMediationNetwork;
                Intrinsics.c(str);
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
