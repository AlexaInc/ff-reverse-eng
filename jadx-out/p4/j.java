package p4;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class j implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        com.google.android.gms.common.api.Status status = null;
        com.google.android.gms.location.LocationSettingsStates locationSettingsStates = null;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 1) {
                status = (com.google.android.gms.common.api.Status) A3.a.p(parcel, D9, com.google.android.gms.common.api.Status.CREATOR);
            } else if (w9 != 2) {
                A3.a.L(parcel, D9);
            } else {
                locationSettingsStates = (com.google.android.gms.location.LocationSettingsStates) A3.a.p(parcel, D9, com.google.android.gms.location.LocationSettingsStates.CREATOR);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.location.LocationSettingsResult(status, locationSettingsStates);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.location.LocationSettingsResult[i9];
    }
}
