package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.drive.DriveId;
import com.google.android.gms.drive.metadata.internal.MetadataBundle;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class r2 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        MetadataBundle metadataBundle = null;
        String str = null;
        DriveId driveId = null;
        Integer num = null;
        int i5 = 0;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            int w5 = A3.a.w(D5);
            if (w5 == 2) {
                metadataBundle = (MetadataBundle) A3.a.p(parcel, D5, MetadataBundle.CREATOR);
            } else if (w5 == 3) {
                i5 = A3.a.F(parcel, D5);
            } else if (w5 == 4) {
                str = A3.a.q(parcel, D5);
            } else if (w5 == 5) {
                driveId = (DriveId) A3.a.p(parcel, D5, DriveId.CREATOR);
            } else if (w5 != 6) {
                A3.a.L(parcel, D5);
            } else {
                num = A3.a.G(parcel, D5);
            }
        }
        A3.a.v(parcel, M5);
        return new zzu(metadataBundle, i5, str, driveId, num);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new zzu[i5];
    }
}
