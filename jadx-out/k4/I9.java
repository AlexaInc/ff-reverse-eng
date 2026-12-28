package k4;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class I9 implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        java.lang.String str = null;
        java.lang.String str2 = null;
        java.lang.String str3 = null;
        java.lang.String str4 = null;
        java.lang.String str5 = null;
        com.google.android.gms.internal.mlkit_vision_barcode.zzj zzjVar = null;
        com.google.android.gms.internal.mlkit_vision_barcode.zzj zzjVar2 = null;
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
                    zzjVar = (com.google.android.gms.internal.mlkit_vision_barcode.zzj) A3.a.p(parcel, D9, com.google.android.gms.internal.mlkit_vision_barcode.zzj.CREATOR);
                    break;
                case 8:
                    zzjVar2 = (com.google.android.gms.internal.mlkit_vision_barcode.zzj) A3.a.p(parcel, D9, com.google.android.gms.internal.mlkit_vision_barcode.zzj.CREATOR);
                    break;
                default:
                    A3.a.L(parcel, D9);
                    break;
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.internal.mlkit_vision_barcode.zzk(str, str2, str3, str4, str5, zzjVar, zzjVar2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.internal.mlkit_vision_barcode.zzk[i9];
    }
}
