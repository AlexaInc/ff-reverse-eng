package com.google.android.gms.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzh extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.drive.zzh> CREATOR = new J3.c();

    /* renamed from: a, reason: collision with root package name */
    private final long f16273a;

    /* renamed from: b, reason: collision with root package name */
    private final long f16274b;

    public zzh(long j9, long j10) {
        this.f16273a = j9;
        this.f16274b = j10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.r(parcel, 2, this.f16273a);
        A3.b.r(parcel, 3, this.f16274b);
        A3.b.b(parcel, a9);
    }
}
