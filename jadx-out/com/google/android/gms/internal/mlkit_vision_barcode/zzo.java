package com.google.android.gms.internal.mlkit_vision_barcode;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzo extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.mlkit_vision_barcode.zzo> CREATOR = new k4.C2411c();

    /* renamed from: a, reason: collision with root package name */
    public double f18104a;

    /* renamed from: b, reason: collision with root package name */
    public double f18105b;

    public zzo(double d9, double d10) {
        this.f18104a = d9;
        this.f18105b = d10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.i(parcel, 2, this.f18104a);
        A3.b.i(parcel, 3, this.f18105b);
        A3.b.b(parcel, a9);
    }
}
