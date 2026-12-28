package com.google.android.gms.internal.mlkit_vision_barcode;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzn extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.mlkit_vision_barcode.zzn> CREATOR = new k4.C2400b();

    /* renamed from: a, reason: collision with root package name */
    public int f18100a;

    /* renamed from: b, reason: collision with root package name */
    public java.lang.String f18101b;

    /* renamed from: c, reason: collision with root package name */
    public java.lang.String f18102c;

    /* renamed from: d, reason: collision with root package name */
    public java.lang.String f18103d;

    public zzn(int i9, java.lang.String str, java.lang.String str2, java.lang.String str3) {
        this.f18100a = i9;
        this.f18101b = str;
        this.f18102c = str2;
        this.f18103d = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 2, this.f18100a);
        A3.b.w(parcel, 3, this.f18101b, false);
        A3.b.w(parcel, 4, this.f18102c, false);
        A3.b.w(parcel, 5, this.f18103d, false);
        A3.b.b(parcel, a9);
    }
}
