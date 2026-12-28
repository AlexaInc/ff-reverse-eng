package p4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.location.ActivityTransitionEvent;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class q implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        int i5 = 0;
        long j5 = 0;
        int i6 = 0;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            int w5 = A3.a.w(D5);
            if (w5 == 1) {
                i5 = A3.a.F(parcel, D5);
            } else if (w5 == 2) {
                i6 = A3.a.F(parcel, D5);
            } else if (w5 != 3) {
                A3.a.L(parcel, D5);
            } else {
                j5 = A3.a.H(parcel, D5);
            }
        }
        A3.a.v(parcel, M5);
        return new ActivityTransitionEvent(i5, i6, j5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object[] newArray(int i5) {
        return new ActivityTransitionEvent[i5];
    }
}
