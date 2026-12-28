package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzgo extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.drive.zzgo> CREATOR = new com.google.android.gms.internal.drive.C();

    /* renamed from: a, reason: collision with root package name */
    private final int f17196a;

    /* renamed from: b, reason: collision with root package name */
    private final int f17197b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f17198c;

    zzgo(int i9, int i10, boolean z9) {
        this.f17196a = i9;
        this.f17197b = i10;
        this.f17198c = z9;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 2, this.f17196a);
        A3.b.n(parcel, 3, this.f17197b);
        A3.b.c(parcel, 4, this.f17198c);
        A3.b.b(parcel, a9);
    }
}
