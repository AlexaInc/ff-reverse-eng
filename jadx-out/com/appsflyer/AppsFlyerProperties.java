package com.appsflyer;

/* loaded from: /home/user/ff_apk/classes.dex */
public class AppsFlyerProperties {
    public static final java.lang.String ADDITIONAL_CUSTOM_DATA = "additionalCustomData";
    public static final java.lang.String AF_STORE_FROM_API = "api_store_value";
    public static final java.lang.String AF_WAITFOR_CUSTOMERID = "waitForCustomerId";
    public static final java.lang.String APP_ID = "appid";
    public static final java.lang.String APP_USER_ID = "AppUserId";
    public static final java.lang.String CHANNEL = "channel";
    public static final java.lang.String COLLECT_ANDROID_ID = "collectAndroidId";
    public static final java.lang.String COLLECT_ANDROID_ID_FORCE_BY_USER = "collectAndroidIdForceByUser";
    public static final java.lang.String COLLECT_FACEBOOK_ATTR_ID = "collectFacebookAttrId";
    public static final java.lang.String COLLECT_IMEI = "collectIMEI";
    public static final java.lang.String COLLECT_IMEI_FORCE_BY_USER = "collectIMEIForceByUser";
    public static final java.lang.String COLLECT_OAID = "collectOAID";
    public static final java.lang.String CURRENCY_CODE = "currencyCode";
    public static final java.lang.String DEVICE_TRACKING_DISABLED = "deviceTrackingDisabled";
    public static final java.lang.String DISABLE_KEYSTORE = "keyPropDisableAFKeystore";
    public static final java.lang.String DISABLE_LOGS_COMPLETELY = "disableLogs";
    public static final java.lang.String DISABLE_NETWORK_DATA = "disableCollectNetworkData";
    public static final java.lang.String DISABLE_OTHER_SDK = "disableOtherSdk";
    public static final java.lang.String DPM = "disableProxy";
    public static final java.lang.String EMAIL_CRYPT_TYPE = "userEmailsCryptType";
    public static final java.lang.String ENABLE_GPS_FALLBACK = "enableGpsFallback";
    public static final java.lang.String ENABLE_TCF_DATA_COLLECTION = "enableTCFDataCollection";
    public static final java.lang.String EXTENSION = "sdkExtension";
    public static final java.lang.String HTTP_CACHE = "http_cache";
    public static final java.lang.String IS_UPDATE = "IS_UPDATE";
    public static final java.lang.String LAUNCH_PROTECT_ENABLED = "launchProtectEnabled";
    public static final java.lang.String NEW_REFERRER_SENT = "newGPReferrerSent";
    public static final java.lang.String ONELINK_DOMAIN = "onelinkDomain";
    public static final java.lang.String ONELINK_ID = "oneLinkSlug";
    public static final java.lang.String ONELINK_SCHEME = "onelinkScheme";
    public static final java.lang.String ONELINK_VERSION = "onelinkVersion";
    public static final java.lang.String USER_EMAILS = "userEmails";
    public static com.appsflyer.AppsFlyerProperties instance;
    public java.lang.String AFAdRevenueData;
    public boolean getRevenue;
    private final java.util.Map<java.lang.String, java.lang.Object> getMonetizationNetwork = new java.util.HashMap();
    private boolean getMediationNetwork = false;

    public enum EmailsCryptType {
        NONE(0),
        SHA256(3);

        private final int getRevenue;

        EmailsCryptType(int i9) {
            this.getRevenue = i9;
        }

        public final int getValue() {
            return this.getRevenue;
        }
    }

    public static com.appsflyer.AppsFlyerProperties getInstance() {
        if (instance == null) {
            instance = new com.appsflyer.AppsFlyerProperties();
        }
        return instance;
    }

    private boolean getRevenue() {
        return this.getMediationNetwork;
    }

    public final boolean AFAdRevenueData() {
        return this.getRevenue;
    }

    public boolean getBoolean(java.lang.String str, boolean z9) {
        java.lang.String string = getString(str);
        return string == null ? z9 : java.lang.Boolean.parseBoolean(string);
    }

    public int getInt(java.lang.String str, int i9) {
        java.lang.String string = getString(str);
        return string == null ? i9 : java.lang.Integer.parseInt(string);
    }

