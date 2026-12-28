package k4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.mlkit_vision_barcode.zzxp;
import com.google.android.gms.internal.mlkit_vision_barcode.zzxs;
import com.google.android.gms.internal.mlkit_vision_barcode.zzxu;
import com.google.android.gms.internal.mlkit_vision_barcode.zzxw;
import com.google.android.gms.internal.mlkit_vision_barcode.zzxx;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class U9 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        zzxw zzxwVar = null;
        String str = null;
        String str2 = null;
        zzxx[] zzxxVarArr = null;
        zzxu[] zzxuVarArr = null;
        String[] strArr = null;
        zzxp[] zzxpVarArr = null;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            switch (A3.a.w(D5)) {
                case 1:
                    zzxwVar = (zzxw) A3.a.p(parcel, D5, zzxw.CREATOR);
                    break;
                case 2:
                    str = A3.a.q(parcel, D5);
                    break;
                case 3:
                    str2 = A3.a.q(parcel, D5);
                    break;
                case 4:
                    zzxxVarArr = (zzxx[]) A3.a.t(parcel, D5, zzxx.CREATOR);
                    break;
                case 5:
                    zzxuVarArr = (zzxu[]) A3.a.t(parcel, D5, zzxu.CREATOR);
                    break;
                case 6:
                    strArr = A3.a.r(parcel, D5);
                    break;
                case 7:
                    zzxpVarArr = (zzxp[]) A3.a.t(parcel, D5, zzxp.CREATOR);
                    break;
                default:
                    A3.a.L(parcel, D5);
                    break;
            }
        }
        A3.a.v(parcel, M5);
        return new zzxs(zzxwVar, str, str2, zzxxVarArr, zzxuVarArr, strArr, zzxpVarArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new zzxs[i5];
    }
}
