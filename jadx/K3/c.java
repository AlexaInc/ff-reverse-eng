package K3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.drive.events.zzo;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        DataHolder dataHolder = null;
        boolean z5 = false;
        int i5 = 0;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            int w5 = A3.a.w(D5);
            if (w5 == 2) {
                dataHolder = (DataHolder) A3.a.p(parcel, D5, DataHolder.CREATOR);
            } else if (w5 == 3) {
                z5 = A3.a.x(parcel, D5);
            } else if (w5 != 4) {
                A3.a.L(parcel, D5);
            } else {
                i5 = A3.a.F(parcel, D5);
            }
        }
        A3.a.v(parcel, M5);
        return new zzo(dataHolder, z5, i5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new zzo[i5];
    }
}
