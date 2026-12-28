package k4;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class V9 implements android.os.Parcelable.Creator {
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
        java.lang.String str8 = null;
        java.lang.String str9 = null;
        java.lang.String str10 = null;
        java.lang.String str11 = null;
        java.lang.String str12 = null;
        java.lang.String str13 = null;
        java.lang.String str14 = null;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            switch (A3.a.w(D9)) {
                case 1:
                    str = A3.a.q(parcel, D9);
                    break;
                case 2:
                    str2 = A3.a.q(parcel, D9);
                    break;
                case 3:
                    str3 = A3.a.q(parcel, D9);
                    break;
                case 4:
                    str4 = A3.a.q(parcel, D9);
                    break;
                case 5:
                    str5 = A3.a.q(parcel, D9);
                    break;
                case 6:
                    str6 = A3.a.q(parcel, D9);
                    break;
                case 7:
                    str7 = A3.a.q(parcel, D9);
                    break;
                case 8:
                    str8 = A3.a.q(parcel, D9);
                    break;
                case 9:
                    str9 = A3.a.q(parcel, D9);
                    break;
                case 10:
                    str10 = A3.a.q(parcel, D9);
                    break;
                case 11:
                    str11 = A3.a.q(parcel, D9);
                    break;
                case 12:
                    str12 = A3.a.q(parcel, D9);
                    break;
                case 13:
                    str13 = A3.a.q(parcel, D9);
                    break;
                case 14:
                    str14 = A3.a.q(parcel, D9);
                    break;
                default:
                    A3.a.L(parcel, D9);
                    break;
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.internal.mlkit_vision_barcode.zzxt(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.internal.mlkit_vision_barcode.zzxt[i9];
    }
}
