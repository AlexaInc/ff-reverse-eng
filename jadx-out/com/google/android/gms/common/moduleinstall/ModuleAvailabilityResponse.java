package com.google.android.gms.common.moduleinstall;

/* loaded from: /home/user/ff_apk/classes.dex */
public class ModuleAvailabilityResponse extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.common.moduleinstall.ModuleAvailabilityResponse> CREATOR = new D3.e();

    /* renamed from: a, reason: collision with root package name */
    private final boolean f16035a;

    /* renamed from: b, reason: collision with root package name */
    private final int f16036b;

    public ModuleAvailabilityResponse(boolean z9, int i9) {
        this.f16035a = z9;
        this.f16036b = i9;
    }

    public boolean I2() {
        return this.f16035a;
    }

    public int J2() {
        return this.f16036b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.c(parcel, 1, I2());
        A3.b.n(parcel, 2, J2());
        A3.b.b(parcel, a9);
    }
}
