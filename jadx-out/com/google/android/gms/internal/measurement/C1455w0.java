package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.w0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1455w0 extends com.google.android.gms.internal.measurement.O implements com.google.android.gms.internal.measurement.InterfaceC1471y0 {
    C1455w0(android.os.IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1471y0
    public final void beginAdUnitExposure(java.lang.String str, long j9) {
        android.os.Parcel f9 = f();
        f9.writeString(str);
        f9.writeLong(j9);
        k(23, f9);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1471y0
    public final void clearConditionalUserProperty(java.lang.String str, java.lang.String str2, android.os.Bundle bundle) {
        android.os.Parcel f9 = f();
        f9.writeString(str);
        f9.writeString(str2);
        com.google.android.gms.internal.measurement.Q.d(f9, bundle);
        k(9, f9);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1471y0
    public final void endAdUnitExposure(java.lang.String str, long j9) {
        android.os.Parcel f9 = f();
        f9.writeString(str);
        f9.writeLong(j9);
        k(24, f9);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1471y0
    public final void generateEventId(com.google.android.gms.internal.measurement.B0 b02) {
        android.os.Parcel f9 = f();
        com.google.android.gms.internal.measurement.Q.e(f9, b02);
        k(22, f9);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1471y0
    public final void getAppInstanceId(com.google.android.gms.internal.measurement.B0 b02) {
        android.os.Parcel f9 = f();
        com.google.android.gms.internal.measurement.Q.e(f9, b02);
        k(20, f9);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1471y0
    public final void getCachedAppInstanceId(com.google.android.gms.internal.measurement.B0 b02) {
        android.os.Parcel f9 = f();
        com.google.android.gms.internal.measurement.Q.e(f9, b02);
        k(19, f9);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1471y0
    public final void getConditionalUserProperties(java.lang.String str, java.lang.String str2, com.google.android.gms.internal.measurement.B0 b02) {
        android.os.Parcel f9 = f();
        f9.writeString(str);
        f9.writeString(str2);
        com.google.android.gms.internal.measurement.Q.e(f9, b02);
        k(10, f9);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1471y0
    public final void getCurrentScreenClass(com.google.android.gms.internal.measurement.B0 b02) {
        android.os.Parcel f9 = f();
        com.google.android.gms.internal.measurement.Q.e(f9, b02);
        k(17, f9);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1471y0
    public final void getCurrentScreenName(com.google.android.gms.internal.measurement.B0 b02) {
        android.os.Parcel f9 = f();
        com.google.android.gms.internal.measurement.Q.e(f9, b02);
        k(16, f9);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1471y0
    public final void getGmpAppId(com.google.android.gms.internal.measurement.B0 b02) {
        android.os.Parcel f9 = f();
        com.google.android.gms.internal.measurement.Q.e(f9, b02);
        k(21, f9);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1471y0
    public final void getMaxUserProperties(java.lang.String str, com.google.android.gms.internal.measurement.B0 b02) {
        android.os.Parcel f9 = f();
        f9.writeString(str);
        com.google.android.gms.internal.measurement.Q.e(f9, b02);
        k(6, f9);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1471y0
    public final void getSessionId(com.google.android.gms.internal.measurement.B0 b02) {
        android.os.Parcel f9 = f();
        com.google.android.gms.internal.measurement.Q.e(f9, b02);
        k(46, f9);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1471y0
    public final void getUserProperties(java.lang.String str, java.lang.String str2, boolean z9, com.google.android.gms.internal.measurement.B0 b02) {
        android.os.Parcel f9 = f();
        f9.writeString(str);
        f9.writeString(str2);
        int i9 = com.google.android.gms.internal.measurement.Q.f17519b;
        f9.writeInt(z9 ? 1 : 0);
        com.google.android.gms.internal.measurement.Q.e(f9, b02);
        k(5, f9);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1471y0
    public final void initialize(P3.a aVar, com.google.android.gms.internal.measurement.zzdh zzdhVar, long j9) {
        android.os.Parcel f9 = f();
        com.google.android.gms.internal.measurement.Q.e(f9, aVar);
        com.google.android.gms.internal.measurement.Q.d(f9, zzdhVar);
        f9.writeLong(j9);
        k(1, f9);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1471y0
    public final void logEvent(java.lang.String str, java.lang.String str2, android.os.Bundle bundle, boolean z9, boolean z10, long j9) {
        android.os.Parcel f9 = f();
        f9.writeString(str);
        f9.writeString(str2);
        com.google.android.gms.internal.measurement.Q.d(f9, bundle);
        f9.writeInt(z9 ? 1 : 0);
        f9.writeInt(z10 ? 1 : 0);
        f9.writeLong(j9);
        k(2, f9);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1471y0
    public final void logHealthData(int i9, java.lang.String str, P3.a aVar, P3.a aVar2, P3.a aVar3) {
        android.os.Parcel f9 = f();
        f9.writeInt(5);
        f9.writeString(str);
        com.google.android.gms.internal.measurement.Q.e(f9, aVar);
        com.google.android.gms.internal.measurement.Q.e(f9, aVar2);
        com.google.android.gms.internal.measurement.Q.e(f9, aVar3);
        k(33, f9);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1471y0
    public final void onActivityCreatedByScionActivityInfo(com.google.android.gms.internal.measurement.zzdj zzdjVar, android.os.Bundle bundle, long j9) {
        android.os.Parcel f9 = f();
        com.google.android.gms.internal.measurement.Q.d(f9, zzdjVar);
        com.google.android.gms.internal.measurement.Q.d(f9, bundle);
        f9.writeLong(j9);
        k(53, f9);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1471y0
    public final void onActivityDestroyedByScionActivityInfo(com.google.android.gms.internal.measurement.zzdj zzdjVar, long j9) {
        android.os.Parcel f9 = f();
        com.google.android.gms.internal.measurement.Q.d(f9, zzdjVar);
        f9.writeLong(j9);
        k(54, f9);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1471y0
    public final void onActivityPausedByScionActivityInfo(com.google.android.gms.internal.measurement.zzdj zzdjVar, long j9) {
        android.os.Parcel f9 = f();
        com.google.android.gms.internal.measurement.Q.d(f9, zzdjVar);
        f9.writeLong(j9);
        k(55, f9);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1471y0
    public final void onActivityResumedByScionActivityInfo(com.google.android.gms.internal.measurement.zzdj zzdjVar, long j9) {
        android.os.Parcel f9 = f();
        com.google.android.gms.internal.measurement.Q.d(f9, zzdjVar);
        f9.writeLong(j9);
        k(56, f9);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1471y0
    public final void onActivitySaveInstanceStateByScionActivityInfo(com.google.android.gms.internal.measurement.zzdj zzdjVar, com.google.android.gms.internal.measurement.B0 b02, long j9) {
        android.os.Parcel f9 = f();
        com.google.android.gms.internal.measurement.Q.d(f9, zzdjVar);
        com.google.android.gms.internal.measurement.Q.e(f9, b02);
        f9.writeLong(j9);
        k(57, f9);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1471y0
    public final void onActivityStartedByScionActivityInfo(com.google.android.gms.internal.measurement.zzdj zzdjVar, long j9) {
        android.os.Parcel f9 = f();
        com.google.android.gms.internal.measurement.Q.d(f9, zzdjVar);
        f9.writeLong(j9);
        k(51, f9);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1471y0
    public final void onActivityStoppedByScionActivityInfo(com.google.android.gms.internal.measurement.zzdj zzdjVar, long j9) {
        android.os.Parcel f9 = f();
        com.google.android.gms.internal.measurement.Q.d(f9, zzdjVar);
        f9.writeLong(j9);
        k(52, f9);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1471y0
    public final void registerOnMeasurementEventListener(com.google.android.gms.internal.measurement.I0 i02) {
        android.os.Parcel f9 = f();
        com.google.android.gms.internal.measurement.Q.e(f9, i02);
        k(35, f9);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1471y0
    public final void resetAnalyticsData(long j9) {
        android.os.Parcel f9 = f();
        f9.writeLong(j9);
        k(12, f9);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1471y0
    public final void retrieveAndUploadBatches(com.google.android.gms.internal.measurement.F0 f02) {
        android.os.Parcel f9 = f();
        com.google.android.gms.internal.measurement.Q.e(f9, f02);
        k(58, f9);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1471y0
    public final void setConditionalUserProperty(android.os.Bundle bundle, long j9) {
        android.os.Parcel f9 = f();
        com.google.android.gms.internal.measurement.Q.d(f9, bundle);
        f9.writeLong(j9);
        k(8, f9);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1471y0
    public final void setConsentThirdParty(android.os.Bundle bundle, long j9) {
        android.os.Parcel f9 = f();
        com.google.android.gms.internal.measurement.Q.d(f9, bundle);
        f9.writeLong(j9);
        k(45, f9);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1471y0
    public final void setCurrentScreenByScionActivityInfo(com.google.android.gms.internal.measurement.zzdj zzdjVar, java.lang.String str, java.lang.String str2, long j9) {
        android.os.Parcel f9 = f();
        com.google.android.gms.internal.measurement.Q.d(f9, zzdjVar);
        f9.writeString(str);
        f9.writeString(str2);
        f9.writeLong(j9);
        k(50, f9);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1471y0
    public final void setDataCollectionEnabled(boolean z9) {
        android.os.Parcel f9 = f();
        int i9 = com.google.android.gms.internal.measurement.Q.f17519b;
        f9.writeInt(z9 ? 1 : 0);
        k(39, f9);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1471y0
    public final void setDefaultEventParameters(android.os.Bundle bundle) {
        android.os.Parcel f9 = f();
        com.google.android.gms.internal.measurement.Q.d(f9, bundle);
        k(42, f9);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1471y0
    public final void setMeasurementEnabled(boolean z9, long j9) {
        android.os.Parcel f9 = f();
        int i9 = com.google.android.gms.internal.measurement.Q.f17519b;
        f9.writeInt(z9 ? 1 : 0);
        f9.writeLong(j9);
        k(11, f9);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1471y0
    public final void setSessionTimeoutDuration(long j9) {
        android.os.Parcel f9 = f();
        f9.writeLong(j9);
        k(14, f9);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1471y0
    public final void setUserId(java.lang.String str, long j9) {
        android.os.Parcel f9 = f();
        f9.writeString(str);
        f9.writeLong(j9);
        k(7, f9);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1471y0
    public final void setUserProperty(java.lang.String str, java.lang.String str2, P3.a aVar, boolean z9, long j9) {
        android.os.Parcel f9 = f();
        f9.writeString(str);
        f9.writeString(str2);
        com.google.android.gms.internal.measurement.Q.e(f9, aVar);
        f9.writeInt(z9 ? 1 : 0);
        f9.writeLong(j9);
        k(4, f9);
    }
}
