package com.google.android.gms.internal.mlkit_vision_barcode;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzxu extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.mlkit_vision_barcode.zzxu> CREATOR = new k4.W9();

    /* renamed from: a, reason: collision with root package name */
    private final int f18177a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f18178b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f18179c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.String f18180d;

    public zzxu(int i9, java.lang.String str, java.lang.String str2, java.lang.String str3) {
        this.f18177a = i9;
        this.f18178b = str;
        this.f18179c = str2;
        this.f18180d = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f18177a);
        A3.b.w(parcel, 2, this.f18178b, false);
        A3.b.w(parcel, 3, this.f18179c, false);
        A3.b.w(parcel, 4, this.f18180d, false);
        A3.b.b(parcel, a9);
    }
}
