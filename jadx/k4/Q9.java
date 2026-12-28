package k4;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.mlkit_vision_barcode.zzxr;
import com.google.android.gms.internal.mlkit_vision_barcode.zzxs;
import com.google.android.gms.internal.mlkit_vision_barcode.zzxt;
import com.google.android.gms.internal.mlkit_vision_barcode.zzxu;
import com.google.android.gms.internal.mlkit_vision_barcode.zzxv;
import com.google.android.gms.internal.mlkit_vision_barcode.zzxx;
import com.google.android.gms.internal.mlkit_vision_barcode.zzxy;
import com.google.android.gms.internal.mlkit_vision_barcode.zzxz;
import com.google.android.gms.internal.mlkit_vision_barcode.zzya;
import com.google.android.gms.internal.mlkit_vision_barcode.zzyb;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class Q9 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        String str = null;
        String str2 = null;
        byte[] bArr = null;
        Point[] pointArr = null;
        zzxu zzxuVar = null;
        zzxx zzxxVar = null;
        zzxy zzxyVar = null;
        zzya zzyaVar = null;
        zzxz zzxzVar = null;
        zzxv zzxvVar = null;
        zzxr zzxrVar = null;
        zzxs zzxsVar = null;
        zzxt zzxtVar = null;
        int i5 = 0;
        int i6 = 0;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            switch (A3.a.w(D5)) {
                case 1:
                    i5 = A3.a.F(parcel, D5);
                    break;
                case 2:
                    str = A3.a.q(parcel, D5);
                    break;
                case 3:
                    str2 = A3.a.q(parcel, D5);
                    break;
                case 4:
                    bArr = A3.a.g(parcel, D5);
                    break;
                case 5:
                    pointArr = (Point[]) A3.a.t(parcel, D5, Point.CREATOR);
                    break;
                case 6:
                    i6 = A3.a.F(parcel, D5);
                    break;
                case 7:
                    zzxuVar = (zzxu) A3.a.p(parcel, D5, zzxu.CREATOR);
                    break;
                case 8:
                    zzxxVar = (zzxx) A3.a.p(parcel, D5, zzxx.CREATOR);
                    break;
                case 9:
                    zzxyVar = (zzxy) A3.a.p(parcel, D5, zzxy.CREATOR);
                    break;
                case 10:
                    zzyaVar = (zzya) A3.a.p(parcel, D5, zzya.CREATOR);
                    break;
                case 11:
                    zzxzVar = (zzxz) A3.a.p(parcel, D5, zzxz.CREATOR);
                    break;
                case 12:
                    zzxvVar = (zzxv) A3.a.p(parcel, D5, zzxv.CREATOR);
                    break;
                case 13:
                    zzxrVar = (zzxr) A3.a.p(parcel, D5, zzxr.CREATOR);
                    break;
                case 14:
                    zzxsVar = (zzxs) A3.a.p(parcel, D5, zzxs.CREATOR);
                    break;
                case 15:
                    zzxtVar = (zzxt) A3.a.p(parcel, D5, zzxt.CREATOR);
                    break;
                default:
                    A3.a.L(parcel, D5);
                    break;
            }
        }
        A3.a.v(parcel, M5);
        return new zzyb(i5, str, str2, bArr, pointArr, i6, zzxuVar, zzxxVar, zzxyVar, zzyaVar, zzxzVar, zzxvVar, zzxrVar, zzxsVar, zzxtVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new zzyb[i5];
    }
}
