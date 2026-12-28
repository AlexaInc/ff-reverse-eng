package com.google.android.gms.internal.mlkit_vision_barcode;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzxq extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.mlkit_vision_barcode.zzxq> CREATOR = new k4.S9();

    /* renamed from: a, reason: collision with root package name */
    private final int f18141a;

    /* renamed from: b, reason: collision with root package name */
    private final int f18142b;

    /* renamed from: c, reason: collision with root package name */
    private final int f18143c;

    /* renamed from: d, reason: collision with root package name */
    private final int f18144d;

    /* renamed from: e, reason: collision with root package name */
    private final int f18145e;

    /* renamed from: f, reason: collision with root package name */
    private final int f18146f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f18147g;

    /* renamed from: h, reason: collision with root package name */
    private final java.lang.String f18148h;

    public zzxq(int i9, int i10, int i11, int i12, int i13, int i14, boolean z9, java.lang.String str) {
        this.f18141a = i9;
        this.f18142b = i10;
        this.f18143c = i11;
        this.f18144d = i12;
        this.f18145e = i13;
        this.f18146f = i14;
        this.f18147g = z9;
        this.f18148h = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f18141a);
        A3.b.n(parcel, 2, this.f18142b);
        A3.b.n(parcel, 3, this.f18143c);
        A3.b.n(parcel, 4, this.f18144d);
        A3.b.n(parcel, 5, this.f18145e);
        A3.b.n(parcel, 6, this.f18146f);
        A3.b.c(parcel, 7, this.f18147g);
        A3.b.w(parcel, 8, this.f18148h, false);
        A3.b.b(parcel, a9);
    }
}
