package com.google.android.gms.measurement.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class g6 implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        long j9 = 0;
        long j10 = 0;
        long j11 = 0;
        long j12 = 0;
        long j13 = 0;
        long j14 = 0;
        long j15 = 0;
        java.lang.String str = "";
        java.lang.String str2 = str;
        java.lang.String str3 = str2;
        java.lang.String str4 = str3;
        java.lang.String str5 = null;
        java.lang.String str6 = null;
        java.lang.String str7 = null;
        java.lang.String str8 = null;
        java.lang.String str9 = null;
        java.lang.String str10 = null;
        java.lang.String str11 = null;
        java.lang.Boolean bool = null;
        java.util.ArrayList arrayList = null;
        java.lang.String str12 = null;
        java.lang.String str13 = null;
        java.lang.String str14 = null;
        long j16 = -2147483648L;
        boolean z9 = true;
        boolean z10 = false;
        int i9 = 0;
        boolean z11 = true;
        boolean z12 = false;
        boolean z13 = false;
        int i10 = 100;
        int i11 = 0;
        int i12 = 0;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            switch (A3.a.w(D9)) {
                case 2:
                    str5 = A3.a.q(parcel, D9);
                    break;
                case 3:
                    str6 = A3.a.q(parcel, D9);
                    break;
                case 4:
                    str7 = A3.a.q(parcel, D9);
                    break;
                case 5:
                    str8 = A3.a.q(parcel, D9);
                    break;
                case 6:
                    j9 = A3.a.H(parcel, D9);
                    break;
                case 7:
                    j10 = A3.a.H(parcel, D9);
                    break;
                case 8:
                    str9 = A3.a.q(parcel, D9);
                    break;
                case 9:
                    z9 = A3.a.x(parcel, D9);
                    break;
                case 10:
                    z10 = A3.a.x(parcel, D9);
                    break;
                case 11:
                    j16 = A3.a.H(parcel, D9);
                    break;
                case 12:
                    str10 = A3.a.q(parcel, D9);
                    break;
                case 13:
                case 17:
                case 20:
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_START_OK /* 33 */:
                default:
                    A3.a.L(parcel, D9);
                    break;
                case 14:
                    j11 = A3.a.H(parcel, D9);
                    break;
                case 15:
                    i9 = A3.a.F(parcel, D9);
                    break;
                case 16:
                    z11 = A3.a.x(parcel, D9);
                    break;
                case 18:
                    z12 = A3.a.x(parcel, D9);
                    break;
                case 19:
                    str11 = A3.a.q(parcel, D9);
                    break;
                case 21:
                    bool = A3.a.y(parcel, D9);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MY_MIC_LEVEL /* 22 */:
                    j12 = A3.a.H(parcel, D9);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_ON /* 23 */:
                    arrayList = A3.a.s(parcel, D9);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_OFF /* 24 */:
                    str12 = A3.a.q(parcel, D9);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAKER_CTR_ON /* 25 */:
                    str = A3.a.q(parcel, D9);
                    break;
                case 26:
                    str2 = A3.a.q(parcel, D9);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_ON /* 27 */:
                    str13 = A3.a.q(parcel, D9);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_OFF /* 28 */:
                    z13 = A3.a.x(parcel, D9);
                    break;
                case 29:
                    j13 = A3.a.H(parcel, D9);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_MIC_OFF /* 30 */:
                    i10 = A3.a.F(parcel, D9);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_SPEAKER_ON /* 31 */:
                    str3 = A3.a.q(parcel, D9);
                    break;
                case 32:
                    i11 = A3.a.F(parcel, D9);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_START_FAILED /* 34 */:
                    j14 = A3.a.H(parcel, D9);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_STOP_OK /* 35 */:
                    str14 = A3.a.q(parcel, D9);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_STOP_FAILED /* 36 */:
                    str4 = A3.a.q(parcel, D9);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_OK /* 37 */:
                    j15 = A3.a.H(parcel, D9);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_FAILED /* 38 */:
                    i12 = A3.a.F(parcel, D9);
                    break;
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.measurement.internal.zzr(str5, str6, str7, str8, j9, j10, str9, z9, z10, j16, str10, j11, i9, z11, z12, str11, bool, j12, arrayList, str12, str, str2, str13, z13, j13, i10, str3, i11, j14, str14, str4, j15, i12);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.measurement.internal.zzr[i9];
    }
}
