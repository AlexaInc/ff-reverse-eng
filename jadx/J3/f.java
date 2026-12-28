package J3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.drive.UserMetadata;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class f implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        boolean z5 = false;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            int w5 = A3.a.w(D5);
            if (w5 == 2) {
                str = A3.a.q(parcel, D5);
            } else if (w5 == 3) {
                str2 = A3.a.q(parcel, D5);
            } else if (w5 == 4) {
                str3 = A3.a.q(parcel, D5);
            } else if (w5 == 5) {
                z5 = A3.a.x(parcel, D5);
            } else if (w5 != 6) {
                A3.a.L(parcel, D5);
            } else {
                str4 = A3.a.q(parcel, D5);
            }
        }
        A3.a.v(parcel, M5);
        return new UserMetadata(str, str2, str3, z5, str4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new UserMetadata[i5];
    }
}
