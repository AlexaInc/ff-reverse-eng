package com.google.android.gms.location;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class b implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        long j9 = 0;
        com.google.android.gms.location.zzbo[] zzboVarArr = null;
        int i9 = com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF;
        int i10 = 1;
        int i11 = 1;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 1) {
                i10 = A3.a.F(parcel, D9);
            } else if (w9 == 2) {
                i11 = A3.a.F(parcel, D9);
            } else if (w9 == 3) {
                j9 = A3.a.H(parcel, D9);
            } else if (w9 == 4) {
                i9 = A3.a.F(parcel, D9);
            } else if (w9 != 5) {
                A3.a.L(parcel, D9);
            } else {
                zzboVarArr = (com.google.android.gms.location.zzbo[]) A3.a.t(parcel, D9, com.google.android.gms.location.zzbo.CREATOR);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.location.LocationAvailability(i9, i10, i11, j9, zzboVarArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.location.LocationAvailability[i9];
    }
}
