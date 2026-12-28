package com.google.android.gms.internal.mlkit_vision_barcode;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzan extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.mlkit_vision_barcode.zzan> CREATOR = new k4.C2532n();

    /* renamed from: a, reason: collision with root package name */
    public int f18057a;

    /* renamed from: b, reason: collision with root package name */
    public int f18058b;

    /* renamed from: c, reason: collision with root package name */
    public int f18059c;

    /* renamed from: d, reason: collision with root package name */
    public long f18060d;

    /* renamed from: e, reason: collision with root package name */
    public int f18061e;

    public zzan(int i9, int i10, int i11, long j9, int i12) {
        this.f18057a = i9;
        this.f18058b = i10;
        this.f18059c = i11;
        this.f18060d = j9;
        this.f18061e = i12;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 2, this.f18057a);
        A3.b.n(parcel, 3, this.f18058b);
        A3.b.n(parcel, 4, this.f18059c);
        A3.b.r(parcel, 5, this.f18060d);
        A3.b.n(parcel, 6, this.f18061e);
        A3.b.b(parcel, a9);
    }
}
