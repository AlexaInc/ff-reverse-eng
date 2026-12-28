package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class LocationSettingsResult extends AbstractSafeParcelable implements w3.i {

    @NonNull
    public static final Parcelable.Creator<LocationSettingsResult> CREATOR = new p4.j();

    /* renamed from: a, reason: collision with root package name */
    private final Status f15647a;

    /* renamed from: b, reason: collision with root package name */
    private final LocationSettingsStates f15648b;

    public LocationSettingsResult(Status status, LocationSettingsStates locationSettingsStates) {
        this.f15647a = status;
        this.f15648b = locationSettingsStates;
    }

    public LocationSettingsStates I2() {
        return this.f15648b;
    }

    @Override // w3.i
    public Status getStatus() {
        return this.f15647a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.u(parcel, 1, getStatus(), i5, false);
        A3.b.u(parcel, 2, I2(), i5, false);
        A3.b.b(parcel, a5);
    }
}
