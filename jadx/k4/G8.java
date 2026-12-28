package k4;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.mlkit_vision_barcode.zzk;
import com.google.android.gms.internal.mlkit_vision_barcode.zzl;
import com.google.android.gms.internal.mlkit_vision_barcode.zzm;
import com.google.android.gms.internal.mlkit_vision_barcode.zzn;
import com.google.android.gms.internal.mlkit_vision_barcode.zzo;
import com.google.android.gms.internal.mlkit_vision_barcode.zzq;
import com.google.android.gms.internal.mlkit_vision_barcode.zzr;
import com.google.android.gms.internal.mlkit_vision_barcode.zzs;
import com.google.android.gms.internal.mlkit_vision_barcode.zzt;
import com.google.android.gms.internal.mlkit_vision_barcode.zzu;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class G8 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        double d5 = 0.0d;
        String str = null;
        String str2 = null;
        Point[] pointArr = null;
        zzn zznVar = null;
        zzq zzqVar = null;
        zzr zzrVar = null;
        zzt zztVar = null;
        zzs zzsVar = null;
        zzo zzoVar = null;
        zzk zzkVar = null;
        zzl zzlVar = null;
        zzm zzmVar = null;
        byte[] bArr = null;
        int i5 = 0;
        int i6 = 0;
        boolean z5 = false;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            switch (A3.a.w(D5)) {
                case 2:
                    i5 = A3.a.F(parcel, D5);
                    break;
                case 3:
                    str = A3.a.q(parcel, D5);
                    break;
                case 4:
                    str2 = A3.a.q(parcel, D5);
                    break;
                case 5:
                    i6 = A3.a.F(parcel, D5);
                    break;
                case 6:
                    pointArr = (Point[]) A3.a.t(parcel, D5, Point.CREATOR);
                    break;
                case 7:
                    zznVar = (zzn) A3.a.p(parcel, D5, zzn.CREATOR);
                    break;
                case 8:
                    zzqVar = (zzq) A3.a.p(parcel, D5, zzq.CREATOR);
                    break;
                case 9:
                    zzrVar = (zzr) A3.a.p(parcel, D5, zzr.CREATOR);
                    break;
                case 10:
                    zztVar = (zzt) A3.a.p(parcel, D5, zzt.CREATOR);
                    break;
                case 11:
                    zzsVar = (zzs) A3.a.p(parcel, D5, zzs.CREATOR);
                    break;
                case 12:
                    zzoVar = (zzo) A3.a.p(parcel, D5, zzo.CREATOR);
                    break;
                case 13:
                    zzkVar = (zzk) A3.a.p(parcel, D5, zzk.CREATOR);
                    break;
                case 14:
                    zzlVar = (zzl) A3.a.p(parcel, D5, zzl.CREATOR);
                    break;
                case 15:
                    zzmVar = (zzm) A3.a.p(parcel, D5, zzm.CREATOR);
                    break;
                case 16:
                    bArr = A3.a.g(parcel, D5);
                    break;
                case 17:
                    z5 = A3.a.x(parcel, D5);
                    break;
                case 18:
                    d5 = A3.a.z(parcel, D5);
                    break;
                default:
                    A3.a.L(parcel, D5);
                    break;
            }
        }
        A3.a.v(parcel, M5);
        return new zzu(i5, str, str2, i6, pointArr, zznVar, zzqVar, zzrVar, zztVar, zzsVar, zzoVar, zzkVar, zzlVar, zzmVar, bArr, z5, d5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new zzu[i5];
    }
}
