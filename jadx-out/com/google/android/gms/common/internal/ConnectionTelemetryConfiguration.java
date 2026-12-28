package com.google.android.gms.common.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public class ConnectionTelemetryConfiguration extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.common.internal.ConnectionTelemetryConfiguration> CREATOR = new z3.G();

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.common.internal.RootTelemetryConfiguration f15897a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f15898b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f15899c;

    /* renamed from: d, reason: collision with root package name */
    private final int[] f15900d;

    /* renamed from: e, reason: collision with root package name */
    private final int f15901e;

    /* renamed from: f, reason: collision with root package name */
    private final int[] f15902f;

    public ConnectionTelemetryConfiguration(com.google.android.gms.common.internal.RootTelemetryConfiguration rootTelemetryConfiguration, boolean z9, boolean z10, int[] iArr, int i9, int[] iArr2) {
        this.f15897a = rootTelemetryConfiguration;
        this.f15898b = z9;
        this.f15899c = z10;
        this.f15900d = iArr;
        this.f15901e = i9;
        this.f15902f = iArr2;
    }

    public int I2() {
        return this.f15901e;
    }

    public int[] J2() {
        return this.f15900d;
    }

    public int[] K2() {
        return this.f15902f;
    }

    public boolean L2() {
        return this.f15898b;
    }

    public boolean M2() {
        return this.f15899c;
    }

    public final com.google.android.gms.common.internal.RootTelemetryConfiguration N2() {
        return this.f15897a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 1, this.f15897a, i9, false);
        A3.b.c(parcel, 2, L2());
        A3.b.c(parcel, 3, M2());
        A3.b.o(parcel, 4, J2(), false);
        A3.b.n(parcel, 5, I2());
        A3.b.o(parcel, 6, K2(), false);
        A3.b.b(parcel, a9);
    }
}
