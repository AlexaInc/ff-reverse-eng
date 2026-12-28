package p4;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class k implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        boolean z9 = false;
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        boolean z14 = false;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            switch (A3.a.w(D9)) {
                case 1:
                    z9 = A3.a.x(parcel, D9);
                    break;
                case 2:
                    z10 = A3.a.x(parcel, D9);
                    break;
                case 3:
                    z11 = A3.a.x(parcel, D9);
                    break;
                case 4:
                    z12 = A3.a.x(parcel, D9);
                    break;
                case 5:
                    z13 = A3.a.x(parcel, D9);
                    break;
                case 6:
                    z14 = A3.a.x(parcel, D9);
                    break;
                default:
                    A3.a.L(parcel, D9);
                    break;
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.location.LocationSettingsStates(z9, z10, z11, z12, z13, z14);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.location.LocationSettingsStates[i9];
    }
}
