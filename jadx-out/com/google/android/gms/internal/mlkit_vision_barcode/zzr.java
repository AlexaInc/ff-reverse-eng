package com.google.android.gms.internal.mlkit_vision_barcode;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzr extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.mlkit_vision_barcode.zzr> CREATOR = new k4.C2444f();

    /* renamed from: a, reason: collision with root package name */
    public java.lang.String f18115a;

    /* renamed from: b, reason: collision with root package name */
    public java.lang.String f18116b;

    public zzr(java.lang.String str, java.lang.String str2) {
        this.f18115a = str;
        this.f18116b = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 2, this.f18115a, false);
        A3.b.w(parcel, 3, this.f18116b, false);
        A3.b.b(parcel, a9);
    }
}
