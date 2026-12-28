package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzgw extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.drive.zzgw> CREATOR = new com.google.android.gms.internal.drive.G();

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.drive.DriveId f17204a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.List f17205b;

    public zzgw(com.google.android.gms.drive.DriveId driveId, java.util.List list) {
        this.f17204a = driveId;
        this.f17205b = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 2, this.f17204a, i9, false);
        A3.b.A(parcel, 3, this.f17205b, false);
        A3.b.b(parcel, a9);
    }
}
