package T3;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class y implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        com.google.android.gms.games.PlayerLevel playerLevel = null;
        com.google.android.gms.games.PlayerLevel playerLevel2 = null;
        long j9 = 0;
        long j10 = 0;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 1) {
                j9 = A3.a.H(parcel, D9);
            } else if (w9 == 2) {
                j10 = A3.a.H(parcel, D9);
            } else if (w9 == 3) {
                playerLevel = (com.google.android.gms.games.PlayerLevel) A3.a.p(parcel, D9, com.google.android.gms.games.PlayerLevel.CREATOR);
            } else if (w9 != 4) {
                A3.a.L(parcel, D9);
            } else {
                playerLevel2 = (com.google.android.gms.games.PlayerLevel) A3.a.p(parcel, D9, com.google.android.gms.games.PlayerLevel.CREATOR);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.games.PlayerLevelInfo(j9, j10, playerLevel, playerLevel2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.games.PlayerLevelInfo[i9];
    }
}
