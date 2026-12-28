package com.google.android.gms.location;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class LocationSettingsResult extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable implements w3.i {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.location.LocationSettingsResult> CREATOR = new p4.j();

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.common.api.Status f18730a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.location.LocationSettingsStates f18731b;

    public LocationSettingsResult(com.google.android.gms.common.api.Status status, com.google.android.gms.location.LocationSettingsStates locationSettingsStates) {
        this.f18730a = status;
        this.f18731b = locationSettingsStates;
    }

    public com.google.android.gms.location.LocationSettingsStates I2() {
        return this.f18731b;
    }

    @Override // w3.i
    public com.google.android.gms.common.api.Status getStatus() {
        return this.f18730a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 1, getStatus(), i9, false);
        A3.b.u(parcel, 2, I2(), i9, false);
        A3.b.b(parcel, a9);
    }
}
