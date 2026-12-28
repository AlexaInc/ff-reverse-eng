package com.google.android.gms.internal.mlkit_vision_barcode;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzp extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.mlkit_vision_barcode.zzp> CREATOR = new k4.C2422d();

    /* renamed from: a, reason: collision with root package name */
    public java.lang.String f18106a;

    /* renamed from: b, reason: collision with root package name */
    public java.lang.String f18107b;

    /* renamed from: c, reason: collision with root package name */
    public java.lang.String f18108c;

    /* renamed from: d, reason: collision with root package name */
    public java.lang.String f18109d;

    /* renamed from: e, reason: collision with root package name */
    public java.lang.String f18110e;

    /* renamed from: f, reason: collision with root package name */
    public java.lang.String f18111f;

    /* renamed from: g, reason: collision with root package name */
    public java.lang.String f18112g;

    public zzp(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, java.lang.String str6, java.lang.String str7) {
        this.f18106a = str;
        this.f18107b = str2;
        this.f18108c = str3;
        this.f18109d = str4;
        this.f18110e = str5;
        this.f18111f = str6;
        this.f18112g = str7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 2, this.f18106a, false);
        A3.b.w(parcel, 3, this.f18107b, false);
        A3.b.w(parcel, 4, this.f18108c, false);
        A3.b.w(parcel, 5, this.f18109d, false);
        A3.b.w(parcel, 6, this.f18110e, false);
        A3.b.w(parcel, 7, this.f18111f, false);
        A3.b.w(parcel, 8, this.f18112g, false);
        A3.b.b(parcel, a9);
    }
}
