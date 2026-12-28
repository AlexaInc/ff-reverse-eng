package K3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.drive.events.zzv;
import com.google.android.gms.internal.drive.zzh;
import java.util.ArrayList;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class f implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        ArrayList arrayList = null;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            if (A3.a.w(D5) != 3) {
                A3.a.L(parcel, D5);
            } else {
                arrayList = A3.a.u(parcel, D5, zzh.CREATOR);
            }
        }
        A3.a.v(parcel, M5);
        return new zzv(arrayList);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new zzv[i5];
    }
}
