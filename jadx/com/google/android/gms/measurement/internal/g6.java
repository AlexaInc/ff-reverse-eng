package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.FF.voiceengine.FFVoiceConst;
import java.util.ArrayList;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class g6 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        long j5 = 0;
        long j6 = 0;
        long j7 = 0;
        long j8 = 0;
        long j9 = 0;
        long j10 = 0;
        long j11 = 0;
        String str = "";
        String str2 = str;
        String str3 = str2;
        String str4 = str3;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        Boolean bool = null;
        ArrayList arrayList = null;
        String str12 = null;
        String str13 = null;
        String str14 = null;
        long j12 = -2147483648L;
        boolean z5 = true;
        boolean z6 = false;
        int i5 = 0;
        boolean z7 = true;
        boolean z8 = false;
        boolean z9 = false;
        int i6 = 100;
        int i7 = 0;
        int i8 = 0;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            switch (A3.a.w(D5)) {
                case 2:
                    str5 = A3.a.q(parcel, D5);
                    break;
                case 3:
                    str6 = A3.a.q(parcel, D5);
                    break;
                case 4:
                    str7 = A3.a.q(parcel, D5);
                    break;
                case 5:
                    str8 = A3.a.q(parcel, D5);
                    break;
                case 6:
                    j5 = A3.a.H(parcel, D5);
                    break;
                case 7:
                    j6 = A3.a.H(parcel, D5);
                    break;
                case 8:
                    str9 = A3.a.q(parcel, D5);
                    break;
                case 9:
                    z5 = A3.a.x(parcel, D5);
                    break;
                case 10:
                    z6 = A3.a.x(parcel, D5);
                    break;
                case 11:
                    j12 = A3.a.H(parcel, D5);
                    break;
                case 12:
                    str10 = A3.a.q(parcel, D5);
                    break;
                case 13:
                case 17:
                case 20:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_START_OK /* 33 */:
                default:
                    A3.a.L(parcel, D5);
                    break;
                case 14:
                    j7 = A3.a.H(parcel, D5);
                    break;
                case 15:
                    i5 = A3.a.F(parcel, D5);
                    break;
                case 16:
                    z7 = A3.a.x(parcel, D5);
                    break;
                case 18:
                    z8 = A3.a.x(parcel, D5);
                    break;
                case 19:
                    str11 = A3.a.q(parcel, D5);
                    break;
                case 21:
                    bool = A3.a.y(parcel, D5);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MY_MIC_LEVEL /* 22 */:
                    j8 = A3.a.H(parcel, D5);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_ON /* 23 */:
                    arrayList = A3.a.s(parcel, D5);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_OFF /* 24 */:
                    str12 = A3.a.q(parcel, D5);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAKER_CTR_ON /* 25 */:
                    str = A3.a.q(parcel, D5);
                    break;
                case 26:
                    str2 = A3.a.q(parcel, D5);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_ON /* 27 */:
                    str13 = A3.a.q(parcel, D5);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_OFF /* 28 */:
                    z9 = A3.a.x(parcel, D5);
                    break;
                case 29:
                    j9 = A3.a.H(parcel, D5);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_MIC_OFF /* 30 */:
                    i6 = A3.a.F(parcel, D5);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_SPEAKER_ON /* 31 */:
                    str3 = A3.a.q(parcel, D5);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_SPEAKER_OFF /* 32 */:
                    i7 = A3.a.F(parcel, D5);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_START_FAILED /* 34 */:
                    j10 = A3.a.H(parcel, D5);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_STOP_OK /* 35 */:
                    str14 = A3.a.q(parcel, D5);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_STOP_FAILED /* 36 */:
                    str4 = A3.a.q(parcel, D5);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_OK /* 37 */:
                    j11 = A3.a.H(parcel, D5);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_FAILED /* 38 */:
                    i8 = A3.a.F(parcel, D5);
                    break;
            }
        }
        A3.a.v(parcel, M5);
        return new zzr(str5, str6, str7, str8, j5, j6, str9, z5, z6, j12, str10, j7, i5, z7, z8, str11, bool, j8, arrayList, str12, str, str2, str13, z9, j9, i6, str3, i7, j10, str14, str4, j11, i8);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new zzr[i5];
    }
}
