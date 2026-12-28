package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzu extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.drive.zzu> CREATOR = new com.google.android.gms.internal.drive.r2();

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.drive.metadata.internal.MetadataBundle f17234a;

    /* renamed from: b, reason: collision with root package name */
    private final int f17235b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f17236c;

    /* renamed from: d, reason: collision with root package name */
    private final com.google.android.gms.drive.DriveId f17237d;

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.Integer f17238e;

    public zzu(com.google.android.gms.drive.metadata.internal.MetadataBundle metadataBundle, int i9, java.lang.String str, com.google.android.gms.drive.DriveId driveId, java.lang.Integer num) {
        this.f17234a = metadataBundle;
        this.f17235b = i9;
        this.f17236c = str;
        this.f17237d = driveId;
        this.f17238e = num;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 2, this.f17234a, i9, false);
        A3.b.n(parcel, 3, this.f17235b);
        A3.b.w(parcel, 4, this.f17236c, false);
        A3.b.u(parcel, 5, this.f17237d, i9, false);
        A3.b.q(parcel, 6, this.f17238e, false);
        A3.b.b(parcel, a9);
    }
}
