package D3;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class i implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        java.lang.Long l9 = null;
        java.lang.Long l10 = null;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 1) {
                i9 = A3.a.F(parcel, D9);
            } else if (w9 == 2) {
                i10 = A3.a.F(parcel, D9);
            } else if (w9 == 3) {
                l9 = A3.a.I(parcel, D9);
            } else if (w9 == 4) {
                l10 = A3.a.I(parcel, D9);
            } else if (w9 != 5) {
                A3.a.L(parcel, D9);
            } else {
                i11 = A3.a.F(parcel, D9);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.common.moduleinstall.ModuleInstallStatusUpdate(i9, i10, l9, l10, i11);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.common.moduleinstall.ModuleInstallStatusUpdate[i9];
    }
}
