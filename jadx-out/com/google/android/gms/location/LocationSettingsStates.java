package com.google.android.gms.location;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class LocationSettingsStates extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.location.LocationSettingsStates> CREATOR = new p4.k();

    /* renamed from: a, reason: collision with root package name */
    private final boolean f18732a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f18733b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f18734c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f18735d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f18736e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f18737f;

    public LocationSettingsStates(boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        this.f18732a = z9;
        this.f18733b = z10;
        this.f18734c = z11;
        this.f18735d = z12;
        this.f18736e = z13;
        this.f18737f = z14;
    }

    public boolean I2() {
        return this.f18737f;
    }

    public boolean J2() {
        return this.f18734c;
    }

    public boolean K2() {
        return this.f18735d;
    }

    public boolean L2() {
        return this.f18732a;
    }

    public boolean M2() {
        return this.f18736e;
    }

    public boolean N2() {
        return this.f18733b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.c(parcel, 1, L2());
        A3.b.c(parcel, 2, N2());
        A3.b.c(parcel, 3, J2());
        A3.b.c(parcel, 4, K2());
        A3.b.c(parcel, 5, M2());
        A3.b.c(parcel, 6, I2());
        A3.b.b(parcel, a9);
    }
}
