package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFc1pSDK {
    private static java.lang.String getCurrencyIso4217Code = "356";
    public final com.appsflyer.internal.AFc1eSDK AFAdRevenueData;
    private final java.util.concurrent.Executor areAllFieldsValid;
    private android.content.pm.PackageInfo component3;
    public final com.appsflyer.internal.AFc1oSDK getMonetizationNetwork;
    public final com.appsflyer.internal.AFc1gSDK getRevenue;
    private android.os.Bundle component2 = null;
    public java.lang.String getMediationNetwork = "";

    public AFc1pSDK(com.appsflyer.internal.AFc1gSDK aFc1gSDK, com.appsflyer.internal.AFc1oSDK aFc1oSDK, com.appsflyer.internal.AFc1eSDK aFc1eSDK, java.util.concurrent.Executor executor) {
        this.getRevenue = aFc1gSDK;
        this.getMonetizationNetwork = aFc1oSDK;
        this.AFAdRevenueData = aFc1eSDK;
        this.areAllFieldsValid = executor;
    }

    public static java.lang.String AFAdRevenueData() {
        return java.lang.String.valueOf(android.os.Build.VERSION.SDK_INT);
    }

    public static java.lang.String component2() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder("version: 6.17.3 (build ");
        sb.append(getCurrencyIso4217Code);
        sb.append(")");
        return sb.toString();
    }

    @androidx.annotation.NonNull
    public static java.lang.String getCurrencyIso4217Code() {
        return "6.17.3";
    }

    @androidx.annotation.NonNull
    public static java.lang.String getMonetizationNetwork() {
        return java.util.UUID.randomUUID().toString();
    }

    public static java.lang.String getRevenue() {
        return com.appsflyer.AppsFlyerProperties.getInstance().getString(com.appsflyer.AppsFlyerProperties.APP_USER_ID);
    }

    public final java.lang.String areAllFieldsValid() {
        java.lang.String string = com.appsflyer.AppsFlyerProperties.getInstance().getString(com.appsflyer.AppsFlyerProperties.CHANNEL);
        if (string == null) {
            string = getMonetizationNetwork("CHANNEL");
        }
        if (string == null || !string.equals("")) {
            return string;
        }
        return null;
    }

    public final boolean component1() {
        return !this.AFAdRevenueData.getRevenue();
    }

    public final java.lang.String component4() {
        com.appsflyer.internal.AFh1pSDK aFh1pSDK = this.AFAdRevenueData.component2;
        com.appsflyer.internal.AFb1mSDK aFb1mSDK = aFh1pSDK != null ? new com.appsflyer.internal.AFb1mSDK(aFh1pSDK.getRevenue, aFh1pSDK.getMonetizationNetwork) : null;
        if (aFb1mSDK != null) {
            return aFb1mSDK.getCurrencyIso4217Code;
        }
        return null;
    }

    @android.annotation.SuppressLint({"DiscouragedApi"})
    public final java.lang.String getMediationNetwork(java.lang.String str) {
        try {
            int identifier = this.getRevenue.getRevenue.getResources().getIdentifier(str, "string", this.getRevenue.getRevenue.getPackageName());
            if (identifier != 0) {
                return this.getRevenue.getRevenue.getString(identifier);
            }
            return null;
        } catch (android.content.res.Resources.NotFoundException e9) {
            java.lang.StringBuilder sb = new java.lang.StringBuilder("Could not load string resource!");
            sb.append(e9.getMessage());
            com.appsflyer.AFLogger.afErrorLog(sb.toString(), e9);
            return null;
        }
    }

    @androidx.annotation.NonNull
    public final android.content.pm.PackageInfo n_() {
        android.content.pm.PackageManager.PackageInfoFlags of;
        android.content.pm.PackageInfo packageInfo;
        if (this.component3 == null) {
            try {
                if (android.os.Build.VERSION.SDK_INT >= 33) {
                    android.content.pm.PackageManager packageManager = this.getRevenue.getRevenue.getPackageManager();
                    java.lang.String packageName = this.getRevenue.getRevenue.getPackageName();
                    of = android.content.pm.PackageManager.PackageInfoFlags.of(0L);
                    packageInfo = packageManager.getPackageInfo(packageName, of);
                    this.component3 = packageInfo;
                } else {
                    this.component3 = this.getRevenue.getRevenue.getPackageManager().getPackageInfo(this.getRevenue.getRevenue.getPackageName(), 0);
                }
            } catch (android.content.pm.PackageManager.NameNotFoundException e9) {
                com.appsflyer.AFLogger.INSTANCE.e(com.appsflyer.internal.AFg1cSDK.GENERAL, "Exception while trying fo get PackageInfo", e9, false, false, true, false);
            }
        }
        return this.component3;
    }

    public final java.lang.String getMonetizationNetwork(java.lang.String str) {
        java.lang.Object obj;
        try {
            if (this.component2 == null) {
                this.component2 = ((android.content.pm.PackageItemInfo) this.getRevenue.getRevenue.getPackageManager().getApplicationInfo(this.getRevenue.getRevenue.getPackageName(), 128)).metaData;
            }
            android.os.Bundle bundle = this.component2;
            if (bundle == null || (obj = bundle.get(str)) == null) {
                return null;
            }
            return obj.toString();
        } catch (java.lang.Throwable th) {
            java.lang.StringBuilder sb = new java.lang.StringBuilder("Could not load manifest metadata!");
            sb.append(th.getMessage());
            com.appsflyer.AFLogger.afErrorLog(sb.toString(), th);
            return null;
        }
    }

    public final boolean getRevenue(java.lang.String str) {
        java.lang.String monetizationNetwork = getMonetizationNetwork(str);
        if (monetizationNetwork != null) {
            return java.lang.Boolean.parseBoolean(monetizationNetwork);
        }
        return false;
    }

    public final java.lang.String getRevenue(android.content.Context context) {
        try {
            return new com.appsflyer.internal.AFb1iSDK(context, this.areAllFieldsValid).getMonetizationNetwork();
        } catch (java.lang.Throwable th) {
            com.appsflyer.AFLogger.INSTANCE.e(com.appsflyer.internal.AFg1cSDK.PUBLIC_API, "Exception while collecting facebook's attribution ID. ", th, true, false, false);
            return null;
        }
    }

    public final boolean getMediationNetwork(android.content.Context context) {
        try {
        } catch (android.content.pm.PackageManager.NameNotFoundException e9) {
            com.appsflyer.AFLogger.INSTANCE.e(com.appsflyer.internal.AFg1cSDK.PUBLIC_API, "Could not check if app is pre installed", e9);
        }
        return (this.getRevenue.getRevenue.getPackageManager().getApplicationInfo(context.getPackageName(), 0).flags & 1) != 0;
    }
}
