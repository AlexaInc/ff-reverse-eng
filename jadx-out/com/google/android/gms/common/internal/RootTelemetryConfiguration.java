package com.google.android.gms.common.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public class RootTelemetryConfiguration extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.common.internal.RootTelemetryConfiguration> CREATOR = new z3.F();

    /* renamed from: a, reason: collision with root package name */
    private final int f15933a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f15934b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f15935c;

    /* renamed from: d, reason: collision with root package name */
    private final int f15936d;

    /* renamed from: e, reason: collision with root package name */
    private final int f15937e;

    public RootTelemetryConfiguration(int i9, boolean z9, boolean z10, int i10, int i11) {
        this.f15933a = i9;
        this.f15934b = z9;
        this.f15935c = z10;
        this.f15936d = i10;
        this.f15937e = i11;
    }

    public int I2() {
        return this.f15936d;
    }

    public int J2() {
        return this.f15937e;
    }

    public boolean K2() {
        return this.f15934b;
    }

    public boolean L2() {
        return this.f15935c;
    }

    public int M2() {
        return this.f15933a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, M2());
        A3.b.c(parcel, 2, K2());
        A3.b.c(parcel, 3, L2());
        A3.b.n(parcel, 4, I2());
        A3.b.n(parcel, 5, J2());
        A3.b.b(parcel, a9);
    }
}
