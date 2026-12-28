package Z3;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class a implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        boolean[] zArr = null;
        boolean[] zArr2 = null;
        boolean z9 = false;
        boolean z10 = false;
        boolean z11 = false;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 1) {
                z9 = A3.a.x(parcel, D9);
            } else if (w9 == 2) {
                z10 = A3.a.x(parcel, D9);
            } else if (w9 == 3) {
                z11 = A3.a.x(parcel, D9);
            } else if (w9 == 4) {
                zArr = A3.a.e(parcel, D9);
            } else if (w9 != 5) {
                A3.a.L(parcel, D9);
            } else {
                zArr2 = A3.a.e(parcel, D9);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.games.video.VideoCapabilities(z9, z10, z11, zArr, zArr2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.games.video.VideoCapabilities[i9];
    }
}
