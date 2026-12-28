package k4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.mlkit_vision_barcode.zzi;
import com.google.android.gms.internal.mlkit_vision_barcode.zzl;
import com.google.android.gms.internal.mlkit_vision_barcode.zzn;
import com.google.android.gms.internal.mlkit_vision_barcode.zzp;
import com.google.android.gms.internal.mlkit_vision_barcode.zzq;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class P9 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        zzp zzpVar = null;
        String str = null;
        String str2 = null;
        zzq[] zzqVarArr = null;
        zzn[] zznVarArr = null;
        String[] strArr = null;
        zzi[] zziVarArr = null;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            switch (A3.a.w(D5)) {
                case 2:
                    zzpVar = (zzp) A3.a.p(parcel, D5, zzp.CREATOR);
                    break;
                case 3:
                    str = A3.a.q(parcel, D5);
                    break;
                case 4:
                    str2 = A3.a.q(parcel, D5);
                    break;
                case 5:
                    zzqVarArr = (zzq[]) A3.a.t(parcel, D5, zzq.CREATOR);
                    break;
                case 6:
                    zznVarArr = (zzn[]) A3.a.t(parcel, D5, zzn.CREATOR);
                    break;
                case 7:
                    strArr = A3.a.r(parcel, D5);
                    break;
                case 8:
                    zziVarArr = (zzi[]) A3.a.t(parcel, D5, zzi.CREATOR);
                    break;
                default:
                    A3.a.L(parcel, D5);
                    break;
            }
        }
        A3.a.v(parcel, M5);
        return new zzl(zzpVar, str, str2, zzqVarArr, zznVarArr, strArr, zziVarArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new zzl[i5];
    }
}
