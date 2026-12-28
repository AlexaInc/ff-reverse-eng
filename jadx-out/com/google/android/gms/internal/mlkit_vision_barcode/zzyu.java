package com.google.android.gms.internal.mlkit_vision_barcode;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzyu extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.mlkit_vision_barcode.zzyu> CREATOR = new k4.ha();

    /* renamed from: a, reason: collision with root package name */
    private final int f18216a;

    /* renamed from: b, reason: collision with root package name */
    private final int f18217b;

    /* renamed from: c, reason: collision with root package name */
    private final int f18218c;

    /* renamed from: d, reason: collision with root package name */
    private final int f18219d;

    /* renamed from: e, reason: collision with root package name */
    private final long f18220e;

    public zzyu(int i9, int i10, int i11, int i12, long j9) {
        this.f18216a = i9;
        this.f18217b = i10;
        this.f18218c = i11;
        this.f18219d = i12;
        this.f18220e = j9;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int i10 = this.f18216a;
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, i10);
        A3.b.n(parcel, 2, this.f18217b);
        A3.b.n(parcel, 3, this.f18218c);
        A3.b.n(parcel, 4, this.f18219d);
        A3.b.r(parcel, 5, this.f18220e);
        A3.b.b(parcel, a9);
    }
}
