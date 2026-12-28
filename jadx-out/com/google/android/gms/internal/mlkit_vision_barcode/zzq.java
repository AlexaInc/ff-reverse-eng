package com.google.android.gms.internal.mlkit_vision_barcode;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzq extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.mlkit_vision_barcode.zzq> CREATOR = new k4.C2433e();

    /* renamed from: a, reason: collision with root package name */
    public int f18113a;

    /* renamed from: b, reason: collision with root package name */
    public java.lang.String f18114b;

    public zzq(int i9, java.lang.String str) {
        this.f18113a = i9;
        this.f18114b = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 2, this.f18113a);
        A3.b.w(parcel, 3, this.f18114b, false);
        A3.b.b(parcel, a9);
    }
}
