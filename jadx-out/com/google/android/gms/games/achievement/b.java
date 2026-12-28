package com.google.android.gms.games.achievement;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class b implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        java.lang.String str = null;
        java.lang.String str2 = null;
        java.lang.String str3 = null;
        android.net.Uri uri = null;
        java.lang.String str4 = null;
        android.net.Uri uri2 = null;
        java.lang.String str5 = null;
        java.lang.String str6 = null;
        com.google.android.gms.games.PlayerEntity playerEntity = null;
        java.lang.String str7 = null;
        java.lang.String str8 = null;
        long j9 = 0;
        long j10 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        float f9 = -1.0f;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            switch (A3.a.w(D9)) {
                case 1:
                    str = A3.a.q(parcel, D9);
                    break;
                case 2:
                    i9 = A3.a.F(parcel, D9);
                    break;
                case 3:
                    str2 = A3.a.q(parcel, D9);
                    break;
                case 4:
                    str3 = A3.a.q(parcel, D9);
                    break;
                case 5:
                    uri = (android.net.Uri) A3.a.p(parcel, D9, android.net.Uri.CREATOR);
                    break;
                case 6:
                    str4 = A3.a.q(parcel, D9);
                    break;
                case 7:
                    uri2 = (android.net.Uri) A3.a.p(parcel, D9, android.net.Uri.CREATOR);
                    break;
                case 8:
                    str5 = A3.a.q(parcel, D9);
                    break;
                case 9:
                    i10 = A3.a.F(parcel, D9);
                    break;
                case 10:
                    str6 = A3.a.q(parcel, D9);
                    break;
                case 11:
                    playerEntity = (com.google.android.gms.games.PlayerEntity) A3.a.p(parcel, D9, com.google.android.gms.games.PlayerEntity.CREATOR);
                    break;
                case 12:
                    i11 = A3.a.F(parcel, D9);
                    break;
                case 13:
                    i12 = A3.a.F(parcel, D9);
                    break;
                case 14:
                    str7 = A3.a.q(parcel, D9);
                    break;
                case 15:
                    j9 = A3.a.H(parcel, D9);
                    break;
                case 16:
                    j10 = A3.a.H(parcel, D9);
                    break;
                case 17:
                    f9 = A3.a.B(parcel, D9);
                    break;
                case 18:
                    str8 = A3.a.q(parcel, D9);
                    break;
                default:
                    A3.a.L(parcel, D9);
                    break;
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.games.achievement.AchievementEntity(str, i9, str2, str3, uri, str4, uri2, str5, i10, str6, playerEntity, i11, i12, str7, j9, j10, f9, str8);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.games.achievement.AchievementEntity[i9];
    }
}
