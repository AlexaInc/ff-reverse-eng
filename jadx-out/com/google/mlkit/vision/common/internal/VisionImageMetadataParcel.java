package com.google.mlkit.vision.common.internal;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class VisionImageMetadataParcel extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.mlkit.vision.common.internal.VisionImageMetadataParcel> CREATOR = new k6.C2684j();

    /* renamed from: a, reason: collision with root package name */
    public final int f22531a;

    /* renamed from: b, reason: collision with root package name */
    public final int f22532b;

    /* renamed from: c, reason: collision with root package name */
    public final long f22533c;

    /* renamed from: d, reason: collision with root package name */
    public final int f22534d;

    /* renamed from: e, reason: collision with root package name */
    public final int f22535e;

    public VisionImageMetadataParcel(int i9, int i10, int i11, long j9, int i12) {
        this.f22531a = i9;
        this.f22532b = i10;
        this.f22535e = i11;
        this.f22533c = j9;
        this.f22534d = i12;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f22531a);
        A3.b.n(parcel, 2, this.f22532b);
        A3.b.n(parcel, 3, this.f22535e);
        A3.b.r(parcel, 4, this.f22533c);
        A3.b.n(parcel, 5, this.f22534d);
        A3.b.b(parcel, a9);
    }
}
