package com.google.android.gms.location;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class h implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        java.lang.String str = "";
        java.util.ArrayList arrayList = null;
        android.app.PendingIntent pendingIntent = null;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 1) {
                arrayList = A3.a.s(parcel, D9);
            } else if (w9 == 2) {
                pendingIntent = (android.app.PendingIntent) A3.a.p(parcel, D9, android.app.PendingIntent.CREATOR);
            } else if (w9 != 3) {
                A3.a.L(parcel, D9);
            } else {
                str = A3.a.q(parcel, D9);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.location.zzbq(arrayList, pendingIntent, str);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.location.zzbq[i9];
    }
}
