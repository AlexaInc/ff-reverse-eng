package com.google.android.gms.common.api;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class h implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        java.lang.String str = null;
        android.app.PendingIntent pendingIntent = null;
        com.google.android.gms.common.ConnectionResult connectionResult = null;
        int i9 = 0;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 1) {
                i9 = A3.a.F(parcel, D9);
            } else if (w9 == 2) {
                str = A3.a.q(parcel, D9);
            } else if (w9 == 3) {
                pendingIntent = (android.app.PendingIntent) A3.a.p(parcel, D9, android.app.PendingIntent.CREATOR);
            } else if (w9 != 4) {
                A3.a.L(parcel, D9);
            } else {
                connectionResult = (com.google.android.gms.common.ConnectionResult) A3.a.p(parcel, D9, com.google.android.gms.common.ConnectionResult.CREATOR);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.common.api.Status(i9, str, pendingIntent, connectionResult);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.common.api.Status[i9];
    }
}
