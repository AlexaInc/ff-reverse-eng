package k4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.mlkit_vision_barcode.zzxq;
import com.google.android.gms.internal.mlkit_vision_barcode.zzxr;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class T9 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        zzxq zzxqVar = null;
        zzxq zzxqVar2 = null;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            switch (A3.a.w(D5)) {
                case 1:
                    str = A3.a.q(parcel, D5);
                    break;
                case 2:
                    str2 = A3.a.q(parcel, D5);
                    break;
                case 3:
                    str3 = A3.a.q(parcel, D5);
                    break;
                case 4:
                    str4 = A3.a.q(parcel, D5);
                    break;
                case 5:
                    str5 = A3.a.q(parcel, D5);
                    break;
                case 6:
                    zzxqVar = (zzxq) A3.a.p(parcel, D5, zzxq.CREATOR);
                    break;
                case 7:
                    zzxqVar2 = (zzxq) A3.a.p(parcel, D5, zzxq.CREATOR);
                    break;
                default:
                    A3.a.L(parcel, D5);
                    break;
            }
        }
        A3.a.v(parcel, M5);
        return new zzxr(str, str2, str3, str4, str5, zzxqVar, zzxqVar2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new zzxr[i5];
    }
}
