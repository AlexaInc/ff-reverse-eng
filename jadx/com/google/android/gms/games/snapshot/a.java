package com.google.android.gms.games.snapshot;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.drive.Contents;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        Contents contents = null;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            if (A3.a.w(D5) != 1) {
                A3.a.L(parcel, D5);
            } else {
                contents = (Contents) A3.a.p(parcel, D5, Contents.CREATOR);
            }
        }
        A3.a.v(parcel, M5);
        return new SnapshotContentsEntity(contents);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new SnapshotContentsEntity[i5];
    }
}
