package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.drive.DriveId;
import com.google.android.gms.drive.query.internal.FilterHolder;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class B implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        String str = null;
        String[] strArr = null;
        DriveId driveId = null;
        FilterHolder filterHolder = null;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            int w5 = A3.a.w(D5);
            if (w5 == 2) {
                str = A3.a.q(parcel, D5);
            } else if (w5 == 3) {
                strArr = A3.a.r(parcel, D5);
            } else if (w5 == 4) {
                driveId = (DriveId) A3.a.p(parcel, D5, DriveId.CREATOR);
            } else if (w5 != 5) {
                A3.a.L(parcel, D5);
            } else {
                filterHolder = (FilterHolder) A3.a.p(parcel, D5, FilterHolder.CREATOR);
            }
        }
        A3.a.v(parcel, M5);
        return new zzgm(str, strArr, driveId, filterHolder);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new zzgm[i5];
    }
}
