package com.appsflyer;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AppsFlyerLib {
    public static com.appsflyer.AppsFlyerLib getInstance() {
        return com.appsflyer.internal.AFa1uSDK.getMonetizationNetwork();
    }

    public abstract void addPushNotificationDeepLinkPath(java.lang.String... strArr);

    public abstract void anonymizeUser(boolean z9);

    public abstract void appendParametersToDeepLinkingURL(java.lang.String str, java.util.Map<java.lang.String, java.lang.String> map);

    public abstract void disableAppSetId();

    public abstract void enableFacebookDeferredApplinks(boolean z9);

    public abstract void enableTCFDataCollection(boolean z9);

    public abstract java.lang.String getAppsFlyerUID(@androidx.annotation.NonNull android.content.Context context);

    public abstract java.lang.String getAttributionId(android.content.Context context);

    public abstract java.lang.String getHostName();

    public abstract java.lang.String getHostPrefix();

    public abstract java.lang.String getOutOfStore(android.content.Context context);

    public abstract java.lang.String getSdkVersion();

    public abstract com.appsflyer.AppsFlyerLib init(@androidx.annotation.NonNull java.lang.String str, com.appsflyer.AppsFlyerConversionListener appsFlyerConversionListener, @androidx.annotation.NonNull android.content.Context context);

    public abstract boolean isPreInstalledApp(android.content.Context context);

    public abstract boolean isStopped();

    public abstract void logAdRevenue(@androidx.annotation.NonNull com.appsflyer.AFAdRevenueData aFAdRevenueData, java.util.Map<java.lang.String, java.lang.Object> map);

    public abstract void logEvent(android.content.Context context, java.lang.String str, java.util.Map<java.lang.String, java.lang.Object> map);

    public abstract void logEvent(@androidx.annotation.NonNull android.content.Context context, java.lang.String str, java.util.Map<java.lang.String, java.lang.Object> map, com.appsflyer.attribution.AppsFlyerRequestListener appsFlyerRequestListener);

    public abstract void logLocation(android.content.Context context, double d9, double d10);

    public abstract void logSession(android.content.Context context);

    public abstract void onPause(android.content.Context context);

    @java.lang.Deprecated
    public abstract void performOnAppAttribution(@androidx.annotation.NonNull android.content.Context context, @androidx.annotation.NonNull java.net.URI uri);

    public abstract void performOnDeepLinking(@androidx.annotation.NonNull android.content.Intent intent, @androidx.annotation.NonNull android.content.Context context);

    public abstract void registerConversionListener(android.content.Context context, com.appsflyer.AppsFlyerConversionListener appsFlyerConversionListener);

    public abstract void registerValidatorListener(android.content.Context context, com.appsflyer.AppsFlyerInAppPurchaseValidatorListener appsFlyerInAppPurchaseValidatorListener);

    public abstract void sendInAppPurchaseData(android.content.Context context, java.util.Map<java.lang.String, java.lang.Object> map, com.appsflyer.PurchaseHandler.PurchaseValidationCallback purchaseValidationCallback);

    public abstract void sendPurchaseData(android.content.Context context, java.util.Map<java.lang.String, java.lang.Object> map, com.appsflyer.PurchaseHandler.PurchaseValidationCallback purchaseValidationCallback);

    public abstract void sendPushNotificationData(android.app.Activity activity);

    public abstract void setAdditionalData(java.util.Map<java.lang.String, java.lang.Object> map);

    public abstract void setAndroidIdData(java.lang.String str);

    public abstract void setAppId(java.lang.String str);

    public abstract void setAppInviteOneLink(java.lang.String str);

    public abstract void setCollectAndroidID(boolean z9);

    public abstract void setCollectIMEI(boolean z9);

    @java.lang.Deprecated
    public abstract void setCollectOaid(boolean z9);

    public abstract void setConsentData(@androidx.annotation.NonNull com.appsflyer.AppsFlyerConsent appsFlyerConsent);

    public abstract void setCurrencyCode(java.lang.String str);

    public abstract void setCustomerIdAndLogSession(java.lang.String str, @androidx.annotation.NonNull android.content.Context context);

    public abstract void setCustomerUserId(java.lang.String str);

    public abstract void setDebugLog(boolean z9);

    public abstract void setDisableAdvertisingIdentifiers(boolean z9);

    public abstract void setDisableNetworkData(boolean z9);

    public abstract void setExtension(java.lang.String str);

    public abstract void setHost(java.lang.String str, @androidx.annotation.NonNull java.lang.String str2);

    public abstract void setImeiData(java.lang.String str);

    public abstract void setInstallId(@androidx.annotation.NonNull java.lang.String str);

    public abstract void setIsUpdate(boolean z9);

    public abstract void setLogLevel(com.appsflyer.AFLogger.LogLevel logLevel);

    public abstract void setMinTimeBetweenSessions(int i9);

    public abstract void setOaidData(java.lang.String str);

    public abstract void setOneLinkCustomDomain(java.lang.String... strArr);

    public abstract void setOutOfStore(java.lang.String str);

    public abstract void setPartnerData(@androidx.annotation.NonNull java.lang.String str, java.util.Map<java.lang.String, java.lang.Object> map);

    public abstract void setPhoneNumber(java.lang.String str);

    public abstract void setPluginInfo(@androidx.annotation.NonNull com.appsflyer.internal.platform_extension.PluginInfo pluginInfo);

    public abstract void setPreinstallAttribution(java.lang.String str, java.lang.String str2, java.lang.String str3);

    public abstract void setResolveDeepLinkURLs(java.lang.String... strArr);

    @java.lang.Deprecated
    public abstract void setSharingFilter(@androidx.annotation.NonNull java.lang.String... strArr);

    @java.lang.Deprecated
    public abstract void setSharingFilterForAllPartners();

    public abstract void setSharingFilterForPartners(java.lang.String... strArr);

    public abstract void setUserEmails(com.appsflyer.AppsFlyerProperties.EmailsCryptType emailsCryptType, java.lang.String... strArr);

    public abstract void setUserEmails(java.lang.String... strArr);

    public abstract void start(@androidx.annotation.NonNull android.content.Context context);

    public abstract void start(@androidx.annotation.NonNull android.content.Context context, java.lang.String str);

    public abstract void start(@androidx.annotation.NonNull android.content.Context context, java.lang.String str, com.appsflyer.attribution.AppsFlyerRequestListener appsFlyerRequestListener);

    public abstract void stop(boolean z9, android.content.Context context);

    public abstract void subscribeForDeepLink(com.appsflyer.deeplink.DeepLinkListener deepLinkListener);

    public abstract void subscribeForDeepLink(com.appsflyer.deeplink.DeepLinkListener deepLinkListener, long j9);

    public abstract void unregisterConversionListener();

    public abstract void updateServerUninstallToken(android.content.Context context, java.lang.String str);

    public abstract void validateAndLogInAppPurchase(android.content.Context context, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, java.util.Map<java.lang.String, java.lang.String> map);

    public abstract void validateAndLogInAppPurchase(@androidx.annotation.NonNull com.appsflyer.AFPurchaseDetails aFPurchaseDetails, java.util.Map<java.lang.String, java.lang.String> map, com.appsflyer.AppsFlyerInAppPurchaseValidationCallback appsFlyerInAppPurchaseValidationCallback);

    public abstract void waitForCustomerUserId(boolean z9);
}
