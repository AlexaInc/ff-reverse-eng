package com.google.android.gms.internal.mlkit_vision_barcode;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzj extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.mlkit_vision_barcode.zzj> CREATOR = new k4.C2476h9();

    /* renamed from: a, reason: collision with root package name */
    public int f18064a;

    /* renamed from: b, reason: collision with root package name */
    public int f18065b;

    /* renamed from: c, reason: collision with root package name */
    public int f18066c;

    /* renamed from: d, reason: collision with root package name */
    public int f18067d;

    /* renamed from: e, reason: collision with root package name */
    public int f18068e;

    /* renamed from: f, reason: collision with root package name */
    public int f18069f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f18070g;

    /* renamed from: h, reason: collision with root package name */
    public java.lang.String f18071h;

    public zzj(int i9, int i10, int i11, int i12, int i13, int i14, boolean z9, java.lang.String str) {
        this.f18064a = i9;
        this.f18065b = i10;
        this.f18066c = i11;
        this.f18067d = i12;
        this.f18068e = i13;
        this.f18069f = i14;
        this.f18070g = z9;
        this.f18071h = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 2, this.f18064a);
        A3.b.n(parcel, 3, this.f18065b);
        A3.b.n(parcel, 4, this.f18066c);
        A3.b.n(parcel, 5, this.f18067d);
        A3.b.n(parcel, 6, this.f18068e);
        A3.b.n(parcel, 7, this.f18069f);
        A3.b.c(parcel, 8, this.f18070g);
        A3.b.w(parcel, 9, this.f18071h, false);
        A3.b.b(parcel, a9);
    }
}
