package com.appsflyer.internal;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFb1jSDK {

    @org.jetbrains.annotations.NotNull
    public static final com.appsflyer.internal.AFb1jSDK INSTANCE = new com.appsflyer.internal.AFb1jSDK();
    private static java.lang.String getMediationNetwork;

    private AFb1jSDK() {
    }

    public static final synchronized void getCurrencyIso4217Code(@org.jetbrains.annotations.NotNull java.lang.String str, @org.jetbrains.annotations.NotNull com.appsflyer.internal.AFc1oSDK aFc1oSDK) {
        synchronized (com.appsflyer.internal.AFb1jSDK.class) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFc1oSDK, "");
            getMediationNetwork = str;
            aFc1oSDK.getCurrencyIso4217Code("CUSTOM_INSTALL_ID_APPLIED", true);
            aFc1oSDK.AFAdRevenueData("AF_INSTALLATION", str);
        }
    }

    @org.jetbrains.annotations.NotNull
    public static final synchronized java.lang.String getRevenue(@org.jetbrains.annotations.NotNull com.appsflyer.internal.AFc1oSDK aFc1oSDK) {
        java.lang.String str;
        synchronized (com.appsflyer.internal.AFb1jSDK.class) {
            try {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFc1oSDK, "");
                if (getMediationNetwork == null) {
                    java.lang.String monetizationNetwork = aFc1oSDK.getMonetizationNetwork("AF_INSTALLATION", null);
                    if (monetizationNetwork == null) {
                        monetizationNetwork = java.lang.System.currentTimeMillis() + "-" + java.lang.Math.abs(new java.security.SecureRandom().nextLong());
                        aFc1oSDK.AFAdRevenueData("AF_INSTALLATION", monetizationNetwork);
                    }
                    getMediationNetwork = monetizationNetwork;
                }
                str = getMediationNetwork;
                kotlin.jvm.internal.Intrinsics.c(str);
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
