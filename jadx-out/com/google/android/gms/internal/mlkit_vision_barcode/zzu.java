package com.google.android.gms.internal.mlkit_vision_barcode;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzu extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.mlkit_vision_barcode.zzu> CREATOR = new k4.G8();

    /* renamed from: X, reason: collision with root package name */
    public double f18122X;

    /* renamed from: a, reason: collision with root package name */
    public int f18123a;

    /* renamed from: b, reason: collision with root package name */
    public java.lang.String f18124b;

    /* renamed from: c, reason: collision with root package name */
    public java.lang.String f18125c;

    /* renamed from: d, reason: collision with root package name */
    public int f18126d;

    /* renamed from: e, reason: collision with root package name */
    public android.graphics.Point[] f18127e;

    /* renamed from: f, reason: collision with root package name */
    public com.google.android.gms.internal.mlkit_vision_barcode.zzn f18128f;

    /* renamed from: g, reason: collision with root package name */
    public com.google.android.gms.internal.mlkit_vision_barcode.zzq f18129g;

    /* renamed from: h, reason: collision with root package name */
    public com.google.android.gms.internal.mlkit_vision_barcode.zzr f18130h;

    /* renamed from: i, reason: collision with root package name */
    public com.google.android.gms.internal.mlkit_vision_barcode.zzt f18131i;

    /* renamed from: j, reason: collision with root package name */
    public com.google.android.gms.internal.mlkit_vision_barcode.zzs f18132j;

    /* renamed from: k, reason: collision with root package name */
    public com.google.android.gms.internal.mlkit_vision_barcode.zzo f18133k;

    /* renamed from: l, reason: collision with root package name */
    public com.google.android.gms.internal.mlkit_vision_barcode.zzk f18134l;

    /* renamed from: v, reason: collision with root package name */
    public com.google.android.gms.internal.mlkit_vision_barcode.zzl f18135v;

    /* renamed from: w, reason: collision with root package name */
    public com.google.android.gms.internal.mlkit_vision_barcode.zzm f18136w;

    /* renamed from: x, reason: collision with root package name */
    public byte[] f18137x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f18138y;

    public zzu(int i9, java.lang.String str, java.lang.String str2, int i10, android.graphics.Point[] pointArr, com.google.android.gms.internal.mlkit_vision_barcode.zzn zznVar, com.google.android.gms.internal.mlkit_vision_barcode.zzq zzqVar, com.google.android.gms.internal.mlkit_vision_barcode.zzr zzrVar, com.google.android.gms.internal.mlkit_vision_barcode.zzt zztVar, com.google.android.gms.internal.mlkit_vision_barcode.zzs zzsVar, com.google.android.gms.internal.mlkit_vision_barcode.zzo zzoVar, com.google.android.gms.internal.mlkit_vision_barcode.zzk zzkVar, com.google.android.gms.internal.mlkit_vision_barcode.zzl zzlVar, com.google.android.gms.internal.mlkit_vision_barcode.zzm zzmVar, byte[] bArr, boolean z9, double d9) {
        this.f18123a = i9;
        this.f18124b = str;
        this.f18137x = bArr;
        this.f18125c = str2;
        this.f18126d = i10;
        this.f18127e = pointArr;
        this.f18138y = z9;
        this.f18122X = d9;
        this.f18128f = zznVar;
        this.f18129g = zzqVar;
        this.f18130h = zzrVar;
        this.f18131i = zztVar;
        this.f18132j = zzsVar;
        this.f18133k = zzoVar;
        this.f18134l = zzkVar;
        this.f18135v = zzlVar;
        this.f18136w = zzmVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 2, this.f18123a);
        A3.b.w(parcel, 3, this.f18124b, false);
        A3.b.w(parcel, 4, this.f18125c, false);
        A3.b.n(parcel, 5, this.f18126d);
        A3.b.z(parcel, 6, this.f18127e, i9, false);
        A3.b.u(parcel, 7, this.f18128f, i9, false);
        A3.b.u(parcel, 8, this.f18129g, i9, false);
        A3.b.u(parcel, 9, this.f18130h, i9, false);
        A3.b.u(parcel, 10, this.f18131i, i9, false);
        A3.b.u(parcel, 11, this.f18132j, i9, false);
        A3.b.u(parcel, 12, this.f18133k, i9, false);
        A3.b.u(parcel, 13, this.f18134l, i9, false);
        A3.b.u(parcel, 14, this.f18135v, i9, false);
        A3.b.u(parcel, 15, this.f18136w, i9, false);
        A3.b.g(parcel, 16, this.f18137x, false);
        A3.b.c(parcel, 17, this.f18138y);
        A3.b.i(parcel, 18, this.f18122X);
        A3.b.b(parcel, a9);
    }
}
