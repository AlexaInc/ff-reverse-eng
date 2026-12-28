package com.google.android.gms.games.snapshot;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        SnapshotMetadataEntity snapshotMetadataEntity = null;
        SnapshotContentsEntity snapshotContentsEntity = null;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            int w5 = A3.a.w(D5);
            if (w5 == 1) {
                snapshotMetadataEntity = (SnapshotMetadataEntity) A3.a.p(parcel, D5, SnapshotMetadataEntity.CREATOR);
            } else if (w5 != 3) {
                A3.a.L(parcel, D5);
            } else {
                snapshotContentsEntity = (SnapshotContentsEntity) A3.a.p(parcel, D5, SnapshotContentsEntity.CREATOR);
            }
        }
        A3.a.v(parcel, M5);
        return new SnapshotEntity(snapshotMetadataEntity, snapshotContentsEntity);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new SnapshotEntity[i5];
    }
}
