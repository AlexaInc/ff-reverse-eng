package k4;

/* renamed from: k4.n, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C2532n implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        long j9 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 2) {
                i9 = A3.a.F(parcel, D9);
            } else if (w9 == 3) {
                i10 = A3.a.F(parcel, D9);
            } else if (w9 == 4) {
                i11 = A3.a.F(parcel, D9);
            } else if (w9 == 5) {
                j9 = A3.a.H(parcel, D9);
            } else if (w9 != 6) {
                A3.a.L(parcel, D9);
            } else {
                i12 = A3.a.F(parcel, D9);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.internal.mlkit_vision_barcode.zzan(i9, i10, i11, j9, i12);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.internal.mlkit_vision_barcode.zzan[i9];
    }
}
