package com.google.android.gms.internal.mlkit_vision_barcode;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzi extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.mlkit_vision_barcode.zzi> CREATOR = new k4.J1();

    /* renamed from: a, reason: collision with root package name */
    public int f18062a;

    /* renamed from: b, reason: collision with root package name */
    public java.lang.String[] f18063b;

    public zzi(int i9, java.lang.String[] strArr) {
        this.f18062a = i9;
        this.f18063b = strArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 2, this.f18062a);
        A3.b.x(parcel, 3, this.f18063b, false);
        A3.b.b(parcel, a9);
    }
}
