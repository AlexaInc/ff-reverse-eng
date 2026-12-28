package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFf1eSDK {

    interface AFa1tSDK {
        void AFAdRevenueData(java.lang.String str, java.lang.Exception exc);

        void AFAdRevenueData(@androidx.annotation.NonNull java.lang.String str, @androidx.annotation.NonNull java.lang.String str2);
    }

    public final boolean AFAdRevenueData(long j9, @androidx.annotation.NonNull android.content.Context context, @androidx.annotation.NonNull final com.appsflyer.internal.AFf1eSDK.AFa1tSDK aFa1tSDK) {
        try {
            com.appsflyer.lvl.AppsFlyerLVL.checkLicense(j9, context, new com.appsflyer.lvl.AppsFlyerLVL.resultListener() { // from class: com.appsflyer.internal.AFf1eSDK.1
                public final void onLvlFailure(java.lang.Exception exc) {
                    aFa1tSDK.AFAdRevenueData("onLvlFailure with exception", exc);
                }

                public final void onLvlResult(java.lang.String str, java.lang.String str2) {
                    if (str != null && str2 != null) {
                        aFa1tSDK.AFAdRevenueData(str, str2);
                    } else if (str2 == null) {
                        aFa1tSDK.AFAdRevenueData("onLvlResult with error", new java.lang.Exception("AFLVL Invalid signature"));
                    } else {
                        aFa1tSDK.AFAdRevenueData("onLvlResult with error", new java.lang.Exception("AFLVL Invalid signedData"));
                    }
                }
            });
            return true;
        } catch (java.lang.Throwable unused) {
            return false;
        }
    }
}
