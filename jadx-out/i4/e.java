package i4;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class e implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        java.lang.String str = null;
        double d9 = 0.0d;
        double d10 = 0.0d;
        long j9 = 0;
        int i9 = 0;
        short s9 = 0;
        float f9 = 0.0f;
        int i10 = 0;
        int i11 = -1;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            switch (A3.a.w(D9)) {
                case 1:
                    str = A3.a.q(parcel, D9);
                    break;
                case 2:
                    j9 = A3.a.H(parcel, D9);
                    break;
                case 3:
                    s9 = A3.a.J(parcel, D9);
                    break;
                case 4:
                    d9 = A3.a.z(parcel, D9);
                    break;
                case 5:
                    d10 = A3.a.z(parcel, D9);
                    break;
                case 6:
                    f9 = A3.a.B(parcel, D9);
                    break;
                case 7:
                    i9 = A3.a.F(parcel, D9);
                    break;
                case 8:
                    i10 = A3.a.F(parcel, D9);
                    break;
                case 9:
                    i11 = A3.a.F(parcel, D9);
                    break;
                default:
                    A3.a.L(parcel, D9);
                    break;
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.internal.location.zzbe(str, i9, s9, d9, d10, f9, j9, i10, i11);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.internal.location.zzbe[i9];
    }
}
