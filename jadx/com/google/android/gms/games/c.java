package com.google.android.gms.games;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.FF.voiceengine.FFVoiceConst;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class c implements Parcelable.Creator {
    public GameEntity a(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        Uri uri = null;
        Uri uri2 = null;
        Uri uri3 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        boolean z5 = false;
        boolean z6 = false;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        boolean z7 = false;
        boolean z8 = false;
        boolean z9 = false;
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            int w5 = A3.a.w(D5);
            if (w5 != 28) {
                switch (w5) {
                    case 1:
                        str = A3.a.q(parcel, D5);
                        break;
                    case 2:
                        str2 = A3.a.q(parcel, D5);
                        break;
                    case 3:
                        str3 = A3.a.q(parcel, D5);
                        break;
                    case 4:
                        str4 = A3.a.q(parcel, D5);
                        break;
                    case 5:
                        str5 = A3.a.q(parcel, D5);
                        break;
                    case 6:
                        str6 = A3.a.q(parcel, D5);
                        break;
                    case 7:
                        uri = (Uri) A3.a.p(parcel, D5, Uri.CREATOR);
                        break;
                    case 8:
                        uri2 = (Uri) A3.a.p(parcel, D5, Uri.CREATOR);
                        break;
                    case 9:
                        uri3 = (Uri) A3.a.p(parcel, D5, Uri.CREATOR);
                        break;
                    case 10:
                        z5 = A3.a.x(parcel, D5);
                        break;
                    case 11:
                        z6 = A3.a.x(parcel, D5);
                        break;
                    case 12:
                        str7 = A3.a.q(parcel, D5);
                        break;
                    case 13:
                        i5 = A3.a.F(parcel, D5);
                        break;
                    case 14:
                        i6 = A3.a.F(parcel, D5);
                        break;
                    case 15:
                        i7 = A3.a.F(parcel, D5);
                        break;
                    case 16:
                        z7 = A3.a.x(parcel, D5);
                        break;
                    case 17:
                        z8 = A3.a.x(parcel, D5);
                        break;
                    case 18:
                        str8 = A3.a.q(parcel, D5);
                        break;
                    case 19:
                        str9 = A3.a.q(parcel, D5);
                        break;
                    case 20:
                        str10 = A3.a.q(parcel, D5);
                        break;
                    case 21:
                        z9 = A3.a.x(parcel, D5);
                        break;
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MY_MIC_LEVEL /* 22 */:
                        z10 = A3.a.x(parcel, D5);
                        break;
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_ON /* 23 */:
                        z11 = A3.a.x(parcel, D5);
                        break;
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_OFF /* 24 */:
                        str11 = A3.a.q(parcel, D5);
                        break;
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAKER_CTR_ON /* 25 */:
                        z12 = A3.a.x(parcel, D5);
                        break;
                    default:
                        A3.a.L(parcel, D5);
                        break;
                }
            } else {
                z13 = A3.a.x(parcel, D5);
            }
        }
        A3.a.v(parcel, M5);
        return new GameEntity(str, str2, str3, str4, str5, str6, uri, uri2, uri3, z5, z6, str7, i5, i6, i7, z7, z8, str8, str9, str10, z9, z10, z11, str11, z12, z13);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new GameEntity[i5];
    }
}
