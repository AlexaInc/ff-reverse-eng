package J3;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class b implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        android.os.ParcelFileDescriptor parcelFileDescriptor = null;
        com.google.android.gms.drive.DriveId driveId = null;
        java.lang.String str = null;
        int i9 = 0;
        int i10 = 0;
        boolean z9 = false;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 2) {
                parcelFileDescriptor = (android.os.ParcelFileDescriptor) A3.a.p(parcel, D9, android.os.ParcelFileDescriptor.CREATOR);
            } else if (w9 == 3) {
                i9 = A3.a.F(parcel, D9);
            } else if (w9 == 4) {
                i10 = A3.a.F(parcel, D9);
            } else if (w9 == 5) {
                driveId = (com.google.android.gms.drive.DriveId) A3.a.p(parcel, D9, com.google.android.gms.drive.DriveId.CREATOR);
            } else if (w9 == 7) {
                z9 = A3.a.x(parcel, D9);
            } else if (w9 != 8) {
                A3.a.L(parcel, D9);
            } else {
                str = A3.a.q(parcel, D9);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.drive.Contents(parcelFileDescriptor, i9, i10, driveId, z9, str);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.drive.Contents[i9];
    }
}
