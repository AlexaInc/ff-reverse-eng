package K3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.drive.events.zzr;
import com.google.android.gms.internal.drive.zzh;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        zzh zzhVar = null;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            if (A3.a.w(D5) != 2) {
                A3.a.L(parcel, D5);
            } else {
                zzhVar = (zzh) A3.a.p(parcel, D5, zzh.CREATOR);
            }
        }
        A3.a.v(parcel, M5);
        return new zzr(zzhVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new zzr[i5];
    }
}
