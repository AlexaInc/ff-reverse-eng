package com.google.android.gms.internal.mlkit_vision_barcode;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzyd extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.mlkit_vision_barcode.zzyd> CREATOR = new k4.R9();

    /* renamed from: a, reason: collision with root package name */
    private final int f18214a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f18215b;

    public zzyd(int i9, boolean z9) {
        this.f18214a = i9;
        this.f18215b = z9;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int i10 = this.f18214a;
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, i10);
        A3.b.c(parcel, 2, this.f18215b);
        A3.b.b(parcel, a9);
    }
}
