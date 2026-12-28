package com.google.android.gms.games.snapshot;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class b implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        com.google.android.gms.games.snapshot.SnapshotMetadataEntity snapshotMetadataEntity = null;
        com.google.android.gms.games.snapshot.SnapshotContentsEntity snapshotContentsEntity = null;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 1) {
                snapshotMetadataEntity = (com.google.android.gms.games.snapshot.SnapshotMetadataEntity) A3.a.p(parcel, D9, com.google.android.gms.games.snapshot.SnapshotMetadataEntity.CREATOR);
            } else if (w9 != 3) {
                A3.a.L(parcel, D9);
            } else {
                snapshotContentsEntity = (com.google.android.gms.games.snapshot.SnapshotContentsEntity) A3.a.p(parcel, D9, com.google.android.gms.games.snapshot.SnapshotContentsEntity.CREATOR);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.games.snapshot.SnapshotEntity(snapshotMetadataEntity, snapshotContentsEntity);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.games.snapshot.SnapshotEntity[i9];
    }
}
