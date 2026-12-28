package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class h implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        String str = null;
        PendingIntent pendingIntent = null;
        ConnectionResult connectionResult = null;
        int i5 = 0;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            int w5 = A3.a.w(D5);
            if (w5 == 1) {
                i5 = A3.a.F(parcel, D5);
            } else if (w5 == 2) {
                str = A3.a.q(parcel, D5);
            } else if (w5 == 3) {
                pendingIntent = (PendingIntent) A3.a.p(parcel, D5, PendingIntent.CREATOR);
            } else if (w5 != 4) {
                A3.a.L(parcel, D5);
            } else {
                connectionResult = (ConnectionResult) A3.a.p(parcel, D5, ConnectionResult.CREATOR);
            }
        }
        A3.a.v(parcel, M5);
        return new Status(i5, str, pendingIntent, connectionResult);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new Status[i5];
    }
}
