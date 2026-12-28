package com.google.android.gms.games.video;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class VideoCapabilities extends com.google.android.gms.games.internal.zzh {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.games.video.VideoCapabilities> CREATOR = new Z3.a();

    /* renamed from: a, reason: collision with root package name */
    private final boolean f16769a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f16770b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f16771c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean[] f16772d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean[] f16773e;

    public VideoCapabilities(boolean z9, boolean z10, boolean z11, boolean[] zArr, boolean[] zArr2) {
        this.f16769a = z9;
        this.f16770b = z10;
        this.f16771c = z11;
        this.f16772d = zArr;
        this.f16773e = zArr2;
    }

    public boolean[] I2() {
        return this.f16772d;
    }

    public boolean[] J2() {
        return this.f16773e;
    }

    public boolean K2() {
        return this.f16769a;
    }

    public boolean L2() {
        return this.f16770b;
    }

    public boolean M2() {
        return this.f16771c;
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.games.video.VideoCapabilities)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        com.google.android.gms.games.video.VideoCapabilities videoCapabilities = (com.google.android.gms.games.video.VideoCapabilities) obj;
        return z3.AbstractC3517i.a(videoCapabilities.I2(), I2()) && z3.AbstractC3517i.a(videoCapabilities.J2(), J2()) && z3.AbstractC3517i.a(java.lang.Boolean.valueOf(videoCapabilities.K2()), java.lang.Boolean.valueOf(K2())) && z3.AbstractC3517i.a(java.lang.Boolean.valueOf(videoCapabilities.L2()), java.lang.Boolean.valueOf(L2())) && z3.AbstractC3517i.a(java.lang.Boolean.valueOf(videoCapabilities.M2()), java.lang.Boolean.valueOf(M2()));
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(I2(), J2(), java.lang.Boolean.valueOf(K2()), java.lang.Boolean.valueOf(L2()), java.lang.Boolean.valueOf(M2()));
    }

    public java.lang.String toString() {
        return z3.AbstractC3517i.c(this).a("SupportedCaptureModes", I2()).a("SupportedQualityLevels", J2()).a("CameraSupported", java.lang.Boolean.valueOf(K2())).a("MicSupported", java.lang.Boolean.valueOf(L2())).a("StorageWriteSupported", java.lang.Boolean.valueOf(M2())).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.c(parcel, 1, K2());
        A3.b.c(parcel, 2, L2());
        A3.b.c(parcel, 3, M2());
        A3.b.d(parcel, 4, I2(), false);
        A3.b.d(parcel, 5, J2(), false);
        A3.b.b(parcel, a9);
    }
}
