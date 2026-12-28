package com.google.android.gms.games;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class c implements android.os.Parcelable.Creator {
    public com.google.android.gms.games.GameEntity a(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        java.lang.String str = null;
        java.lang.String str2 = null;
        java.lang.String str3 = null;
        java.lang.String str4 = null;
        java.lang.String str5 = null;
        java.lang.String str6 = null;
        android.net.Uri uri = null;
        android.net.Uri uri2 = null;
        android.net.Uri uri3 = null;
        java.lang.String str7 = null;
        java.lang.String str8 = null;
        java.lang.String str9 = null;
        java.lang.String str10 = null;
        java.lang.String str11 = null;
        boolean z9 = false;
        boolean z10 = false;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        boolean z14 = false;
        boolean z15 = false;
        boolean z16 = false;
        boolean z17 = false;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 != 28) {
                switch (w9) {
                    case 1:
                        str = A3.a.q(parcel, D9);
                        break;
                    case 2:
                        str2 = A3.a.q(parcel, D9);
                        break;
                    case 3:
                        str3 = A3.a.q(parcel, D9);
                        break;
                    case 4:
                        str4 = A3.a.q(parcel, D9);
                        break;
                    case 5:
                        str5 = A3.a.q(parcel, D9);
                        break;
                    case 6:
                        str6 = A3.a.q(parcel, D9);
                        break;
                    case 7:
                        uri = (android.net.Uri) A3.a.p(parcel, D9, android.net.Uri.CREATOR);
                        break;
                    case 8:
                        uri2 = (android.net.Uri) A3.a.p(parcel, D9, android.net.Uri.CREATOR);
                        break;
                    case 9:
                        uri3 = (android.net.Uri) A3.a.p(parcel, D9, android.net.Uri.CREATOR);
                        break;
                    case 10:
                        z9 = A3.a.x(parcel, D9);
                        break;
                    case 11:
                        z10 = A3.a.x(parcel, D9);
                        break;
                    case 12:
                        str7 = A3.a.q(parcel, D9);
                        break;
                    case 13:
                        i9 = A3.a.F(parcel, D9);
                        break;
                    case 14:
                        i10 = A3.a.F(parcel, D9);
                        break;
                    case 15:
                        i11 = A3.a.F(parcel, D9);
                        break;
                    case 16:
                        z11 = A3.a.x(parcel, D9);
                        break;
                    case 17:
                        z12 = A3.a.x(parcel, D9);
                        break;
                    case 18:
                        str8 = A3.a.q(parcel, D9);
                        break;
                    case 19:
                        str9 = A3.a.q(parcel, D9);
                        break;
                    case 20:
                        str10 = A3.a.q(parcel, D9);
                        break;
                    case 21:
                        z13 = A3.a.x(parcel, D9);
                        break;
                    case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MY_MIC_LEVEL /* 22 */:
                        z14 = A3.a.x(parcel, D9);
                        break;
                    case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_ON /* 23 */:
                        z15 = A3.a.x(parcel, D9);
                        break;
                    case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_OFF /* 24 */:
                        str11 = A3.a.q(parcel, D9);
                        break;
                    case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAKER_CTR_ON /* 25 */:
                        z16 = A3.a.x(parcel, D9);
                        break;
                    default:
                        A3.a.L(parcel, D9);
                        break;
                }
            } else {
                z17 = A3.a.x(parcel, D9);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.games.GameEntity(str, str2, str3, str4, str5, str6, uri, uri2, uri3, z9, z10, str7, i9, i10, i11, z11, z12, str8, str9, str10, z13, z14, z15, str11, z16, z17);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.games.GameEntity[i9];
    }
}
