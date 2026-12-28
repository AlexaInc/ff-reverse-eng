package com.google.android.gms.common.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzj extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.common.internal.zzj> CREATOR = new com.google.android.gms.common.internal.y();

    /* renamed from: a, reason: collision with root package name */
    android.os.Bundle f16023a;

    /* renamed from: b, reason: collision with root package name */
    com.google.android.gms.common.Feature[] f16024b;

    /* renamed from: c, reason: collision with root package name */
    int f16025c;

    /* renamed from: d, reason: collision with root package name */
    com.google.android.gms.common.internal.ConnectionTelemetryConfiguration f16026d;

    zzj(android.os.Bundle bundle, com.google.android.gms.common.Feature[] featureArr, int i9, com.google.android.gms.common.internal.ConnectionTelemetryConfiguration connectionTelemetryConfiguration) {
        this.f16023a = bundle;
        this.f16024b = featureArr;
        this.f16025c = i9;
        this.f16026d = connectionTelemetryConfiguration;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.f(parcel, 1, this.f16023a, false);
        A3.b.z(parcel, 2, this.f16024b, i9, false);
        A3.b.n(parcel, 3, this.f16025c);
        A3.b.u(parcel, 4, this.f16026d, i9, false);
        A3.b.b(parcel, a9);
    }
}
