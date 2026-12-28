package k4;

/* renamed from: k4.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C2422d implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        java.lang.String str = null;
        java.lang.String str2 = null;
        java.lang.String str3 = null;
        java.lang.String str4 = null;
        java.lang.String str5 = null;
        java.lang.String str6 = null;
        java.lang.String str7 = null;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            switch (A3.a.w(D9)) {
                case 2:
                    str = A3.a.q(parcel, D9);
                    break;
                case 3:
                    str2 = A3.a.q(parcel, D9);
                    break;
                case 4:
                    str3 = A3.a.q(parcel, D9);
                    break;
                case 5:
                    str4 = A3.a.q(parcel, D9);
                    break;
                case 6:
                    str5 = A3.a.q(parcel, D9);
                    break;
                case 7:
                    str6 = A3.a.q(parcel, D9);
                    break;
                case 8:
                    str7 = A3.a.q(parcel, D9);
                    break;
                default:
                    A3.a.L(parcel, D9);
                    break;
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.internal.mlkit_vision_barcode.zzp(str, str2, str3, str4, str5, str6, str7);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.internal.mlkit_vision_barcode.zzp[i9];
    }
}
