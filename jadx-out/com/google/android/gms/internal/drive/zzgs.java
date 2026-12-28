package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzgs extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.drive.zzgs> CREATOR = new com.google.android.gms.internal.drive.E();

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.drive.DriveId f17200a;

    /* renamed from: b, reason: collision with root package name */
    private final int f17201b;

    /* renamed from: c, reason: collision with root package name */
    private final com.google.android.gms.drive.events.zzt f17202c;

    zzgs(com.google.android.gms.drive.DriveId driveId, int i9, com.google.android.gms.drive.events.zzt zztVar) {
        this.f17200a = driveId;
        this.f17201b = i9;
        this.f17202c = zztVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 2, this.f17200a, i9, false);
        A3.b.n(parcel, 3, this.f17201b);
        A3.b.u(parcel, 4, this.f17202c, i9, false);
        A3.b.b(parcel, a9);
    }
}
