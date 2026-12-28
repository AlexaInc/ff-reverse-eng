package com.google.android.gms.measurement.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzov extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.measurement.internal.zzov> CREATOR = new com.google.android.gms.measurement.internal.A5();

    /* renamed from: a, reason: collision with root package name */
    public final java.lang.String f19806a;

    /* renamed from: b, reason: collision with root package name */
    public final long f19807b;

    /* renamed from: c, reason: collision with root package name */
    public final int f19808c;

    zzov(java.lang.String str, long j9, int i9) {
        this.f19806a = str;
        this.f19807b = j9;
        this.f19808c = i9;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        java.lang.String str = this.f19806a;
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 1, str, false);
        A3.b.r(parcel, 2, this.f19807b);
        A3.b.n(parcel, 3, this.f19808c);
        A3.b.b(parcel, a9);
    }
}
