package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzfn extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.drive.zzfn> CREATOR = new com.google.android.gms.internal.drive.C1233p();

    /* renamed from: a, reason: collision with root package name */
    com.google.android.gms.drive.DriveId f17169a;

    public zzfn(com.google.android.gms.drive.DriveId driveId) {
        this.f17169a = driveId;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 2, this.f17169a, i9, false);
        A3.b.b(parcel, a9);
    }
}
