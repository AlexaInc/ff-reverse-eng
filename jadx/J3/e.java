package J3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.drive.zzr;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        String str = null;
        String str2 = null;
        String str3 = null;
        int i5 = 0;
        int i6 = 0;
        boolean z5 = false;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            switch (A3.a.w(D5)) {
                case 2:
                    str = A3.a.q(parcel, D5);
                    break;
                case 3:
                    i5 = A3.a.F(parcel, D5);
                    break;
                case 4:
                    str2 = A3.a.q(parcel, D5);
                    break;
                case 5:
                    str3 = A3.a.q(parcel, D5);
                    break;
                case 6:
                    i6 = A3.a.F(parcel, D5);
                    break;
                case 7:
                    z5 = A3.a.x(parcel, D5);
                    break;
                default:
                    A3.a.L(parcel, D5);
                    break;
            }
        }
        A3.a.v(parcel, M5);
        return new zzr(str, i5, str2, str3, i6, z5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new zzr[i5];
    }
}
