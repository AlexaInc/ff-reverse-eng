package com.google.android.gms.internal.mlkit_vision_barcode;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzt extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.mlkit_vision_barcode.zzt> CREATOR = new k4.C2466h();

    /* renamed from: a, reason: collision with root package name */
    public java.lang.String f18119a;

    /* renamed from: b, reason: collision with root package name */
    public java.lang.String f18120b;

    /* renamed from: c, reason: collision with root package name */
    public int f18121c;

    public zzt(java.lang.String str, java.lang.String str2, int i9) {
        this.f18119a = str;
        this.f18120b = str2;
        this.f18121c = i9;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 2, this.f18119a, false);
        A3.b.w(parcel, 3, this.f18120b, false);
        A3.b.n(parcel, 4, this.f18121c);
        A3.b.b(parcel, a9);
    }
}
