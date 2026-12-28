package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzek extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.drive.zzek> CREATOR = new com.google.android.gms.internal.drive.C1200e();

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.drive.DriveId f17152a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f17153b;

    public zzek(com.google.android.gms.drive.DriveId driveId, boolean z9) {
        this.f17152a = driveId;
        this.f17153b = z9;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 2, this.f17152a, i9, false);
        A3.b.c(parcel, 3, this.f17153b);
        A3.b.b(parcel, a9);
    }
}
