package com.google.android.gms.common;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzr extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.common.zzr> CREATOR = new com.google.android.gms.common.K();

    /* renamed from: a, reason: collision with root package name */
    private final boolean f16153a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f16154b;

    /* renamed from: c, reason: collision with root package name */
    private final int f16155c;

    /* renamed from: d, reason: collision with root package name */
    private final int f16156d;

    /* renamed from: e, reason: collision with root package name */
    private final long f16157e;

    zzr(boolean z9, java.lang.String str, int i9, int i10, long j9) {
        this.f16153a = z9;
        this.f16154b = str;
        this.f16155c = com.google.android.gms.common.Q.a(i9) - 1;
        this.f16156d = com.google.android.gms.common.w.a(i10) - 1;
        this.f16157e = j9;
    }

    public final boolean I2() {
        return this.f16153a;
    }

    public final int J2() {
        return com.google.android.gms.common.Q.a(this.f16155c);
    }

    public final int K2() {
        return com.google.android.gms.common.w.a(this.f16156d);
    }

    public final long a() {
        return this.f16157e;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.c(parcel, 1, this.f16153a);
        A3.b.w(parcel, 2, this.f16154b, false);
        A3.b.n(parcel, 3, this.f16155c);
        A3.b.n(parcel, 4, this.f16156d);
        A3.b.r(parcel, 5, this.f16157e);
        A3.b.b(parcel, a9);
    }

    public final java.lang.String zzb() {
        return this.f16154b;
    }
}
