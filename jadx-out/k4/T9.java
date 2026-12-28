package k4;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class T9 implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        java.lang.String str = null;
        java.lang.String str2 = null;
        java.lang.String str3 = null;
        java.lang.String str4 = null;
        java.lang.String str5 = null;
        com.google.android.gms.internal.mlkit_vision_barcode.zzxq zzxqVar = null;
        com.google.android.gms.internal.mlkit_vision_barcode.zzxq zzxqVar2 = null;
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
                    zzxqVar = (com.google.android.gms.internal.mlkit_vision_barcode.zzxq) A3.a.p(parcel, D9, com.google.android.gms.internal.mlkit_vision_barcode.zzxq.CREATOR);
                    break;
                case 7:
                    zzxqVar2 = (com.google.android.gms.internal.mlkit_vision_barcode.zzxq) A3.a.p(parcel, D9, com.google.android.gms.internal.mlkit_vision_barcode.zzxq.CREATOR);
                    break;
                default:
                    A3.a.L(parcel, D9);
                    break;
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.internal.mlkit_vision_barcode.zzxr(str, str2, str3, str4, str5, zzxqVar, zzxqVar2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.internal.mlkit_vision_barcode.zzxr[i9];
    }
}
