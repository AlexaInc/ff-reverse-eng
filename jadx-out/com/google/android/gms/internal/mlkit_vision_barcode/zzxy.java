package com.google.android.gms.internal.mlkit_vision_barcode;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzxy extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.mlkit_vision_barcode.zzxy> CREATOR = new k4.ea();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f18192a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f18193b;

    public zzxy(java.lang.String str, java.lang.String str2) {
        this.f18192a = str;
        this.f18193b = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        java.lang.String str = this.f18192a;
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 1, str, false);
        A3.b.w(parcel, 2, this.f18193b, false);
        A3.b.b(parcel, a9);
    }
}
