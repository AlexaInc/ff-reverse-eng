package com.google.android.gms.internal.mlkit_vision_barcode;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzxw extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.mlkit_vision_barcode.zzxw> CREATOR = new k4.ca();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f18183a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f18184b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f18185c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.String f18186d;

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.String f18187e;

    /* renamed from: f, reason: collision with root package name */
    private final java.lang.String f18188f;

    /* renamed from: g, reason: collision with root package name */
    private final java.lang.String f18189g;

    public zzxw(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, java.lang.String str6, java.lang.String str7) {
        this.f18183a = str;
        this.f18184b = str2;
        this.f18185c = str3;
        this.f18186d = str4;
        this.f18187e = str5;
        this.f18188f = str6;
        this.f18189g = str7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        java.lang.String str = this.f18183a;
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 1, str, false);
        A3.b.w(parcel, 2, this.f18184b, false);
        A3.b.w(parcel, 3, this.f18185c, false);
        A3.b.w(parcel, 4, this.f18186d, false);
        A3.b.w(parcel, 5, this.f18187e, false);
        A3.b.w(parcel, 6, this.f18188f, false);
        A3.b.w(parcel, 7, this.f18189g, false);
        A3.b.b(parcel, a9);
    }
}
