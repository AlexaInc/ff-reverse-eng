package com.google.android.gms.games.snapshot;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class a implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        com.google.android.gms.drive.Contents contents = null;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            if (A3.a.w(D9) != 1) {
                A3.a.L(parcel, D9);
            } else {
                contents = (com.google.android.gms.drive.Contents) A3.a.p(parcel, D9, com.google.android.gms.drive.Contents.CREATOR);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.games.snapshot.SnapshotContentsEntity(contents);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.games.snapshot.SnapshotContentsEntity[i9];
    }
}
