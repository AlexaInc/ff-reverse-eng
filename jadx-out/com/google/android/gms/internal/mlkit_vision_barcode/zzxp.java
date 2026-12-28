package com.google.android.gms.internal.mlkit_vision_barcode;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzxp extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.mlkit_vision_barcode.zzxp> CREATOR = new k4.O9();

    /* renamed from: a, reason: collision with root package name */
    private final int f18139a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String[] f18140b;

    public zzxp(int i9, java.lang.String[] strArr) {
        this.f18139a = i9;
        this.f18140b = strArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f18139a);
        A3.b.x(parcel, 2, this.f18140b, false);
        A3.b.b(parcel, a9);
    }
}
