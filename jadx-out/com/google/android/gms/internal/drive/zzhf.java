package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzhf extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.drive.zzhf> CREATOR = new com.google.android.gms.internal.drive.K();

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.drive.DriveId f17214a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.drive.metadata.internal.MetadataBundle f17215b;

    public zzhf(com.google.android.gms.drive.DriveId driveId, com.google.android.gms.drive.metadata.internal.MetadataBundle metadataBundle) {
        this.f17214a = driveId;
        this.f17215b = metadataBundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 2, this.f17214a, i9, false);
        A3.b.u(parcel, 3, this.f17215b, i9, false);
        A3.b.b(parcel, a9);
    }
}
