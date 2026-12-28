package k4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.mlkit_vision_barcode.zzxt;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class V9 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        String str12 = null;
        String str13 = null;
        String str14 = null;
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
                    str6 = A3.a.q(parcel, D5);
                    break;
                case 7:
                    str7 = A3.a.q(parcel, D5);
                    break;
                case 8:
                    str8 = A3.a.q(parcel, D5);
                    break;
                case 9:
                    str9 = A3.a.q(parcel, D5);
                    break;
                case 10:
                    str10 = A3.a.q(parcel, D5);
                    break;
                case 11:
                    str11 = A3.a.q(parcel, D5);
                    break;
                case 12:
                    str12 = A3.a.q(parcel, D5);
                    break;
                case 13:
                    str13 = A3.a.q(parcel, D5);
                    break;
                case 14:
                    str14 = A3.a.q(parcel, D5);
                    break;
                default:
                    A3.a.L(parcel, D5);
                    break;
            }
        }
        A3.a.v(parcel, M5);
        return new zzxt(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new zzxt[i5];
    }
}
