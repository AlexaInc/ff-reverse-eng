package J3;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class d implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        java.lang.String str = null;
        long j9 = 0;
        long j10 = 0;
        int i9 = -1;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 2) {
                str = A3.a.q(parcel, D9);
            } else if (w9 == 3) {
                j9 = A3.a.H(parcel, D9);
            } else if (w9 == 4) {
                j10 = A3.a.H(parcel, D9);
            } else if (w9 != 5) {
                A3.a.L(parcel, D9);
            } else {
                i9 = A3.a.F(parcel, D9);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.drive.DriveId(str, j9, j10, i9);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.drive.DriveId[i9];
    }
}
