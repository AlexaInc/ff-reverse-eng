package com.google.android.gms.games;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.FF.voiceengine.FFVoiceConst;
import com.google.android.gms.games.internal.player.MostRecentGameInfoEntity;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class e implements Parcelable.Creator {
    public PlayerEntity a(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        String str = null;
        String str2 = null;
        Uri uri = null;
        Uri uri2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        MostRecentGameInfoEntity mostRecentGameInfoEntity = null;
        PlayerLevelInfo playerLevelInfo = null;
        String str6 = null;
        String str7 = null;
        Uri uri3 = null;
        String str8 = null;
        Uri uri4 = null;
        String str9 = null;
        zzu zzuVar = null;
        zza zzaVar = null;
        String str10 = null;
        long j5 = -1;
        long j6 = 0;
        long j7 = 0;
        int i5 = 0;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            switch (A3.a.w(D5)) {
                case 1:
                    str = A3.a.q(parcel, D5);
                    break;
                case 2:
                    str2 = A3.a.q(parcel, D5);
                    break;
                case 3:
                    uri = (Uri) A3.a.p(parcel, D5, Uri.CREATOR);
                    break;
                case 4:
                    uri2 = (Uri) A3.a.p(parcel, D5, Uri.CREATOR);
                    break;
                case 5:
                    j6 = A3.a.H(parcel, D5);
                    break;
                case 6:
                    i5 = A3.a.F(parcel, D5);
                    break;
                case 7:
                    j7 = A3.a.H(parcel, D5);
                    break;
                case 8:
                    str3 = A3.a.q(parcel, D5);
                    break;
                case 9:
                    str4 = A3.a.q(parcel, D5);
                    break;
                case 10:
                case 11:
                case 12:
                case 13:
                case 17:
                case 26:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_ON /* 27 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_OFF /* 28 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_MIC_OFF /* 30 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_SPEAKER_ON /* 31 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_SPEAKER_OFF /* 32 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_START_FAILED /* 34 */:
                default:
                    A3.a.L(parcel, D5);
                    break;
                case 14:
                    str5 = A3.a.q(parcel, D5);
                    break;
                case 15:
                    mostRecentGameInfoEntity = (MostRecentGameInfoEntity) A3.a.p(parcel, D5, MostRecentGameInfoEntity.CREATOR);
                    break;
                case 16:
                    playerLevelInfo = (PlayerLevelInfo) A3.a.p(parcel, D5, PlayerLevelInfo.CREATOR);
                    break;
                case 18:
                    z5 = A3.a.x(parcel, D5);
                    break;
                case 19:
                    z6 = A3.a.x(parcel, D5);
                    break;
                case 20:
                    str6 = A3.a.q(parcel, D5);
                    break;
                case 21:
                    str7 = A3.a.q(parcel, D5);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MY_MIC_LEVEL /* 22 */:
                    uri3 = (Uri) A3.a.p(parcel, D5, Uri.CREATOR);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_ON /* 23 */:
                    str8 = A3.a.q(parcel, D5);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_OFF /* 24 */:
                    uri4 = (Uri) A3.a.p(parcel, D5, Uri.CREATOR);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAKER_CTR_ON /* 25 */:
                    str9 = A3.a.q(parcel, D5);
                    break;
                case 29:
                    j5 = A3.a.H(parcel, D5);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_START_OK /* 33 */:
                    zzuVar = (zzu) A3.a.p(parcel, D5, zzu.CREATOR);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_STOP_OK /* 35 */:
                    zzaVar = (zza) A3.a.p(parcel, D5, zza.CREATOR);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_STOP_FAILED /* 36 */:
                    z7 = A3.a.x(parcel, D5);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_OK /* 37 */:
                    str10 = A3.a.q(parcel, D5);
                    break;
            }
        }
        A3.a.v(parcel, M5);
        return new PlayerEntity(str, str2, uri, uri2, j6, i5, j7, str3, str4, str5, mostRecentGameInfoEntity, playerLevelInfo, z5, z6, str6, str7, uri3, str8, uri4, str9, j5, zzuVar, zzaVar, z7, str10);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new PlayerEntity[i5];
    }
}
