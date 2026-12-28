package com.google.android.gms.drive.query.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class h implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        com.google.android.gms.drive.query.internal.FilterHolder filterHolder = null;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            if (A3.a.w(D9) != 1) {
                A3.a.L(parcel, D9);
            } else {
                filterHolder = (com.google.android.gms.drive.query.internal.FilterHolder) A3.a.p(parcel, D9, com.google.android.gms.drive.query.internal.FilterHolder.CREATOR);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.drive.query.internal.zzv(filterHolder);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.drive.query.internal.zzv[i9];
    }
}
