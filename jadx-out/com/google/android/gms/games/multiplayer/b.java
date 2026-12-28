package com.google.android.gms.games.multiplayer;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class b implements android.os.Parcelable.Creator {
    public com.google.android.gms.games.multiplayer.ParticipantEntity a(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            A3.a.w(D9);
            A3.a.L(parcel, D9);
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.games.multiplayer.ParticipantEntity();
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.games.multiplayer.ParticipantEntity[i9];
    }
}
