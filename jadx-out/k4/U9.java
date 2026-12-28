package k4;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class U9 implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        com.google.android.gms.internal.mlkit_vision_barcode.zzxw zzxwVar = null;
        java.lang.String str = null;
        java.lang.String str2 = null;
        com.google.android.gms.internal.mlkit_vision_barcode.zzxx[] zzxxVarArr = null;
        com.google.android.gms.internal.mlkit_vision_barcode.zzxu[] zzxuVarArr = null;
        java.lang.String[] strArr = null;
        com.google.android.gms.internal.mlkit_vision_barcode.zzxp[] zzxpVarArr = null;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            switch (A3.a.w(D9)) {
                case 1:
                    zzxwVar = (com.google.android.gms.internal.mlkit_vision_barcode.zzxw) A3.a.p(parcel, D9, com.google.android.gms.internal.mlkit_vision_barcode.zzxw.CREATOR);
                    break;
                case 2:
                    str = A3.a.q(parcel, D9);
                    break;
                case 3:
                    str2 = A3.a.q(parcel, D9);
                    break;
                case 4:
                    zzxxVarArr = (com.google.android.gms.internal.mlkit_vision_barcode.zzxx[]) A3.a.t(parcel, D9, com.google.android.gms.internal.mlkit_vision_barcode.zzxx.CREATOR);
                    break;
                case 5:
                    zzxuVarArr = (com.google.android.gms.internal.mlkit_vision_barcode.zzxu[]) A3.a.t(parcel, D9, com.google.android.gms.internal.mlkit_vision_barcode.zzxu.CREATOR);
                    break;
                case 6:
                    strArr = A3.a.r(parcel, D9);
                    break;
                case 7:
                    zzxpVarArr = (com.google.android.gms.internal.mlkit_vision_barcode.zzxp[]) A3.a.t(parcel, D9, com.google.android.gms.internal.mlkit_vision_barcode.zzxp.CREATOR);
                    break;
                default:
                    A3.a.L(parcel, D9);
                    break;
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.internal.mlkit_vision_barcode.zzxs(zzxwVar, str, str2, zzxxVarArr, zzxuVarArr, strArr, zzxpVarArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.internal.mlkit_vision_barcode.zzxs[i9];
    }
}
