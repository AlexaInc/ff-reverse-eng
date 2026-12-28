package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.drive.DriveId;
import com.google.android.gms.drive.events.zze;
import com.google.android.gms.drive.events.zzt;
import com.google.android.gms.drive.events.zzx;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class K0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        DriveId driveId = null;
        zze zzeVar = null;
        zzx zzxVar = null;
        zzt zztVar = null;
        int i5 = 0;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            int w5 = A3.a.w(D5);
            if (w5 == 2) {
                driveId = (DriveId) A3.a.p(parcel, D5, DriveId.CREATOR);
            } else if (w5 == 3) {
                i5 = A3.a.F(parcel, D5);
            } else if (w5 == 4) {
                zzeVar = (zze) A3.a.p(parcel, D5, zze.CREATOR);
            } else if (w5 == 5) {
                zzxVar = (zzx) A3.a.p(parcel, D5, zzx.CREATOR);
            } else if (w5 != 6) {
                A3.a.L(parcel, D5);
            } else {
                zztVar = (zzt) A3.a.p(parcel, D5, zzt.CREATOR);
            }
        }
        A3.a.v(parcel, M5);
        return new zzj(driveId, i5, zzeVar, zzxVar, zztVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new zzj[i5];
    }
}
