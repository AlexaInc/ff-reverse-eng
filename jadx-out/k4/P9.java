package k4;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class P9 implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        com.google.android.gms.internal.mlkit_vision_barcode.zzp zzpVar = null;
        java.lang.String str = null;
        java.lang.String str2 = null;
        com.google.android.gms.internal.mlkit_vision_barcode.zzq[] zzqVarArr = null;
        com.google.android.gms.internal.mlkit_vision_barcode.zzn[] zznVarArr = null;
        java.lang.String[] strArr = null;
        com.google.android.gms.internal.mlkit_vision_barcode.zzi[] zziVarArr = null;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            switch (A3.a.w(D9)) {
                case 2:
                    zzpVar = (com.google.android.gms.internal.mlkit_vision_barcode.zzp) A3.a.p(parcel, D9, com.google.android.gms.internal.mlkit_vision_barcode.zzp.CREATOR);
                    break;
                case 3:
                    str = A3.a.q(parcel, D9);
                    break;
                case 4:
                    str2 = A3.a.q(parcel, D9);
                    break;
                case 5:
                    zzqVarArr = (com.google.android.gms.internal.mlkit_vision_barcode.zzq[]) A3.a.t(parcel, D9, com.google.android.gms.internal.mlkit_vision_barcode.zzq.CREATOR);
                    break;
                case 6:
                    zznVarArr = (com.google.android.gms.internal.mlkit_vision_barcode.zzn[]) A3.a.t(parcel, D9, com.google.android.gms.internal.mlkit_vision_barcode.zzn.CREATOR);
                    break;
                case 7:
                    strArr = A3.a.r(parcel, D9);
                    break;
                case 8:
                    zziVarArr = (com.google.android.gms.internal.mlkit_vision_barcode.zzi[]) A3.a.t(parcel, D9, com.google.android.gms.internal.mlkit_vision_barcode.zzi.CREATOR);
                    break;
                default:
                    A3.a.L(parcel, D9);
                    break;
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.internal.mlkit_vision_barcode.zzl(zzpVar, str, str2, zzqVarArr, zznVarArr, strArr, zziVarArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.internal.mlkit_vision_barcode.zzl[i9];
    }
}
