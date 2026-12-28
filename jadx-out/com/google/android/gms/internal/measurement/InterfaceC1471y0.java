package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.y0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public interface InterfaceC1471y0 extends android.os.IInterface {
    void beginAdUnitExposure(java.lang.String str, long j9);

    void clearConditionalUserProperty(java.lang.String str, java.lang.String str2, android.os.Bundle bundle);

    void clearMeasurementEnabled(long j9);

    void endAdUnitExposure(java.lang.String str, long j9);

    void generateEventId(com.google.android.gms.internal.measurement.B0 b02);

    void getAppInstanceId(com.google.android.gms.internal.measurement.B0 b02);

    void getCachedAppInstanceId(com.google.android.gms.internal.measurement.B0 b02);

    void getConditionalUserProperties(java.lang.String str, java.lang.String str2, com.google.android.gms.internal.measurement.B0 b02);

    void getCurrentScreenClass(com.google.android.gms.internal.measurement.B0 b02);

    void getCurrentScreenName(com.google.android.gms.internal.measurement.B0 b02);

    void getGmpAppId(com.google.android.gms.internal.measurement.B0 b02);

    void getMaxUserProperties(java.lang.String str, com.google.android.gms.internal.measurement.B0 b02);

    void getSessionId(com.google.android.gms.internal.measurement.B0 b02);

    void getTestFlag(com.google.android.gms.internal.measurement.B0 b02, int i9);

    void getUserProperties(java.lang.String str, java.lang.String str2, boolean z9, com.google.android.gms.internal.measurement.B0 b02);

    void initForTests(java.util.Map map);

    void initialize(P3.a aVar, com.google.android.gms.internal.measurement.zzdh zzdhVar, long j9);

    void isDataCollectionEnabled(com.google.android.gms.internal.measurement.B0 b02);

    void logEvent(java.lang.String str, java.lang.String str2, android.os.Bundle bundle, boolean z9, boolean z10, long j9);

    void logEventAndBundle(java.lang.String str, java.lang.String str2, android.os.Bundle bundle, com.google.android.gms.internal.measurement.B0 b02, long j9);

    void logHealthData(int i9, java.lang.String str, P3.a aVar, P3.a aVar2, P3.a aVar3);

    void onActivityCreated(P3.a aVar, android.os.Bundle bundle, long j9);

    void onActivityCreatedByScionActivityInfo(com.google.android.gms.internal.measurement.zzdj zzdjVar, android.os.Bundle bundle, long j9);

    void onActivityDestroyed(P3.a aVar, long j9);

    void onActivityDestroyedByScionActivityInfo(com.google.android.gms.internal.measurement.zzdj zzdjVar, long j9);

    void onActivityPaused(P3.a aVar, long j9);

    void onActivityPausedByScionActivityInfo(com.google.android.gms.internal.measurement.zzdj zzdjVar, long j9);

    void onActivityResumed(P3.a aVar, long j9);

    void onActivityResumedByScionActivityInfo(com.google.android.gms.internal.measurement.zzdj zzdjVar, long j9);

    void onActivitySaveInstanceState(P3.a aVar, com.google.android.gms.internal.measurement.B0 b02, long j9);

    void onActivitySaveInstanceStateByScionActivityInfo(com.google.android.gms.internal.measurement.zzdj zzdjVar, com.google.android.gms.internal.measurement.B0 b02, long j9);

    void onActivityStarted(P3.a aVar, long j9);

    void onActivityStartedByScionActivityInfo(com.google.android.gms.internal.measurement.zzdj zzdjVar, long j9);

    void onActivityStopped(P3.a aVar, long j9);

    void onActivityStoppedByScionActivityInfo(com.google.android.gms.internal.measurement.zzdj zzdjVar, long j9);

    void performAction(android.os.Bundle bundle, com.google.android.gms.internal.measurement.B0 b02, long j9);

    void registerOnMeasurementEventListener(com.google.android.gms.internal.measurement.I0 i02);

    void resetAnalyticsData(long j9);

    void retrieveAndUploadBatches(com.google.android.gms.internal.measurement.F0 f02);

    void setConditionalUserProperty(android.os.Bundle bundle, long j9);

    void setConsent(android.os.Bundle bundle, long j9);

    void setConsentThirdParty(android.os.Bundle bundle, long j9);

    void setCurrentScreen(P3.a aVar, java.lang.String str, java.lang.String str2, long j9);

    void setCurrentScreenByScionActivityInfo(com.google.android.gms.internal.measurement.zzdj zzdjVar, java.lang.String str, java.lang.String str2, long j9);

    void setDataCollectionEnabled(boolean z9);

    void setDefaultEventParameters(android.os.Bundle bundle);

    void setEventInterceptor(com.google.android.gms.internal.measurement.I0 i02);

    void setInstanceIdProvider(com.google.android.gms.internal.measurement.K0 k02);

    void setMeasurementEnabled(boolean z9, long j9);

    void setMinimumSessionDuration(long j9);

    void setSessionTimeoutDuration(long j9);

    void setSgtmDebugInfo(android.content.Intent intent);

    void setUserId(java.lang.String str, long j9);

    void setUserProperty(java.lang.String str, java.lang.String str2, P3.a aVar, boolean z9, long j9);

    void unregisterOnMeasurementEventListener(com.google.android.gms.internal.measurement.I0 i02);
}
