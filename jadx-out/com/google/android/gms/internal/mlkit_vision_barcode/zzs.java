package com.google.android.gms.internal.mlkit_vision_barcode;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzs extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.mlkit_vision_barcode.zzs> CREATOR = new k4.C2455g();

    /* renamed from: a, reason: collision with root package name */
    public java.lang.String f18117a;

    /* renamed from: b, reason: collision with root package name */
    public java.lang.String f18118b;

    public zzs(java.lang.String str, java.lang.String str2) {
        this.f18117a = str;
        this.f18118b = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 2, this.f18117a, false);
        A3.b.w(parcel, 3, this.f18118b, false);
        A3.b.b(parcel, a9);
    }
}
