package k4;

/* renamed from: k4.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C2411c implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        double d9 = 0.0d;
        double d10 = 0.0d;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 2) {
                d9 = A3.a.z(parcel, D9);
            } else if (w9 != 3) {
                A3.a.L(parcel, D9);
            } else {
                d10 = A3.a.z(parcel, D9);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.internal.mlkit_vision_barcode.zzo(d9, d10);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.internal.mlkit_vision_barcode.zzo[i9];
    }
}
