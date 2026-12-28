package com.google.android.gms.drive.query.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.drive.metadata.internal.MetadataBundle;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class f implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        MetadataBundle metadataBundle = null;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            if (A3.a.w(D5) != 1) {
                A3.a.L(parcel, D5);
            } else {
                metadataBundle = (MetadataBundle) A3.a.p(parcel, D5, MetadataBundle.CREATOR);
            }
        }
        A3.a.v(parcel, M5);
        return new zzp(metadataBundle);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new zzp[i5];
    }
}
