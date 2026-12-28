package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzgj extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.drive.zzgj> CREATOR = new com.google.android.gms.internal.drive.A();

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.drive.DriveId f17189a;

    /* renamed from: b, reason: collision with root package name */
    private final int f17190b;

    /* renamed from: c, reason: collision with root package name */
    private final int f17191c;

    public zzgj(com.google.android.gms.drive.DriveId driveId, int i9, int i10) {
        this.f17189a = driveId;
        this.f17190b = i9;
        this.f17191c = i10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 2, this.f17189a, i9, false);
        A3.b.n(parcel, 3, this.f17190b);
        A3.b.n(parcel, 4, this.f17191c);
        A3.b.b(parcel, a9);
    }
}
