package z3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class G implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        RootTelemetryConfiguration rootTelemetryConfiguration = null;
        int[] iArr = null;
        int[] iArr2 = null;
        boolean z5 = false;
        boolean z6 = false;
        int i5 = 0;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            switch (A3.a.w(D5)) {
                case 1:
                    rootTelemetryConfiguration = (RootTelemetryConfiguration) A3.a.p(parcel, D5, RootTelemetryConfiguration.CREATOR);
                    break;
                case 2:
                    z5 = A3.a.x(parcel, D5);
                    break;
                case 3:
                    z6 = A3.a.x(parcel, D5);
                    break;
                case 4:
                    iArr = A3.a.k(parcel, D5);
                    break;
                case 5:
                    i5 = A3.a.F(parcel, D5);
                    break;
                case 6:
                    iArr2 = A3.a.k(parcel, D5);
                    break;
                default:
                    A3.a.L(parcel, D5);
                    break;
            }
        }
        A3.a.v(parcel, M5);
        return new ConnectionTelemetryConfiguration(rootTelemetryConfiguration, z5, z6, iArr, i5, iArr2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new ConnectionTelemetryConfiguration[i5];
    }
}
