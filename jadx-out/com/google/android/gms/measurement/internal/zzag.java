package com.google.android.gms.measurement.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzag extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.measurement.internal.zzag> CREATOR = new com.google.android.gms.measurement.internal.C1648g();

    /* renamed from: a, reason: collision with root package name */
    public final long f19786a;

    /* renamed from: b, reason: collision with root package name */
    public final int f19787b;

    /* renamed from: c, reason: collision with root package name */
    public final long f19788c;

    zzag(long j9, int i9, long j10) {
        this.f19786a = j9;
        this.f19787b = i9;
        this.f19788c = j10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        long j9 = this.f19786a;
        int a9 = A3.b.a(parcel);
        A3.b.r(parcel, 1, j9);
        A3.b.n(parcel, 2, this.f19787b);
        A3.b.r(parcel, 3, this.f19788c);
        A3.b.b(parcel, a9);
    }
}