    public int getLogLevel() {
        return getInt("logLevel", com.appsflyer.AFLogger.LogLevel.NONE.getLevel());
    }

    public long getLong(java.lang.String str, long j9) {
        java.lang.String string = getString(str);
        return string == null ? j9 : java.lang.Long.parseLong(string);
    }

    public java.lang.String getReferrer(com.appsflyer.internal.AFc1oSDK aFc1oSDK) {
        java.lang.String str = this.AFAdRevenueData;
        return str != null ? str : getString("AF_REFERRER") != null ? getString("AF_REFERRER") : aFc1oSDK.getMonetizationNetwork("referrer", null);
    }

    public synchronized java.lang.String getString(java.lang.String str) {
        return (java.lang.String) this.getMonetizationNetwork.get(str);
    }

    public boolean isEnableLog() {
        return getLogLevel() > com.appsflyer.AFLogger.LogLevel.NONE.getLevel();
    }

    public boolean isLogsDisabledCompletely() {
        return getBoolean(DISABLE_LOGS_COMPLETELY, false);
    }

    public boolean isOtherSdkStringDisabled() {
        return getBoolean(DISABLE_OTHER_SDK, false);
    }

    public synchronized void loadProperties(com.appsflyer.internal.AFc1oSDK aFc1oSDK) {
        try {
            if (getRevenue()) {
                return;
            }
            java.lang.String monetizationNetwork = aFc1oSDK.getMonetizationNetwork("savedProperties", null);
            if (monetizationNetwork != null) {
                com.appsflyer.AFLogger.afDebugLog("Loading properties..");
                try {
                    org.json.JSONObject jSONObject = new org.json.JSONObject(monetizationNetwork);
                    java.util.Iterator<java.lang.String> keys = jSONObject.keys();
                    while (keys.hasNext()) {
                        java.lang.String next = keys.next();
                        if (this.getMonetizationNetwork.get(next) == null) {
                            this.getMonetizationNetwork.put(next, jSONObject.getString(next));
                        }
                    }
                    java.lang.String[] strArr = {"AppsFlyerKey", "custom_host", "custom_host_prefix", "advertiserIdEnabled", "advertiserId"};
                    for (int i9 = 0; i9 < 5; i9++) {
                        this.getMonetizationNetwork.remove(strArr[i9]);
                    }
                    saveProperties(aFc1oSDK);
                    this.getMediationNetwork = true;
                } catch (org.json.JSONException e9) {
                    com.appsflyer.AFLogger.afErrorLog("Failed loading properties", e9);
                }
                java.lang.StringBuilder sb = new java.lang.StringBuilder("Done loading properties: ");
                sb.append(this.getMediationNetwork);
                com.appsflyer.AFLogger.afDebugLog(sb.toString());
            }
        } catch (java.lang.Throwable th) {
            throw th;
        }
    }

    public synchronized void remove(java.lang.String str) {
        this.getMonetizationNetwork.remove(str);
    }

    public synchronized void saveProperties(com.appsflyer.internal.AFc1oSDK aFc1oSDK) {
        this.getMonetizationNetwork.remove("AppsFlyerKey");
        aFc1oSDK.AFAdRevenueData("savedProperties", new org.json.JSONObject(this.getMonetizationNetwork).toString());
    }

    public synchronized void set(java.lang.String str, java.lang.String str2) {
        this.getMonetizationNetwork.put(str, str2);
    }

    public synchronized void setCustomData(java.lang.String str) {
        this.getMonetizationNetwork.put(ADDITIONAL_CUSTOM_DATA, str);
    }

    public synchronized void setUserEmails(java.lang.String str) {
        this.getMonetizationNetwork.put(USER_EMAILS, str);
    }

    public synchronized void set(java.lang.String str, java.lang.String[] strArr) {
        this.getMonetizationNetwork.put(str, strArr);
    }

    public synchronized void set(java.lang.String str, int i9) {
        this.getMonetizationNetwork.put(str, java.lang.Integer.toString(i9));
    }

    public synchronized void set(java.lang.String str, long j9) {
        this.getMonetizationNetwork.put(str, java.lang.Long.toString(j9));
    }

    public synchronized void set(java.lang.String str, boolean z9) {
        this.getMonetizationNetwork.put(str, java.lang.Boolean.toString(z9));
    }
}
