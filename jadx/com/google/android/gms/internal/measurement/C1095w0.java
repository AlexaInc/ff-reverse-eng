package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.measurement.w0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1095w0 extends O implements InterfaceC1111y0 {
    C1095w0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public final void beginAdUnitExposure(String str, long j5) {
        Parcel f5 = f();
        f5.writeString(str);
        f5.writeLong(j5);
        k(23, f5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public final void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        Parcel f5 = f();
        f5.writeString(str);
        f5.writeString(str2);
        Q.d(f5, bundle);
        k(9, f5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public final void endAdUnitExposure(String str, long j5) {
        Parcel f5 = f();
        f5.writeString(str);
        f5.writeLong(j5);
        k(24, f5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public final void generateEventId(B0 b02) {
        Parcel f5 = f();
        Q.e(f5, b02);
        k(22, f5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public final void getAppInstanceId(B0 b02) {
        Parcel f5 = f();
        Q.e(f5, b02);
        k(20, f5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public final void getCachedAppInstanceId(B0 b02) {
        Parcel f5 = f();
        Q.e(f5, b02);
        k(19, f5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public final void getConditionalUserProperties(String str, String str2, B0 b02) {
        Parcel f5 = f();
        f5.writeString(str);
        f5.writeString(str2);
        Q.e(f5, b02);
        k(10, f5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public final void getCurrentScreenClass(B0 b02) {
        Parcel f5 = f();
        Q.e(f5, b02);
        k(17, f5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public final void getCurrentScreenName(B0 b02) {
        Parcel f5 = f();
        Q.e(f5, b02);
        k(16, f5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public final void getGmpAppId(B0 b02) {
        Parcel f5 = f();
        Q.e(f5, b02);
        k(21, f5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public final void getMaxUserProperties(String str, B0 b02) {
        Parcel f5 = f();
        f5.writeString(str);
        Q.e(f5, b02);
        k(6, f5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public final void getSessionId(B0 b02) {
        Parcel f5 = f();
        Q.e(f5, b02);
        k(46, f5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public final void getUserProperties(String str, String str2, boolean z5, B0 b02) {
        Parcel f5 = f();
        f5.writeString(str);
        f5.writeString(str2);
        int i5 = Q.f14436b;
        f5.writeInt(z5 ? 1 : 0);
        Q.e(f5, b02);
        k(5, f5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public final void initialize(P3.a aVar, zzdh zzdhVar, long j5) {
        Parcel f5 = f();
        Q.e(f5, aVar);
        Q.d(f5, zzdhVar);
        f5.writeLong(j5);
        k(1, f5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public final void logEvent(String str, String str2, Bundle bundle, boolean z5, boolean z6, long j5) {
        Parcel f5 = f();
        f5.writeString(str);
        f5.writeString(str2);
        Q.d(f5, bundle);
        f5.writeInt(z5 ? 1 : 0);
        f5.writeInt(z6 ? 1 : 0);
        f5.writeLong(j5);
        k(2, f5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public final void logHealthData(int i5, String str, P3.a aVar, P3.a aVar2, P3.a aVar3) {
        Parcel f5 = f();
        f5.writeInt(5);
        f5.writeString(str);
        Q.e(f5, aVar);
        Q.e(f5, aVar2);
        Q.e(f5, aVar3);
        k(33, f5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public final void onActivityCreatedByScionActivityInfo(zzdj zzdjVar, Bundle bundle, long j5) {
        Parcel f5 = f();
        Q.d(f5, zzdjVar);
        Q.d(f5, bundle);
        f5.writeLong(j5);
        k(53, f5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public final void onActivityDestroyedByScionActivityInfo(zzdj zzdjVar, long j5) {
        Parcel f5 = f();
        Q.d(f5, zzdjVar);
        f5.writeLong(j5);
        k(54, f5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public final void onActivityPausedByScionActivityInfo(zzdj zzdjVar, long j5) {
        Parcel f5 = f();
        Q.d(f5, zzdjVar);
        f5.writeLong(j5);
        k(55, f5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public final void onActivityResumedByScionActivityInfo(zzdj zzdjVar, long j5) {
        Parcel f5 = f();
        Q.d(f5, zzdjVar);
        f5.writeLong(j5);
        k(56, f5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public final void onActivitySaveInstanceStateByScionActivityInfo(zzdj zzdjVar, B0 b02, long j5) {
        Parcel f5 = f();
        Q.d(f5, zzdjVar);
        Q.e(f5, b02);
        f5.writeLong(j5);
        k(57, f5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public final void onActivityStartedByScionActivityInfo(zzdj zzdjVar, long j5) {
        Parcel f5 = f();
        Q.d(f5, zzdjVar);
        f5.writeLong(j5);
        k(51, f5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public final void onActivityStoppedByScionActivityInfo(zzdj zzdjVar, long j5) {
        Parcel f5 = f();
        Q.d(f5, zzdjVar);
        f5.writeLong(j5);
        k(52, f5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public final void registerOnMeasurementEventListener(I0 i02) {
        Parcel f5 = f();
        Q.e(f5, i02);
        k(35, f5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public final void resetAnalyticsData(long j5) {
        Parcel f5 = f();
        f5.writeLong(j5);
        k(12, f5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public final void retrieveAndUploadBatches(F0 f02) {
        Parcel f5 = f();
        Q.e(f5, f02);
        k(58, f5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public final void setConditionalUserProperty(Bundle bundle, long j5) {
        Parcel f5 = f();
        Q.d(f5, bundle);
        f5.writeLong(j5);
        k(8, f5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public final void setConsentThirdParty(Bundle bundle, long j5) {
        Parcel f5 = f();
        Q.d(f5, bundle);
        f5.writeLong(j5);
        k(45, f5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public final void setCurrentScreenByScionActivityInfo(zzdj zzdjVar, String str, String str2, long j5) {
        Parcel f5 = f();
        Q.d(f5, zzdjVar);
        f5.writeString(str);
        f5.writeString(str2);
        f5.writeLong(j5);
        k(50, f5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public final void setDataCollectionEnabled(boolean z5) {
        Parcel f5 = f();
        int i5 = Q.f14436b;
        f5.writeInt(z5 ? 1 : 0);
        k(39, f5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public final void setDefaultEventParameters(Bundle bundle) {
        Parcel f5 = f();
        Q.d(f5, bundle);
        k(42, f5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public final void setMeasurementEnabled(boolean z5, long j5) {
        Parcel f5 = f();
        int i5 = Q.f14436b;
        f5.writeInt(z5 ? 1 : 0);
        f5.writeLong(j5);
        k(11, f5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public final void setSessionTimeoutDuration(long j5) {
        Parcel f5 = f();
        f5.writeLong(j5);
        k(14, f5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public final void setUserId(String str, long j5) {
        Parcel f5 = f();
        f5.writeString(str);
        f5.writeLong(j5);
        k(7, f5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public final void setUserProperty(String str, String str2, P3.a aVar, boolean z5, long j5) {
        Parcel f5 = f();
        f5.writeString(str);
        f5.writeString(str2);
        Q.e(f5, aVar);
        f5.writeInt(z5 ? 1 : 0);
        f5.writeLong(j5);
        k(4, f5);
    }
}
