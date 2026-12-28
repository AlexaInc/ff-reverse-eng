package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.FF.voiceengine.FFVoiceConst;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        long j5 = 0;
        zzbo[] zzboVarArr = null;
        int i5 = FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF;
        int i6 = 1;
        int i7 = 1;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            int w5 = A3.a.w(D5);
            if (w5 == 1) {
                i6 = A3.a.F(parcel, D5);
            } else if (w5 == 2) {
                i7 = A3.a.F(parcel, D5);
            } else if (w5 == 3) {
                j5 = A3.a.H(parcel, D5);
            } else if (w5 == 4) {
                i5 = A3.a.F(parcel, D5);
            } else if (w5 != 5) {
                A3.a.L(parcel, D5);
            } else {
                zzboVarArr = (zzbo[]) A3.a.t(parcel, D5, zzbo.CREATOR);
            }
        }
        A3.a.v(parcel, M5);
        return new LocationAvailability(i5, i6, i7, j5, zzboVarArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object[] newArray(int i5) {
        return new LocationAvailability[i5];
    }
}
