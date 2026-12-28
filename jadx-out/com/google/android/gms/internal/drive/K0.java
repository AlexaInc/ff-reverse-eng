package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class K0 implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        com.google.android.gms.drive.DriveId driveId = null;
        com.google.android.gms.drive.events.zze zzeVar = null;
        com.google.android.gms.drive.events.zzx zzxVar = null;
        com.google.android.gms.drive.events.zzt zztVar = null;
        int i9 = 0;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 2) {
                driveId = (com.google.android.gms.drive.DriveId) A3.a.p(parcel, D9, com.google.android.gms.drive.DriveId.CREATOR);
            } else if (w9 == 3) {
                i9 = A3.a.F(parcel, D9);
            } else if (w9 == 4) {
                zzeVar = (com.google.android.gms.drive.events.zze) A3.a.p(parcel, D9, com.google.android.gms.drive.events.zze.CREATOR);
            } else if (w9 == 5) {
                zzxVar = (com.google.android.gms.drive.events.zzx) A3.a.p(parcel, D9, com.google.android.gms.drive.events.zzx.CREATOR);
            } else if (w9 != 6) {
                A3.a.L(parcel, D9);
            } else {
                zztVar = (com.google.android.gms.drive.events.zzt) A3.a.p(parcel, D9, com.google.android.gms.drive.events.zzt.CREATOR);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.internal.drive.zzj(driveId, i9, zzeVar, zzxVar, zztVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.internal.drive.zzj[i9];
    }
}
