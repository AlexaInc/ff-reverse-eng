package k4;

/* renamed from: k4.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C2433e implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        java.lang.String str = null;
        int i9 = 0;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 2) {
                i9 = A3.a.F(parcel, D9);
            } else if (w9 != 3) {
                A3.a.L(parcel, D9);
            } else {
                str = A3.a.q(parcel, D9);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.internal.mlkit_vision_barcode.zzq(i9, str);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.internal.mlkit_vision_barcode.zzq[i9];
    }
}
