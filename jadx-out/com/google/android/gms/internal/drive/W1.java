package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class W1 implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        com.google.android.gms.drive.DriveId driveId = null;
        com.google.android.gms.drive.metadata.internal.MetadataBundle metadataBundle = null;
        com.google.android.gms.drive.Contents contents = null;
        java.lang.String str = null;
        boolean z9 = false;
        int i9 = 0;
        int i10 = 0;
        boolean z10 = false;
        boolean z11 = true;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            switch (A3.a.w(D9)) {
                case 2:
                    driveId = (com.google.android.gms.drive.DriveId) A3.a.p(parcel, D9, com.google.android.gms.drive.DriveId.CREATOR);
                    break;
                case 3:
                    metadataBundle = (com.google.android.gms.drive.metadata.internal.MetadataBundle) A3.a.p(parcel, D9, com.google.android.gms.drive.metadata.internal.MetadataBundle.CREATOR);
                    break;
                case 4:
                    contents = (com.google.android.gms.drive.Contents) A3.a.p(parcel, D9, com.google.android.gms.drive.Contents.CREATOR);
                    break;
                case 5:
                    z9 = A3.a.x(parcel, D9);
                    break;
                case 6:
                    str = A3.a.q(parcel, D9);
                    break;
                case 7:
                    i9 = A3.a.F(parcel, D9);
                    break;
                case 8:
                    i10 = A3.a.F(parcel, D9);
                    break;
                case 9:
                    z10 = A3.a.x(parcel, D9);
                    break;
                case 10:
                    z11 = A3.a.x(parcel, D9);
                    break;
                default:
                    A3.a.L(parcel, D9);
                    break;
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.internal.drive.zzm(driveId, metadataBundle, contents, z9, str, i9, i10, z10, z11);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.internal.drive.zzm[i9];
    }
}
