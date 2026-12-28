package k4;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class S9 implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        java.lang.String str = null;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        boolean z9 = false;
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
                    z9 = A3.a.x(parcel, D9);
                    break;
                case 8:
                    str = A3.a.q(parcel, D9);
                    break;
                default:
                    A3.a.L(parcel, D9);
                    break;
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.internal.mlkit_vision_barcode.zzxq(i9, i10, i11, i12, i13, i14, z9, str);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.internal.mlkit_vision_barcode.zzxq[i9];
    }
}
