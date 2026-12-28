package com.google.android.gms.games.snapshot;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class d implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        com.google.android.gms.games.GameEntity gameEntity = null;
        com.google.android.gms.games.PlayerEntity playerEntity = null;
        java.lang.String str = null;
        android.net.Uri uri = null;
        java.lang.String str2 = null;
        java.lang.String str3 = null;
        java.lang.String str4 = null;
        java.lang.String str5 = null;
        java.lang.String str6 = null;
        long j9 = 0;
        long j10 = 0;
        long j11 = 0;
        float f9 = 0.0f;
        boolean z9 = false;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            switch (A3.a.w(D9)) {
                case 1:
                    gameEntity = (com.google.android.gms.games.GameEntity) A3.a.p(parcel, D9, com.google.android.gms.games.GameEntity.CREATOR);
                    break;
                case 2:
                    playerEntity = (com.google.android.gms.games.PlayerEntity) A3.a.p(parcel, D9, com.google.android.gms.games.PlayerEntity.CREATOR);
                    break;
                case 3:
                    str = A3.a.q(parcel, D9);
                    break;
                case 4:
                default:
                    A3.a.L(parcel, D9);
                    break;
                case 5:
                    uri = (android.net.Uri) A3.a.p(parcel, D9, android.net.Uri.CREATOR);
                    break;
                case 6:
                    str2 = A3.a.q(parcel, D9);
                    break;
                case 7:
                    str3 = A3.a.q(parcel, D9);
                    break;
                case 8:
                    str4 = A3.a.q(parcel, D9);
                    break;
                case 9:
                    j9 = A3.a.H(parcel, D9);
                    break;
                case 10:
                    j10 = A3.a.H(parcel, D9);
                    break;
                case 11:
                    f9 = A3.a.B(parcel, D9);
                    break;
                case 12:
                    str5 = A3.a.q(parcel, D9);
                    break;
                case 13:
                    z9 = A3.a.x(parcel, D9);
                    break;
                case 14:
                    j11 = A3.a.H(parcel, D9);
                    break;
                case 15:
                    str6 = A3.a.q(parcel, D9);
                    break;
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.games.snapshot.SnapshotMetadataEntity(gameEntity, playerEntity, str, uri, str2, str3, str4, j9, j10, f9, str5, z9, j11, str6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.games.snapshot.SnapshotMetadataEntity[i9];
    }
}
