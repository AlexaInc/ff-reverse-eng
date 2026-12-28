package com.google.android.gms.internal.mlkit_vision_barcode;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzxv extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.mlkit_vision_barcode.zzxv> CREATOR = new k4.X9();

    /* renamed from: a, reason: collision with root package name */
    private final double f18181a;

    /* renamed from: b, reason: collision with root package name */
    private final double f18182b;

    public zzxv(double d9, double d10) {
        this.f18181a = d9;
        this.f18182b = d10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.i(parcel, 1, this.f18181a);
        A3.b.i(parcel, 2, this.f18182b);
        A3.b.b(parcel, a9);
    }
}
