package com.google.android.gms.games.internal.game;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class b implements android.os.Parcelable.Creator {
    public com.google.android.gms.games.internal.game.GameBadgeEntity a(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        java.lang.String str = null;
        java.lang.String str2 = null;
        android.net.Uri uri = null;
        int i9 = 0;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 1) {
                i9 = A3.a.F(parcel, D9);
            } else if (w9 == 2) {
                str = A3.a.q(parcel, D9);
            } else if (w9 == 3) {
                str2 = A3.a.q(parcel, D9);
            } else if (w9 != 4) {
                A3.a.L(parcel, D9);
            } else {
                uri = (android.net.Uri) A3.a.p(parcel, D9, android.net.Uri.CREATOR);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.games.internal.game.GameBadgeEntity(i9, str, str2, uri);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.games.internal.game.GameBadgeEntity[i9];
    }
}
