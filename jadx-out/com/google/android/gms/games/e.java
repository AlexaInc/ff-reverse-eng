package com.google.android.gms.games;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class e implements android.os.Parcelable.Creator {
    public com.google.android.gms.games.PlayerEntity a(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        java.lang.String str = null;
        java.lang.String str2 = null;
        android.net.Uri uri = null;
        android.net.Uri uri2 = null;
        java.lang.String str3 = null;
        java.lang.String str4 = null;
        java.lang.String str5 = null;
        com.google.android.gms.games.internal.player.MostRecentGameInfoEntity mostRecentGameInfoEntity = null;
        com.google.android.gms.games.PlayerLevelInfo playerLevelInfo = null;
        java.lang.String str6 = null;
        java.lang.String str7 = null;
        android.net.Uri uri3 = null;
        java.lang.String str8 = null;
        android.net.Uri uri4 = null;
        java.lang.String str9 = null;
        com.google.android.gms.games.zzu zzuVar = null;
        com.google.android.gms.games.zza zzaVar = null;
        java.lang.String str10 = null;
        long j9 = -1;
        long j10 = 0;
        long j11 = 0;
        int i9 = 0;
        boolean z9 = false;
        boolean z10 = false;
        boolean z11 = false;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            switch (A3.a.w(D9)) {
                case 1:
                    str = A3.a.q(parcel, D9);
                    break;
                case 2:
                    str2 = A3.a.q(parcel, D9);
                    break;
                case 3:
                    uri = (android.net.Uri) A3.a.p(parcel, D9, android.net.Uri.CREATOR);
                    break;
                case 4:
                    uri2 = (android.net.Uri) A3.a.p(parcel, D9, android.net.Uri.CREATOR);
                    break;
                case 5:
                    j10 = A3.a.H(parcel, D9);
                    break;
                case 6:
                    i9 = A3.a.F(parcel, D9);
                    break;
                case 7:
                    j11 = A3.a.H(parcel, D9);
                    break;
                case 8:
                    str3 = A3.a.q(parcel, D9);
                    break;
                case 9:
                    str4 = A3.a.q(parcel, D9);
                    break;
                case 10:
                case 11:
                case 12:
                case 13:
                case 17:
                case 26:
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_ON /* 27 */:
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_OFF /* 28 */:
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_MIC_OFF /* 30 */:
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_SPEAKER_ON /* 31 */:
                case 32:
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_START_FAILED /* 34 */:
                default:
                    A3.a.L(parcel, D9);
                    break;
                case 14:
                    str5 = A3.a.q(parcel, D9);
                    break;
                case 15:
                    mostRecentGameInfoEntity = (com.google.android.gms.games.internal.player.MostRecentGameInfoEntity) A3.a.p(parcel, D9, com.google.android.gms.games.internal.player.MostRecentGameInfoEntity.CREATOR);
                    break;
                case 16:
                    playerLevelInfo = (com.google.android.gms.games.PlayerLevelInfo) A3.a.p(parcel, D9, com.google.android.gms.games.PlayerLevelInfo.CREATOR);
                    break;
                case 18:
                    z9 = A3.a.x(parcel, D9);
                    break;
                case 19:
                    z10 = A3.a.x(parcel, D9);
                    break;
                case 20:
                    str6 = A3.a.q(parcel, D9);
                    break;
                case 21:
                    str7 = A3.a.q(parcel, D9);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MY_MIC_LEVEL /* 22 */:
                    uri3 = (android.net.Uri) A3.a.p(parcel, D9, android.net.Uri.CREATOR);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_ON /* 23 */:
                    str8 = A3.a.q(parcel, D9);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_OFF /* 24 */:
                    uri4 = (android.net.Uri) A3.a.p(parcel, D9, android.net.Uri.CREATOR);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAKER_CTR_ON /* 25 */:
                    str9 = A3.a.q(parcel, D9);
                    break;
                case 29:
                    j9 = A3.a.H(parcel, D9);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_START_OK /* 33 */:
                    zzuVar = (com.google.android.gms.games.zzu) A3.a.p(parcel, D9, com.google.android.gms.games.zzu.CREATOR);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_STOP_OK /* 35 */:
                    zzaVar = (com.google.android.gms.games.zza) A3.a.p(parcel, D9, com.google.android.gms.games.zza.CREATOR);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_STOP_FAILED /* 36 */:
                    z11 = A3.a.x(parcel, D9);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_OK /* 37 */:
                    str10 = A3.a.q(parcel, D9);
                    break;
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.games.PlayerEntity(str, str2, uri, uri2, j10, i9, j11, str3, str4, str5, mostRecentGameInfoEntity, playerLevelInfo, z9, z10, str6, str7, uri3, str8, uri4, str9, j9, zzuVar, zzaVar, z11, str10);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.games.PlayerEntity[i9];
    }
}
