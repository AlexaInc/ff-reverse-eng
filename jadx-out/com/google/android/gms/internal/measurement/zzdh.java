package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzdh extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.measurement.zzdh> CREATOR = new com.google.android.gms.internal.measurement.L0();

    /* renamed from: a, reason: collision with root package name */
    public final long f18034a;

    /* renamed from: b, reason: collision with root package name */
    public final long f18035b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f18036c;

    /* renamed from: d, reason: collision with root package name */
    public final java.lang.String f18037d;

    /* renamed from: e, reason: collision with root package name */
    public final java.lang.String f18038e;

    /* renamed from: f, reason: collision with root package name */
    public final java.lang.String f18039f;

    /* renamed from: g, reason: collision with root package name */
    public final android.os.Bundle f18040g;

    /* renamed from: h, reason: collision with root package name */
    public final java.lang.String f18041h;

    public zzdh(long j9, long j10, boolean z9, java.lang.String str, java.lang.String str2, java.lang.String str3, android.os.Bundle bundle, java.lang.String str4) {
        this.f18034a = j9;
        this.f18035b = j10;
        this.f18036c = z9;
        this.f18037d = str;
        this.f18038e = str2;
        this.f18039f = str3;
        this.f18040g = bundle;
        this.f18041h = str4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        long j9 = this.f18034a;
        int a9 = A3.b.a(parcel);
        A3.b.r(parcel, 1, j9);
        A3.b.r(parcel, 2, this.f18035b);
        A3.b.c(parcel, 3, this.f18036c);
        A3.b.w(parcel, 4, this.f18037d, false);
        A3.b.w(parcel, 5, this.f18038e, false);
        A3.b.w(parcel, 6, this.f18039f, false);
        A3.b.f(parcel, 7, this.f18040g, false);
        A3.b.w(parcel, 8, this.f18041h, false);
        A3.b.b(parcel, a9);
    }
}
