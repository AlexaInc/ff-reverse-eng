package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFg1zSDK implements com.appsflyer.internal.AFf1bSDK {

    @org.jetbrains.annotations.NotNull
    private final android.content.Context getMediationNetwork;

    @org.jetbrains.annotations.NotNull
    private final com.appsflyer.AppsFlyerProperties getRevenue;

    public AFg1zSDK(@org.jetbrains.annotations.NotNull android.content.Context context, @org.jetbrains.annotations.NotNull com.appsflyer.AppsFlyerProperties appsFlyerProperties) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(appsFlyerProperties, "");
        this.getMediationNetwork = context;
        this.getRevenue = appsFlyerProperties;
    }

    @Override // com.appsflyer.internal.AFf1bSDK
    public final com.appsflyer.internal.AFg1ySDK getCurrencyIso4217Code() {
        java.lang.String string;
        if (!java.lang.Boolean.parseBoolean(this.getRevenue.getString(com.appsflyer.AppsFlyerProperties.ENABLE_TCF_DATA_COLLECTION))) {
            return null;
        }
        try {
            android.content.SharedPreferences defaultSharedPreferences = android.preference.PreferenceManager.getDefaultSharedPreferences(this.getMediationNetwork);
            int i9 = defaultSharedPreferences.getInt("IABTCF_gdprApplies", -1);
            int i10 = defaultSharedPreferences.getInt("IABTCF_CmpSdkID", -1);
            int i11 = defaultSharedPreferences.getInt("IABTCF_PolicyVersion", -1);
            int i12 = defaultSharedPreferences.getInt("IABTCF_CmpSdkVersion", -1);
            java.lang.String str = "";
            if (i9 == 1 && (string = defaultSharedPreferences.getString("IABTCF_TCString", "")) != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "");
                str = string;
            }
            return new com.appsflyer.internal.AFg1ySDK(i11, i9, i10, i12, str);
        } catch (java.lang.Exception e9) {
            com.appsflyer.internal.AFh1ySDK.e$default(com.appsflyer.AFLogger.INSTANCE, com.appsflyer.internal.AFg1cSDK.DMA, "TCF data collection exception", e9, false, false, false, false, 120, null);
            return null;
        }
    }
}
