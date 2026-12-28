package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.zav;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        ConnectionResult connectionResult = null;
        zav zavVar = null;
        int i5 = 0;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            int w5 = A3.a.w(D5);
            if (w5 == 1) {
                i5 = A3.a.F(parcel, D5);
            } else if (w5 == 2) {
                connectionResult = (ConnectionResult) A3.a.p(parcel, D5, ConnectionResult.CREATOR);
            } else if (w5 != 3) {
                A3.a.L(parcel, D5);
            } else {
                zavVar = (zav) A3.a.p(parcel, D5, zav.CREATOR);
            }
        }
        A3.a.v(parcel, M5);
        return new zak(i5, connectionResult, zavVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new zak[i5];
    }
}
