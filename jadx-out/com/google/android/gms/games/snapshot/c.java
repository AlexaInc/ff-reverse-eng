package com.google.android.gms.games.snapshot;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class c implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        java.lang.String str = null;
        java.lang.Long l9 = null;
        com.google.android.gms.common.data.BitmapTeleporter bitmapTeleporter = null;
        android.net.Uri uri = null;
        java.lang.Long l10 = null;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 1) {
                str = A3.a.q(parcel, D9);
            } else if (w9 == 2) {
                l9 = A3.a.I(parcel, D9);
            } else if (w9 == 4) {
                uri = (android.net.Uri) A3.a.p(parcel, D9, android.net.Uri.CREATOR);
            } else if (w9 == 5) {
                bitmapTeleporter = (com.google.android.gms.common.data.BitmapTeleporter) A3.a.p(parcel, D9, com.google.android.gms.common.data.BitmapTeleporter.CREATOR);
            } else if (w9 != 6) {
                A3.a.L(parcel, D9);
            } else {
                l10 = A3.a.I(parcel, D9);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.games.snapshot.SnapshotMetadataChangeEntity(str, l9, bitmapTeleporter, uri, l10);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.games.snapshot.SnapshotMetadataChangeEntity[i9];
    }
}
