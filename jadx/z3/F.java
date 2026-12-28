package z3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class F implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        int i5 = 0;
        boolean z5 = false;
        boolean z6 = false;
        int i6 = 0;
        int i7 = 0;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            int w5 = A3.a.w(D5);
            if (w5 == 1) {
                i5 = A3.a.F(parcel, D5);
            } else if (w5 == 2) {
                z5 = A3.a.x(parcel, D5);
            } else if (w5 == 3) {
                z6 = A3.a.x(parcel, D5);
            } else if (w5 == 4) {
                i6 = A3.a.F(parcel, D5);
            } else if (w5 != 5) {
                A3.a.L(parcel, D5);
            } else {
                i7 = A3.a.F(parcel, D5);
            }
        }
        A3.a.v(parcel, M5);
        return new RootTelemetryConfiguration(i5, z5, z6, i6, i7);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new RootTelemetryConfiguration[i5];
    }
}
