package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class r2 implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        com.google.android.gms.drive.metadata.internal.MetadataBundle metadataBundle = null;
        java.lang.String str = null;
        com.google.android.gms.drive.DriveId driveId = null;
        java.lang.Integer num = null;
        int i9 = 0;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 2) {
                metadataBundle = (com.google.android.gms.drive.metadata.internal.MetadataBundle) A3.a.p(parcel, D9, com.google.android.gms.drive.metadata.internal.MetadataBundle.CREATOR);
            } else if (w9 == 3) {
                i9 = A3.a.F(parcel, D9);
            } else if (w9 == 4) {
                str = A3.a.q(parcel, D9);
            } else if (w9 == 5) {
                driveId = (com.google.android.gms.drive.DriveId) A3.a.p(parcel, D9, com.google.android.gms.drive.DriveId.CREATOR);
            } else if (w9 != 6) {
                A3.a.L(parcel, D9);
            } else {
                num = A3.a.G(parcel, D9);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.internal.drive.zzu(metadataBundle, i9, str, driveId, num);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.internal.drive.zzu[i9];
    }
}
