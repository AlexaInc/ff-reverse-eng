package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class B implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        java.lang.String str = null;
        java.lang.String[] strArr = null;
        com.google.android.gms.drive.DriveId driveId = null;
        com.google.android.gms.drive.query.internal.FilterHolder filterHolder = null;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 2) {
                str = A3.a.q(parcel, D9);
            } else if (w9 == 3) {
                strArr = A3.a.r(parcel, D9);
            } else if (w9 == 4) {
                driveId = (com.google.android.gms.drive.DriveId) A3.a.p(parcel, D9, com.google.android.gms.drive.DriveId.CREATOR);
            } else if (w9 != 5) {
                A3.a.L(parcel, D9);
            } else {
                filterHolder = (com.google.android.gms.drive.query.internal.FilterHolder) A3.a.p(parcel, D9, com.google.android.gms.drive.query.internal.FilterHolder.CREATOR);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.internal.drive.zzgm(str, strArr, driveId, filterHolder);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.internal.drive.zzgm[i9];
    }
}
