package com.google.android.gms.internal.mlkit_vision_barcode;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzk extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.mlkit_vision_barcode.zzk> CREATOR = new k4.I9();

    /* renamed from: a, reason: collision with root package name */
    public java.lang.String f18072a;

    /* renamed from: b, reason: collision with root package name */
    public java.lang.String f18073b;

    /* renamed from: c, reason: collision with root package name */
    public java.lang.String f18074c;

    /* renamed from: d, reason: collision with root package name */
    public java.lang.String f18075d;

    /* renamed from: e, reason: collision with root package name */
    public java.lang.String f18076e;

    /* renamed from: f, reason: collision with root package name */
    public com.google.android.gms.internal.mlkit_vision_barcode.zzj f18077f;

    /* renamed from: g, reason: collision with root package name */
    public com.google.android.gms.internal.mlkit_vision_barcode.zzj f18078g;

    public zzk(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, com.google.android.gms.internal.mlkit_vision_barcode.zzj zzjVar, com.google.android.gms.internal.mlkit_vision_barcode.zzj zzjVar2) {
        this.f18072a = str;
        this.f18073b = str2;
        this.f18074c = str3;
        this.f18075d = str4;
        this.f18076e = str5;
        this.f18077f = zzjVar;
        this.f18078g = zzjVar2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 2, this.f18072a, false);
        A3.b.w(parcel, 3, this.f18073b, false);
        A3.b.w(parcel, 4, this.f18074c, false);
        A3.b.w(parcel, 5, this.f18075d, false);
        A3.b.w(parcel, 6, this.f18076e, false);
        A3.b.u(parcel, 7, this.f18077f, i9, false);
        A3.b.u(parcel, 8, this.f18078g, i9, false);
        A3.b.b(parcel, a9);
    }
}
