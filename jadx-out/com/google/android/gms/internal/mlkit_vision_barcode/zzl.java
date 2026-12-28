package com.google.android.gms.internal.mlkit_vision_barcode;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzl extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.mlkit_vision_barcode.zzl> CREATOR = new k4.P9();

    /* renamed from: a, reason: collision with root package name */
    public com.google.android.gms.internal.mlkit_vision_barcode.zzp f18079a;

    /* renamed from: b, reason: collision with root package name */
    public java.lang.String f18080b;

    /* renamed from: c, reason: collision with root package name */
    public java.lang.String f18081c;

    /* renamed from: d, reason: collision with root package name */
    public com.google.android.gms.internal.mlkit_vision_barcode.zzq[] f18082d;

    /* renamed from: e, reason: collision with root package name */
    public com.google.android.gms.internal.mlkit_vision_barcode.zzn[] f18083e;

    /* renamed from: f, reason: collision with root package name */
    public java.lang.String[] f18084f;

    /* renamed from: g, reason: collision with root package name */
    public com.google.android.gms.internal.mlkit_vision_barcode.zzi[] f18085g;

    public zzl(com.google.android.gms.internal.mlkit_vision_barcode.zzp zzpVar, java.lang.String str, java.lang.String str2, com.google.android.gms.internal.mlkit_vision_barcode.zzq[] zzqVarArr, com.google.android.gms.internal.mlkit_vision_barcode.zzn[] zznVarArr, java.lang.String[] strArr, com.google.android.gms.internal.mlkit_vision_barcode.zzi[] zziVarArr) {
        this.f18079a = zzpVar;
        this.f18080b = str;
        this.f18081c = str2;
        this.f18082d = zzqVarArr;
        this.f18083e = zznVarArr;
        this.f18084f = strArr;
        this.f18085g = zziVarArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 2, this.f18079a, i9, false);
        A3.b.w(parcel, 3, this.f18080b, false);
        A3.b.w(parcel, 4, this.f18081c, false);
        A3.b.z(parcel, 5, this.f18082d, i9, false);
        A3.b.z(parcel, 6, this.f18083e, i9, false);
        A3.b.x(parcel, 7, this.f18084f, false);
        A3.b.z(parcel, 8, this.f18085g, i9, false);
        A3.b.b(parcel, a9);
    }
}
