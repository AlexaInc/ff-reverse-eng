package com.google.android.gms.internal.mlkit_vision_barcode;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzxr extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.mlkit_vision_barcode.zzxr> CREATOR = new k4.T9();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f18149a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f18150b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f18151c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.String f18152d;

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.String f18153e;

    /* renamed from: f, reason: collision with root package name */
    private final com.google.android.gms.internal.mlkit_vision_barcode.zzxq f18154f;

    /* renamed from: g, reason: collision with root package name */
    private final com.google.android.gms.internal.mlkit_vision_barcode.zzxq f18155g;

    public zzxr(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, com.google.android.gms.internal.mlkit_vision_barcode.zzxq zzxqVar, com.google.android.gms.internal.mlkit_vision_barcode.zzxq zzxqVar2) {
        this.f18149a = str;
        this.f18150b = str2;
        this.f18151c = str3;
        this.f18152d = str4;
        this.f18153e = str5;
        this.f18154f = zzxqVar;
        this.f18155g = zzxqVar2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        java.lang.String str = this.f18149a;
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 1, str, false);
        A3.b.w(parcel, 2, this.f18150b, false);
        A3.b.w(parcel, 3, this.f18151c, false);
        A3.b.w(parcel, 4, this.f18152d, false);
        A3.b.w(parcel, 5, this.f18153e, false);
        A3.b.u(parcel, 6, this.f18154f, i9, false);
        A3.b.u(parcel, 7, this.f18155g, i9, false);
        A3.b.b(parcel, a9);
    }
}
