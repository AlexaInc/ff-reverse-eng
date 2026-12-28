package com.google.android.gms.internal.mlkit_vision_barcode;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzya extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.mlkit_vision_barcode.zzya> CREATOR = new k4.ga();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f18196a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f18197b;

    /* renamed from: c, reason: collision with root package name */
    private final int f18198c;

    public zzya(java.lang.String str, java.lang.String str2, int i9) {
        this.f18196a = str;
        this.f18197b = str2;
        this.f18198c = i9;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        java.lang.String str = this.f18196a;
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 1, str, false);
        A3.b.w(parcel, 2, this.f18197b, false);
        A3.b.n(parcel, 3, this.f18198c);
        A3.b.b(parcel, a9);
    }
}
