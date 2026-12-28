package J3;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class f implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        java.lang.String str = null;
        java.lang.String str2 = null;
        java.lang.String str3 = null;
        java.lang.String str4 = null;
        boolean z9 = false;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 2) {
                str = A3.a.q(parcel, D9);
            } else if (w9 == 3) {
                str2 = A3.a.q(parcel, D9);
            } else if (w9 == 4) {
                str3 = A3.a.q(parcel, D9);
            } else if (w9 == 5) {
                z9 = A3.a.x(parcel, D9);
            } else if (w9 != 6) {
                A3.a.L(parcel, D9);
            } else {
                str4 = A3.a.q(parcel, D9);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.drive.UserMetadata(str, str2, str3, z9, str4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.drive.UserMetadata[i9];
    }
}
