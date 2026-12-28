package com.google.android.gms.measurement.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzpa extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.measurement.internal.zzpa> CREATOR = new com.google.android.gms.measurement.internal.F5();

    /* renamed from: a, reason: collision with root package name */
    public final long f19809a;

    /* renamed from: b, reason: collision with root package name */
    public byte[] f19810b;

    /* renamed from: c, reason: collision with root package name */
    public final java.lang.String f19811c;

    /* renamed from: d, reason: collision with root package name */
    public final android.os.Bundle f19812d;

    /* renamed from: e, reason: collision with root package name */
    public final int f19813e;

    /* renamed from: f, reason: collision with root package name */
    public final long f19814f;

    /* renamed from: g, reason: collision with root package name */
    public java.lang.String f19815g;

    zzpa(long j9, byte[] bArr, java.lang.String str, android.os.Bundle bundle, int i9, long j10, java.lang.String str2) {
        this.f19809a = j9;
        this.f19810b = bArr;
        this.f19811c = str;
        this.f19812d = bundle;
        this.f19813e = i9;
        this.f19814f = j10;
        this.f19815g = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        long j9 = this.f19809a;
        int a9 = A3.b.a(parcel);
        A3.b.r(parcel, 1, j9);
        A3.b.g(parcel, 2, this.f19810b, false);
        A3.b.w(parcel, 3, this.f19811c, false);
        A3.b.f(parcel, 4, this.f19812d, false);
        A3.b.n(parcel, 5, this.f19813e);
        A3.b.r(parcel, 6, this.f19814f);
        A3.b.w(parcel, 7, this.f19815g, false);
        A3.b.b(parcel, a9);
    }
}
