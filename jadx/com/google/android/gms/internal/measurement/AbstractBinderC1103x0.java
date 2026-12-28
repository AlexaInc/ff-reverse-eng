package com.google.android.gms.internal.measurement;

import P3.a;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.FF.voiceengine.FFVoiceConst;
import java.util.HashMap;

/* renamed from: com.google.android.gms.internal.measurement.x0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractBinderC1103x0 extends P implements InterfaceC1111y0 {
    public AbstractBinderC1103x0() {
        super("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    public static InterfaceC1111y0 asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
        return queryLocalInterface instanceof InterfaceC1111y0 ? (InterfaceC1111y0) queryLocalInterface : new C1095w0(iBinder);
    }

    @Override // com.google.android.gms.internal.measurement.P
    protected final boolean f(int i5, Parcel parcel, Parcel parcel2, int i6) {
        B0 b02 = null;
        F0 f02 = null;
        B0 b03 = null;
        B0 b04 = null;
        B0 b05 = null;
        B0 b06 = null;
        I0 i02 = null;
        I0 i03 = null;
        I0 i04 = null;
        B0 b07 = null;
        B0 b08 = null;
        B0 b09 = null;
        B0 b010 = null;
        B0 b011 = null;
        B0 b012 = null;
        K0 k02 = null;
        B0 b013 = null;
        B0 b014 = null;
        B0 b015 = null;
        B0 b016 = null;
        B0 b017 = null;
        switch (i5) {
            case 1:
                P3.a g5 = a.AbstractBinderC0038a.g(parcel.readStrongBinder());
                zzdh zzdhVar = (zzdh) Q.a(parcel, zzdh.CREATOR);
                long readLong = parcel.readLong();
                Q.c(parcel);
                initialize(g5, zzdhVar, readLong);
                break;
            case 2:
                String readString = parcel.readString();
                String readString2 = parcel.readString();
                Bundle bundle = (Bundle) Q.a(parcel, Bundle.CREATOR);
                boolean f5 = Q.f(parcel);
                boolean f6 = Q.f(parcel);
                long readLong2 = parcel.readLong();
                Q.c(parcel);
                logEvent(readString, readString2, bundle, f5, f6, readLong2);
                break;
            case 3:
                String readString3 = parcel.readString();
                String readString4 = parcel.readString();
                Bundle bundle2 = (Bundle) Q.a(parcel, Bundle.CREATOR);
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    b02 = queryLocalInterface instanceof B0 ? (B0) queryLocalInterface : new C1119z0(readStrongBinder);
                }
                long readLong3 = parcel.readLong();
                Q.c(parcel);
                logEventAndBundle(readString3, readString4, bundle2, b02, readLong3);
                break;
            case 4:
                String readString5 = parcel.readString();
                String readString6 = parcel.readString();
                P3.a g6 = a.AbstractBinderC0038a.g(parcel.readStrongBinder());
                boolean f7 = Q.f(parcel);
                long readLong4 = parcel.readLong();
                Q.c(parcel);
                setUserProperty(readString5, readString6, g6, f7, readLong4);
                break;
            case 5:
                String readString7 = parcel.readString();
                String readString8 = parcel.readString();
                boolean f8 = Q.f(parcel);
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    b017 = queryLocalInterface2 instanceof B0 ? (B0) queryLocalInterface2 : new C1119z0(readStrongBinder2);
                }
                Q.c(parcel);
                getUserProperties(readString7, readString8, f8, b017);
                break;
            case 6:
                String readString9 = parcel.readString();
                IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (readStrongBinder3 != null) {
                    IInterface queryLocalInterface3 = readStrongBinder3.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    b016 = queryLocalInterface3 instanceof B0 ? (B0) queryLocalInterface3 : new C1119z0(readStrongBinder3);
                }
                Q.c(parcel);
                getMaxUserProperties(readString9, b016);
                break;
            case 7:
                String readString10 = parcel.readString();
                long readLong5 = parcel.readLong();
                Q.c(parcel);
                setUserId(readString10, readLong5);
                break;
            case 8:
                Bundle bundle3 = (Bundle) Q.a(parcel, Bundle.CREATOR);
                long readLong6 = parcel.readLong();
                Q.c(parcel);
                setConditionalUserProperty(bundle3, readLong6);
                break;
            case 9:
                String readString11 = parcel.readString();
                String readString12 = parcel.readString();
                Bundle bundle4 = (Bundle) Q.a(parcel, Bundle.CREATOR);
                Q.c(parcel);
                clearConditionalUserProperty(readString11, readString12, bundle4);
                break;
            case 10:
                String readString13 = parcel.readString();
                String readString14 = parcel.readString();
                IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (readStrongBinder4 != null) {
                    IInterface queryLocalInterface4 = readStrongBinder4.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    b015 = queryLocalInterface4 instanceof B0 ? (B0) queryLocalInterface4 : new C1119z0(readStrongBinder4);
                }
                Q.c(parcel);
                getConditionalUserProperties(readString13, readString14, b015);
                break;
            case 11:
                boolean f9 = Q.f(parcel);
                long readLong7 = parcel.readLong();
                Q.c(parcel);
                setMeasurementEnabled(f9, readLong7);
                break;
            case 12:
                long readLong8 = parcel.readLong();
                Q.c(parcel);
                resetAnalyticsData(readLong8);
                break;
            case 13:
                long readLong9 = parcel.readLong();
                Q.c(parcel);
                setMinimumSessionDuration(readLong9);
                break;
            case 14:
                long readLong10 = parcel.readLong();
                Q.c(parcel);
                setSessionTimeoutDuration(readLong10);
                break;
            case 15:
                P3.a g7 = a.AbstractBinderC0038a.g(parcel.readStrongBinder());
                String readString15 = parcel.readString();
                String readString16 = parcel.readString();
                long readLong11 = parcel.readLong();
                Q.c(parcel);
                setCurrentScreen(g7, readString15, readString16, readLong11);
                break;
            case 16:
                IBinder readStrongBinder5 = parcel.readStrongBinder();
                if (readStrongBinder5 != null) {
                    IInterface queryLocalInterface5 = readStrongBinder5.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    b014 = queryLocalInterface5 instanceof B0 ? (B0) queryLocalInterface5 : new C1119z0(readStrongBinder5);
                }
                Q.c(parcel);
                getCurrentScreenName(b014);
                break;
            case 17:
                IBinder readStrongBinder6 = parcel.readStrongBinder();
                if (readStrongBinder6 != null) {
                    IInterface queryLocalInterface6 = readStrongBinder6.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    b013 = queryLocalInterface6 instanceof B0 ? (B0) queryLocalInterface6 : new C1119z0(readStrongBinder6);
                }
                Q.c(parcel);
                getCurrentScreenClass(b013);
                break;
            case 18:
                IBinder readStrongBinder7 = parcel.readStrongBinder();
                if (readStrongBinder7 != null) {
                    IInterface queryLocalInterface7 = readStrongBinder7.queryLocalInterface("com.google.android.gms.measurement.api.internal.IStringProvider");
                    k02 = queryLocalInterface7 instanceof K0 ? (K0) queryLocalInterface7 : new J0(readStrongBinder7);
                }
                Q.c(parcel);
                setInstanceIdProvider(k02);
                break;
            case 19:
                IBinder readStrongBinder8 = parcel.readStrongBinder();
                if (readStrongBinder8 != null) {
                    IInterface queryLocalInterface8 = readStrongBinder8.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    b012 = queryLocalInterface8 instanceof B0 ? (B0) queryLocalInterface8 : new C1119z0(readStrongBinder8);
                }
                Q.c(parcel);
                getCachedAppInstanceId(b012);
                break;
            case 20:
                IBinder readStrongBinder9 = parcel.readStrongBinder();
                if (readStrongBinder9 != null) {
                    IInterface queryLocalInterface9 = readStrongBinder9.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    b011 = queryLocalInterface9 instanceof B0 ? (B0) queryLocalInterface9 : new C1119z0(readStrongBinder9);
                }
                Q.c(parcel);
                getAppInstanceId(b011);
                break;
            case 21:
                IBinder readStrongBinder10 = parcel.readStrongBinder();
                if (readStrongBinder10 != null) {
                    IInterface queryLocalInterface10 = readStrongBinder10.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    b010 = queryLocalInterface10 instanceof B0 ? (B0) queryLocalInterface10 : new C1119z0(readStrongBinder10);
                }
                Q.c(parcel);
                getGmpAppId(b010);
                break;
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MY_MIC_LEVEL /* 22 */:
                IBinder readStrongBinder11 = parcel.readStrongBinder();
                if (readStrongBinder11 != null) {
                    IInterface queryLocalInterface11 = readStrongBinder11.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    b09 = queryLocalInterface11 instanceof B0 ? (B0) queryLocalInterface11 : new C1119z0(readStrongBinder11);
                }
                Q.c(parcel);
                generateEventId(b09);
                break;
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_ON /* 23 */:
                String readString17 = parcel.readString();
                long readLong12 = parcel.readLong();
                Q.c(parcel);
                beginAdUnitExposure(readString17, readLong12);
                break;
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_OFF /* 24 */:
                String readString18 = parcel.readString();
                long readLong13 = parcel.readLong();
                Q.c(parcel);
                endAdUnitExposure(readString18, readLong13);
                break;
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAKER_CTR_ON /* 25 */:
                P3.a g8 = a.AbstractBinderC0038a.g(parcel.readStrongBinder());
                long readLong14 = parcel.readLong();
                Q.c(parcel);
                onActivityStarted(g8, readLong14);
                break;
            case 26:
                P3.a g9 = a.AbstractBinderC0038a.g(parcel.readStrongBinder());
                long readLong15 = parcel.readLong();
                Q.c(parcel);
                onActivityStopped(g9, readLong15);
                break;
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_ON /* 27 */:
                P3.a g10 = a.AbstractBinderC0038a.g(parcel.readStrongBinder());
                Bundle bundle5 = (Bundle) Q.a(parcel, Bundle.CREATOR);
                long readLong16 = parcel.readLong();
                Q.c(parcel);
                onActivityCreated(g10, bundle5, readLong16);
                break;
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_OFF /* 28 */:
                P3.a g11 = a.AbstractBinderC0038a.g(parcel.readStrongBinder());
                long readLong17 = parcel.readLong();
                Q.c(parcel);
                onActivityDestroyed(g11, readLong17);
                break;
            case 29:
                P3.a g12 = a.AbstractBinderC0038a.g(parcel.readStrongBinder());
                long readLong18 = parcel.readLong();
                Q.c(parcel);
                onActivityPaused(g12, readLong18);
                break;
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_MIC_OFF /* 30 */:
                P3.a g13 = a.AbstractBinderC0038a.g(parcel.readStrongBinder());
                long readLong19 = parcel.readLong();
                Q.c(parcel);
                onActivityResumed(g13, readLong19);
                break;
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_SPEAKER_ON /* 31 */:
                P3.a g14 = a.AbstractBinderC0038a.g(parcel.readStrongBinder());
                IBinder readStrongBinder12 = parcel.readStrongBinder();
                if (readStrongBinder12 != null) {
                    IInterface queryLocalInterface12 = readStrongBinder12.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    b08 = queryLocalInterface12 instanceof B0 ? (B0) queryLocalInterface12 : new C1119z0(readStrongBinder12);
                }
                long readLong20 = parcel.readLong();
                Q.c(parcel);
                onActivitySaveInstanceState(g14, b08, readLong20);
                break;
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_SPEAKER_OFF /* 32 */:
                Bundle bundle6 = (Bundle) Q.a(parcel, Bundle.CREATOR);
                IBinder readStrongBinder13 = parcel.readStrongBinder();
                if (readStrongBinder13 != null) {
                    IInterface queryLocalInterface13 = readStrongBinder13.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    b07 = queryLocalInterface13 instanceof B0 ? (B0) queryLocalInterface13 : new C1119z0(readStrongBinder13);
                }
                long readLong21 = parcel.readLong();
                Q.c(parcel);
                performAction(bundle6, b07, readLong21);
                break;
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_START_OK /* 33 */:
                int readInt = parcel.readInt();
                String readString19 = parcel.readString();
                P3.a g15 = a.AbstractBinderC0038a.g(parcel.readStrongBinder());
                P3.a g16 = a.AbstractBinderC0038a.g(parcel.readStrongBinder());
                P3.a g17 = a.AbstractBinderC0038a.g(parcel.readStrongBinder());
                Q.c(parcel);
                logHealthData(readInt, readString19, g15, g16, g17);
                break;
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_START_FAILED /* 34 */:
                IBinder readStrongBinder14 = parcel.readStrongBinder();
                if (readStrongBinder14 != null) {
                    IInterface queryLocalInterface14 = readStrongBinder14.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    i04 = queryLocalInterface14 instanceof I0 ? (I0) queryLocalInterface14 : new G0(readStrongBinder14);
                }
                Q.c(parcel);
                setEventInterceptor(i04);
                break;
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_STOP_OK /* 35 */:
                IBinder readStrongBinder15 = parcel.readStrongBinder();
                if (readStrongBinder15 != null) {
                    IInterface queryLocalInterface15 = readStrongBinder15.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    i03 = queryLocalInterface15 instanceof I0 ? (I0) queryLocalInterface15 : new G0(readStrongBinder15);
                }
                Q.c(parcel);
                registerOnMeasurementEventListener(i03);
                break;
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_STOP_FAILED /* 36 */:
                IBinder readStrongBinder16 = parcel.readStrongBinder();
                if (readStrongBinder16 != null) {
                    IInterface queryLocalInterface16 = readStrongBinder16.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    i02 = queryLocalInterface16 instanceof I0 ? (I0) queryLocalInterface16 : new G0(readStrongBinder16);
                }
                Q.c(parcel);
                unregisterOnMeasurementEventListener(i02);
                break;
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_OK /* 37 */:
                HashMap b5 = Q.b(parcel);
                Q.c(parcel);
                initForTests(b5);
                break;
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_FAILED /* 38 */:
                IBinder readStrongBinder17 = parcel.readStrongBinder();
                if (readStrongBinder17 != null) {
                    IInterface queryLocalInterface17 = readStrongBinder17.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    b06 = queryLocalInterface17 instanceof B0 ? (B0) queryLocalInterface17 : new C1119z0(readStrongBinder17);
                }
                int readInt2 = parcel.readInt();
                Q.c(parcel);
                getTestFlag(b06, readInt2);
                break;
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_WAIT /* 39 */:
                boolean f10 = Q.f(parcel);
                Q.c(parcel);
                setDataCollectionEnabled(f10);
                break;
            case 40:
                IBinder readStrongBinder18 = parcel.readStrongBinder();
                if (readStrongBinder18 != null) {
                    IInterface queryLocalInterface18 = readStrongBinder18.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    b05 = queryLocalInterface18 instanceof B0 ? (B0) queryLocalInterface18 : new C1119z0(readStrongBinder18);
                }
                Q.c(parcel);
                isDataCollectionEnabled(b05);
                break;
            case 41:
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_SETOPT_OK /* 47 */:
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_REQUEST_OK /* 49 */:
            default:
                return false;
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_ENDMIC /* 42 */:
                Bundle bundle7 = (Bundle) Q.a(parcel, Bundle.CREATOR);
                Q.c(parcel);
                setDefaultEventParameters(bundle7);
                break;
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_START /* 43 */:
                long readLong22 = parcel.readLong();
                Q.c(parcel);
                clearMeasurementEnabled(readLong22);
                break;
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_STOP /* 44 */:
                Bundle bundle8 = (Bundle) Q.a(parcel, Bundle.CREATOR);
                long readLong23 = parcel.readLong();
                Q.c(parcel);
                setConsent(bundle8, readLong23);
                break;
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_HASMIC /* 45 */:
                Bundle bundle9 = (Bundle) Q.a(parcel, Bundle.CREATOR);
                long readLong24 = parcel.readLong();
                Q.c(parcel);
                setConsentThirdParty(bundle9, readLong24);
                break;
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_NOMIC /* 46 */:
                IBinder readStrongBinder19 = parcel.readStrongBinder();
                if (readStrongBinder19 != null) {
                    IInterface queryLocalInterface19 = readStrongBinder19.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    b04 = queryLocalInterface19 instanceof B0 ? (B0) queryLocalInterface19 : new C1119z0(readStrongBinder19);
                }
                Q.c(parcel);
                getSessionId(b04);
                break;
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_SETOPT_FAILED /* 48 */:
                Intent intent = (Intent) Q.a(parcel, Intent.CREATOR);
                Q.c(parcel);
                setSgtmDebugInfo(intent);
                break;
            case 50:
                zzdj zzdjVar = (zzdj) Q.a(parcel, zzdj.CREATOR);
                String readString20 = parcel.readString();
                String readString21 = parcel.readString();
                long readLong25 = parcel.readLong();
                Q.c(parcel);
                setCurrentScreenByScionActivityInfo(zzdjVar, readString20, readString21, readLong25);
                break;
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_RESPONSE_OK /* 51 */:
                zzdj zzdjVar2 = (zzdj) Q.a(parcel, zzdj.CREATOR);
                long readLong26 = parcel.readLong();
                Q.c(parcel);
                onActivityStartedByScionActivityInfo(zzdjVar2, readLong26);
                break;
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_RESPONSE_FAILED /* 52 */:
                zzdj zzdjVar3 = (zzdj) Q.a(parcel, zzdj.CREATOR);
                long readLong27 = parcel.readLong();
                Q.c(parcel);
                onActivityStoppedByScionActivityInfo(zzdjVar3, readLong27);
                break;
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_STOP_OK /* 53 */:
                zzdj zzdjVar4 = (zzdj) Q.a(parcel, zzdj.CREATOR);
                Bundle bundle10 = (Bundle) Q.a(parcel, Bundle.CREATOR);
                long readLong28 = parcel.readLong();
                Q.c(parcel);
                onActivityCreatedByScionActivityInfo(zzdjVar4, bundle10, readLong28);
                break;
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_STOP_FAILED /* 54 */:
                zzdj zzdjVar5 = (zzdj) Q.a(parcel, zzdj.CREATOR);
                long readLong29 = parcel.readLong();
                Q.c(parcel);
                onActivityDestroyedByScionActivityInfo(zzdjVar5, readLong29);
                break;
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_CAN_TALK /* 55 */:
                zzdj zzdjVar6 = (zzdj) Q.a(parcel, zzdj.CREATOR);
                long readLong30 = parcel.readLong();
                Q.c(parcel);
                onActivityPausedByScionActivityInfo(zzdjVar6, readLong30);
                break;
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_CANNOT_TALK /* 56 */:
                zzdj zzdjVar7 = (zzdj) Q.a(parcel, zzdj.CREATOR);
                long readLong31 = parcel.readLong();
                Q.c(parcel);
                onActivityResumedByScionActivityInfo(zzdjVar7, readLong31);
                break;
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_NOTIFY_CALL /* 57 */:
                zzdj zzdjVar8 = (zzdj) Q.a(parcel, zzdj.CREATOR);
                IBinder readStrongBinder20 = parcel.readStrongBinder();
                if (readStrongBinder20 != null) {
                    IInterface queryLocalInterface20 = readStrongBinder20.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    b03 = queryLocalInterface20 instanceof B0 ? (B0) queryLocalInterface20 : new C1119z0(readStrongBinder20);
                }
                long readLong32 = parcel.readLong();
                Q.c(parcel);
                onActivitySaveInstanceStateByScionActivityInfo(zzdjVar8, b03, readLong32);
                break;
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_NOTIFY_ANSWER /* 58 */:
                IBinder readStrongBinder21 = parcel.readStrongBinder();
                if (readStrongBinder21 != null) {
                    IInterface queryLocalInterface21 = readStrongBinder21.queryLocalInterface("com.google.android.gms.measurement.api.internal.IDynamiteUploadBatchesCallback");
                    f02 = queryLocalInterface21 instanceof F0 ? (F0) queryLocalInterface21 : new C0(readStrongBinder21);
                }
                Q.c(parcel);
                retrieveAndUploadBatches(f02);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
