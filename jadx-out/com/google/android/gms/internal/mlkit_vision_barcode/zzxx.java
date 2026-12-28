package com.google.android.gms.internal.mlkit_vision_barcode;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzxx extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.mlkit_vision_barcode.zzxx> CREATOR = new k4.da();

    /* renamed from: a, reason: collision with root package name */
    private final int f18190a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f18191b;

    public zzxx(int i9, java.lang.String str) {
        this.f18190a = i9;
        this.f18191b = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f18190a);
        A3.b.w(parcel, 2, this.f18191b, false);
        A3.b.b(parcel, a9);
    }
}
