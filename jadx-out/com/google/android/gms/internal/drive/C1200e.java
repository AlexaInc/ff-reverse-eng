package com.google.android.gms.internal.drive;

/* renamed from: com.google.android.gms.internal.drive.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1200e implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        com.google.android.gms.drive.DriveId driveId = null;
        boolean z9 = false;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 2) {
                driveId = (com.google.android.gms.drive.DriveId) A3.a.p(parcel, D9, com.google.android.gms.drive.DriveId.CREATOR);
            } else if (w9 != 3) {
                A3.a.L(parcel, D9);
            } else {
                z9 = A3.a.x(parcel, D9);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.internal.drive.zzek(driveId, z9);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.internal.drive.zzek[i9];
    }
}
