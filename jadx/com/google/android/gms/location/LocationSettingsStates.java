package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class LocationSettingsStates extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<LocationSettingsStates> CREATOR = new p4.k();

    /* renamed from: a, reason: collision with root package name */
    private final boolean f15649a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f15650b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f15651c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f15652d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f15653e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f15654f;

    public LocationSettingsStates(boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10) {
        this.f15649a = z5;
        this.f15650b = z6;
        this.f15651c = z7;
        this.f15652d = z8;
        this.f15653e = z9;
        this.f15654f = z10;
    }

    public boolean I2() {
        return this.f15654f;
    }

    public boolean J2() {
        return this.f15651c;
    }

    public boolean K2() {
        return this.f15652d;
    }

    public boolean L2() {
        return this.f15649a;
    }

    public boolean M2() {
        return this.f15653e;
    }

    public boolean N2() {
        return this.f15650b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.c(parcel, 1, L2());
        A3.b.c(parcel, 2, N2());
        A3.b.c(parcel, 3, J2());
        A3.b.c(parcel, 4, K2());
        A3.b.c(parcel, 5, M2());
        A3.b.c(parcel, 6, I2());
        A3.b.b(parcel, a5);
    }
}
