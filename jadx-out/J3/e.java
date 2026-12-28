package J3;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class e implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        java.lang.String str = null;
        java.lang.String str2 = null;
        java.lang.String str3 = null;
        int i9 = 0;
        int i10 = 0;
        boolean z9 = false;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            switch (A3.a.w(D9)) {
                case 2:
                    str = A3.a.q(parcel, D9);
                    break;
                case 3:
                    i9 = A3.a.F(parcel, D9);
                    break;
                case 4:
                    str2 = A3.a.q(parcel, D9);
                    break;
                case 5:
                    str3 = A3.a.q(parcel, D9);
                    break;
                case 6:
                    i10 = A3.a.F(parcel, D9);
                    break;
                case 7:
                    z9 = A3.a.x(parcel, D9);
                    break;
                default:
                    A3.a.L(parcel, D9);
                    break;
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.drive.zzr(str, i9, str2, str3, i10, z9);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.drive.zzr[i9];
    }
}
