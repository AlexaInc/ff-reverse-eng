package p4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.location.LocationSettingsResult;
import com.google.android.gms.location.LocationSettingsStates;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class j implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        Status status = null;
        LocationSettingsStates locationSettingsStates = null;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            int w5 = A3.a.w(D5);
            if (w5 == 1) {
                status = (Status) A3.a.p(parcel, D5, Status.CREATOR);
            } else if (w5 != 2) {
                A3.a.L(parcel, D5);
            } else {
                locationSettingsStates = (LocationSettingsStates) A3.a.p(parcel, D5, LocationSettingsStates.CREATOR);
            }
        }
        A3.a.v(parcel, M5);
        return new LocationSettingsResult(status, locationSettingsStates);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object[] newArray(int i5) {
        return new LocationSettingsResult[i5];
    }
}
