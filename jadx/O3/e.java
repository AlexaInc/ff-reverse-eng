package O3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.drive.query.internal.zzt;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            A3.a.w(D5);
            A3.a.L(parcel, D5);
        }
        A3.a.v(parcel, M5);
        return new zzt();
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new zzt[i5];
    }
}
