package com.google.android.gms.internal.measurement;

import android.content.Intent;
import android.os.Bundle;
import android.os.IInterface;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.measurement.y0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public interface InterfaceC1111y0 extends IInterface {
    void beginAdUnitExposure(String str, long j5);

    void clearConditionalUserProperty(String str, String str2, Bundle bundle);

    void clearMeasurementEnabled(long j5);

    void endAdUnitExposure(String str, long j5);

    void generateEventId(B0 b02);

    void getAppInstanceId(B0 b02);

    void getCachedAppInstanceId(B0 b02);

    void getConditionalUserProperties(String str, String str2, B0 b02);

    void getCurrentScreenClass(B0 b02);

    void getCurrentScreenName(B0 b02);

    void getGmpAppId(B0 b02);

    void getMaxUserProperties(String str, B0 b02);

    void getSessionId(B0 b02);

    void getTestFlag(B0 b02, int i5);

    void getUserProperties(String str, String str2, boolean z5, B0 b02);

    void initForTests(Map map);

    void initialize(P3.a aVar, zzdh zzdhVar, long j5);

    void isDataCollectionEnabled(B0 b02);

    void logEvent(String str, String str2, Bundle bundle, boolean z5, boolean z6, long j5);

    void logEventAndBundle(String str, String str2, Bundle bundle, B0 b02, long j5);

    void logHealthData(int i5, String str, P3.a aVar, P3.a aVar2, P3.a aVar3);

    void onActivityCreated(P3.a aVar, Bundle bundle, long j5);

    void onActivityCreatedByScionActivityInfo(zzdj zzdjVar, Bundle bundle, long j5);

    void onActivityDestroyed(P3.a aVar, long j5);

    void onActivityDestroyedByScionActivityInfo(zzdj zzdjVar, long j5);

    void onActivityPaused(P3.a aVar, long j5);

    void onActivityPausedByScionActivityInfo(zzdj zzdjVar, long j5);

    void onActivityResumed(P3.a aVar, long j5);

    void onActivityResumedByScionActivityInfo(zzdj zzdjVar, long j5);

    void onActivitySaveInstanceState(P3.a aVar, B0 b02, long j5);

    void onActivitySaveInstanceStateByScionActivityInfo(zzdj zzdjVar, B0 b02, long j5);

    void onActivityStarted(P3.a aVar, long j5);

    void onActivityStartedByScionActivityInfo(zzdj zzdjVar, long j5);

    void onActivityStopped(P3.a aVar, long j5);

    void onActivityStoppedByScionActivityInfo(zzdj zzdjVar, long j5);

    void performAction(Bundle bundle, B0 b02, long j5);

    void registerOnMeasurementEventListener(I0 i02);

    void resetAnalyticsData(long j5);

    void retrieveAndUploadBatches(F0 f02);

    void setConditionalUserProperty(Bundle bundle, long j5);

    void setConsent(Bundle bundle, long j5);

    void setConsentThirdParty(Bundle bundle, long j5);

    void setCurrentScreen(P3.a aVar, String str, String str2, long j5);

    void setCurrentScreenByScionActivityInfo(zzdj zzdjVar, String str, String str2, long j5);

    void setDataCollectionEnabled(boolean z5);

    void setDefaultEventParameters(Bundle bundle);

    void setEventInterceptor(I0 i02);

    void setInstanceIdProvider(K0 k02);

    void setMeasurementEnabled(boolean z5, long j5);

    void setMinimumSessionDuration(long j5);

    void setSessionTimeoutDuration(long j5);

    void setSgtmDebugInfo(Intent intent);

    void setUserId(String str, long j5);

    void setUserProperty(String str, String str2, P3.a aVar, boolean z5, long j5);

    void unregisterOnMeasurementEventListener(I0 i02);
}
