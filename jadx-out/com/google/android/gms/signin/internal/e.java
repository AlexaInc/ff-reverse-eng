package com.google.android.gms.signin.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class e implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        com.google.android.gms.common.ConnectionResult connectionResult = null;
        com.google.android.gms.common.internal.zav zavVar = null;
        int i9 = 0;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 1) {
                i9 = A3.a.F(parcel, D9);
            } else if (w9 == 2) {
                connectionResult = (com.google.android.gms.common.ConnectionResult) A3.a.p(parcel, D9, com.google.android.gms.common.ConnectionResult.CREATOR);
            } else if (w9 != 3) {
                A3.a.L(parcel, D9);
            } else {
                zavVar = (com.google.android.gms.common.internal.zav) A3.a.p(parcel, D9, com.google.android.gms.common.internal.zav.CREATOR);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.signin.internal.zak(i9, connectionResult, zavVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.signin.internal.zak[i9];
    }
}
