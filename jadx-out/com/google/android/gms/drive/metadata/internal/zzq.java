package com.google.android.gms.drive.metadata.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzq extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.drive.metadata.internal.zzq> CREATOR = new M3.l();

    /* renamed from: a, reason: collision with root package name */
    final java.lang.String f16222a;

    /* renamed from: b, reason: collision with root package name */
    final long f16223b;

    /* renamed from: c, reason: collision with root package name */
    final int f16224c;

    public zzq(java.lang.String str, long j9, int i9) {
        this.f16222a = str;
        this.f16223b = j9;
        this.f16224c = i9;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 2, this.f16222a, false);
        A3.b.r(parcel, 3, this.f16223b);
        A3.b.n(parcel, 4, this.f16224c);
        A3.b.b(parcel, a9);
    }
}
