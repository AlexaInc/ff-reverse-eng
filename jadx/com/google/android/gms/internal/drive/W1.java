package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.drive.Contents;
import com.google.android.gms.drive.DriveId;
import com.google.android.gms.drive.metadata.internal.MetadataBundle;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class W1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        DriveId driveId = null;
        MetadataBundle metadataBundle = null;
        Contents contents = null;
        String str = null;
        boolean z5 = false;
        int i5 = 0;
        int i6 = 0;
        boolean z6 = false;
        boolean z7 = true;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            switch (A3.a.w(D5)) {
                case 2:
                    driveId = (DriveId) A3.a.p(parcel, D5, DriveId.CREATOR);
                    break;
                case 3:
                    metadataBundle = (MetadataBundle) A3.a.p(parcel, D5, MetadataBundle.CREATOR);
                    break;
                case 4:
                    contents = (Contents) A3.a.p(parcel, D5, Contents.CREATOR);
                    break;
                case 5:
                    z5 = A3.a.x(parcel, D5);
                    break;
                case 6:
                    str = A3.a.q(parcel, D5);
                    break;
                case 7:
                    i5 = A3.a.F(parcel, D5);
                    break;
                case 8:
                    i6 = A3.a.F(parcel, D5);
                    break;
                case 9:
                    z6 = A3.a.x(parcel, D5);
                    break;
                case 10:
                    z7 = A3.a.x(parcel, D5);
                    break;
                default:
                    A3.a.L(parcel, D5);
                    break;
            }
        }
        A3.a.v(parcel, M5);
        return new zzm(driveId, metadataBundle, contents, z5, str, i5, i6, z6, z7);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new zzm[i5];
    }
}
