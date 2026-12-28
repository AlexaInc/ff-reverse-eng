package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzy extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.drive.zzy> CREATOR = new com.google.android.gms.internal.drive.t2();

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.drive.DriveId f17247a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.drive.metadata.internal.MetadataBundle f17248b;

    public zzy(com.google.android.gms.drive.DriveId driveId, com.google.android.gms.drive.metadata.internal.MetadataBundle metadataBundle) {
        this.f17247a = (com.google.android.gms.drive.DriveId) z3.AbstractC3519k.l(driveId);
        this.f17248b = (com.google.android.gms.drive.metadata.internal.MetadataBundle) z3.AbstractC3519k.l(metadataBundle);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 2, this.f17247a, i9, false);
        A3.b.u(parcel, 3, this.f17248b, i9, false);
        A3.b.b(parcel, a9);
    }
}
