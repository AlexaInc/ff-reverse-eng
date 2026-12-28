package p4;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class l implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        boolean z9 = false;
        int i16 = 0;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            switch (A3.a.w(D9)) {
                case 1:
                    i9 = A3.a.F(parcel, D9);
                    break;
                case 2:
                    i10 = A3.a.F(parcel, D9);
                    break;
                case 3:
                    i11 = A3.a.F(parcel, D9);
                    break;
                case 4:
                    i12 = A3.a.F(parcel, D9);
                    break;
                case 5:
                    i13 = A3.a.F(parcel, D9);
                    break;
                case 6:
                    i14 = A3.a.F(parcel, D9);
                    break;
                case 7:
                    i15 = A3.a.F(parcel, D9);
                    break;
                case 8:
                    z9 = A3.a.x(parcel, D9);
                    break;
                case 9:
                    i16 = A3.a.F(parcel, D9);
                    break;
                default:
                    A3.a.L(parcel, D9);
                    break;
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.location.SleepClassifyEvent(i9, i10, i11, i12, i13, i14, i15, z9, i16);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.location.SleepClassifyEvent[i9];
    }
}
