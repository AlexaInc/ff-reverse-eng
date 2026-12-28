package com.google.android.gms.games.video;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class VideoConfiguration extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.games.video.VideoConfiguration> CREATOR = new Z3.b();

    /* renamed from: a, reason: collision with root package name */
    private final int f16774a;

    /* renamed from: b, reason: collision with root package name */
    private final int f16775b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f16776c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f16777d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f16778e;

    public VideoConfiguration(int i9, int i10, boolean z9, boolean z10, boolean z11) {
        z3.AbstractC3519k.a(N2(i9, false));
        z3.AbstractC3519k.a(M2(i10, false));
        this.f16774a = i9;
        this.f16775b = i10;
        this.f16776c = z9;
        this.f16777d = z10;
        this.f16778e = z11;
    }

    public static boolean M2(int i9, boolean z9) {
        if (i9 != -1) {
            z9 = true;
            if (i9 != 0 && i9 != 1) {
                return false;
            }
        }
        return z9;
    }

    public static boolean N2(int i9, boolean z9) {
        if (i9 != -1) {
            z9 = true;
            if (i9 != 0 && i9 != 1 && i9 != 2 && i9 != 3) {
                return false;
            }
        }
        return z9;
    }

    public boolean I2() {
        return this.f16777d;
    }

    public int J2() {
        return this.f16775b;
    }

    public boolean K2() {
        return this.f16778e;
    }

    public int L2() {
        return this.f16774a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, L2());
        A3.b.n(parcel, 2, J2());
        A3.b.c(parcel, 7, this.f16776c);
        A3.b.c(parcel, 8, I2());
        A3.b.c(parcel, 9, K2());
        A3.b.b(parcel, a9);
    }
}
