package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFb1kSDK {
    public static java.lang.Boolean getMediationNetwork;
    public static java.lang.String getRevenue;

    /* JADX WARN: Removed duplicated region for block: B:11:0x005c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.appsflyer.internal.AFb1mSDK getCurrencyIso4217Code(android.content.Context r5) {
        /*
            com.appsflyer.AppsFlyerProperties r0 = com.appsflyer.AppsFlyerProperties.getInstance()
            java.lang.String r1 = com.appsflyer.internal.AFb1kSDK.getRevenue
            r2 = 1
            if (r1 == 0) goto Lb
            r3 = 1
            goto Lc
        Lb:
            r3 = 0
        Lc:
            r4 = 0
            if (r3 == 0) goto L11
        Lf:
            r5 = r4
            goto L4e
        L11:
            java.lang.Boolean r1 = com.appsflyer.internal.AFb1kSDK.getMediationNetwork
            if (r1 == 0) goto L1b
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L27
        L1b:
            java.lang.Boolean r1 = com.appsflyer.internal.AFb1kSDK.getMediationNetwork
            if (r1 != 0) goto L4c
            java.lang.String r1 = "collectOAID"
            boolean r1 = r0.getBoolean(r1, r2)
            if (r1 == 0) goto L4c
        L27:
            com.appsflyer.oaid.OaidClient r1 = new com.appsflyer.oaid.OaidClient     // Catch: java.lang.Throwable -> L45
            r1.<init>(r5)     // Catch: java.lang.Throwable -> L45
            boolean r5 = r0.isEnableLog()     // Catch: java.lang.Throwable -> L45
            r1.setLogging(r5)     // Catch: java.lang.Throwable -> L45
            com.appsflyer.oaid.OaidClient$Info r5 = r1.fetch()     // Catch: java.lang.Throwable -> L45
            if (r5 == 0) goto L4c
            java.lang.String r0 = r5.getId()     // Catch: java.lang.Throwable -> L45
            java.lang.Boolean r5 = r5.getLat()     // Catch: java.lang.Throwable -> L43
            r1 = r0
            goto L4e
        L43:
            r1 = r0
            goto L46
        L45:
            r1 = r4
        L46:
            java.lang.String r5 = "No OAID library"
            com.appsflyer.AFLogger.afDebugLog(r5)
            goto Lf
        L4c:
            r5 = r4
            r1 = r5
        L4e:
            if (r1 == 0) goto L5c
            com.appsflyer.internal.AFb1mSDK r0 = new com.appsflyer.internal.AFb1mSDK
            r0.<init>(r1, r5)
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r3)
            r0.getMediationNetwork = r5
            return r0
        L5c:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFb1kSDK.getCurrencyIso4217Code(android.content.Context):com.appsflyer.internal.AFb1mSDK");
    }

    private static boolean getMonetizationNetwork() {
        java.lang.Boolean bool = getMediationNetwork;
        return bool == null || bool.booleanValue();
    }

    public static com.appsflyer.internal.AFb1mSDK l_(android.content.ContentResolver contentResolver) {
        java.lang.String str;
        if (!getMonetizationNetwork() || contentResolver == null || com.appsflyer.AppsFlyerProperties.getInstance().getString("amazon_aid") != null || !"Amazon".equals(android.os.Build.MANUFACTURER)) {
            return null;
        }
        int i9 = android.provider.Settings.Secure.getInt(contentResolver, "limit_ad_tracking", 2);
        if (i9 == 0) {
            return new com.appsflyer.internal.AFb1mSDK(android.provider.Settings.Secure.getString(contentResolver, "advertising_id"), java.lang.Boolean.FALSE);
        }
        if (i9 == 2) {
            return null;
        }
        try {
            str = android.provider.Settings.Secure.getString(contentResolver, "advertising_id");
        } catch (java.lang.Throwable th) {
            com.appsflyer.AFLogger.afErrorLog("Couldn't fetch Amazon Advertising ID (Ad-Tracking is limited!)", th);
            str = "";
        }
        return new com.appsflyer.internal.AFb1mSDK(str, java.lang.Boolean.TRUE);
    }
}
