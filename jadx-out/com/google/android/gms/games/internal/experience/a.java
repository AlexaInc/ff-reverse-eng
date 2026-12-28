package com.google.android.gms.games.internal.experience;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class a implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        long j9 = 0;
        long j10 = 0;
        long j11 = 0;
        java.lang.String str = null;
        com.google.android.gms.games.GameEntity gameEntity = null;
        java.lang.String str2 = null;
        java.lang.String str3 = null;
        java.lang.String str4 = null;
        android.net.Uri uri = null;
        int i9 = 0;
        int i10 = 0;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            switch (A3.a.w(D9)) {
                case 1:
                    str = A3.a.q(parcel, D9);
                    break;
                case 2:
                    gameEntity = (com.google.android.gms.games.GameEntity) A3.a.p(parcel, D9, com.google.android.gms.games.GameEntity.CREATOR);
                    break;
                case 3:
                    str2 = A3.a.q(parcel, D9);
                    break;
                case 4:
                    str3 = A3.a.q(parcel, D9);
                    break;
                case 5:
                    str4 = A3.a.q(parcel, D9);
                    break;
                case 6:
                    uri = (android.net.Uri) A3.a.p(parcel, D9, android.net.Uri.CREATOR);
                    break;
                case 7:
                    j9 = A3.a.H(parcel, D9);
                    break;
                case 8:
                    j10 = A3.a.H(parcel, D9);
                    break;
                case 9:
                    j11 = A3.a.H(parcel, D9);
                    break;
                case 10:
                    i9 = A3.a.F(parcel, D9);
                    break;
                case 11:
                    i10 = A3.a.F(parcel, D9);
                    break;
                default:
                    A3.a.L(parcel, D9);
                    break;
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.games.internal.experience.ExperienceEventEntity(str, gameEntity, str2, str3, str4, uri, j9, j10, j11, i9, i10);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.games.internal.experience.ExperienceEventEntity[i9];
    }
}
