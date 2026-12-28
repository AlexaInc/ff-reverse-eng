package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.drive.DriveId;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class U implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        DriveId driveId = null;
        long j5 = 0;
        long j6 = 0;
        int i5 = 0;
        int i6 = 0;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            int w5 = A3.a.w(D5);
            if (w5 == 2) {
                i5 = A3.a.F(parcel, D5);
            } else if (w5 == 3) {
                driveId = (DriveId) A3.a.p(parcel, D5, DriveId.CREATOR);
            } else if (w5 == 4) {
                i6 = A3.a.F(parcel, D5);
            } else if (w5 == 5) {
                j5 = A3.a.H(parcel, D5);
            } else if (w5 != 6) {
                A3.a.L(parcel, D5);
            } else {
                j6 = A3.a.H(parcel, D5);
            }
        }
        A3.a.v(parcel, M5);
        return new zzh(i5, driveId, i6, j5, j6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new zzh[i5];
    }
}
