package com.google.android.gms.auth.api.accounttransfer;

/* loaded from: /home/user/ff_apk/classes.dex */
public class DeviceMetaData extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.auth.api.accounttransfer.DeviceMetaData> CREATOR = new com.google.android.gms.auth.api.accounttransfer.e();

    /* renamed from: a, reason: collision with root package name */
    final int f15516a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f15517b;

    /* renamed from: c, reason: collision with root package name */
    private final long f15518c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f15519d;

    DeviceMetaData(int i9, boolean z9, long j9, boolean z10) {
        this.f15516a = i9;
        this.f15517b = z9;
        this.f15518c = j9;
        this.f15519d = z10;
    }

    public long I2() {
        return this.f15518c;
    }

    public boolean J2() {
        return this.f15519d;
    }

    public boolean K2() {
        return this.f15517b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f15516a);
        A3.b.c(parcel, 2, K2());
        A3.b.r(parcel, 3, I2());
        A3.b.c(parcel, 4, J2());
        A3.b.b(parcel, a9);
    }
}
