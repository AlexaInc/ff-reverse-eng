package com.google.android.gms.games.internal.player;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class a implements android.os.Parcelable.Creator {
    static void a(com.google.android.gms.games.internal.player.MostRecentGameInfoEntity mostRecentGameInfoEntity, android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 1, mostRecentGameInfoEntity.b(), false);
        A3.b.w(parcel, 2, mostRecentGameInfoEntity.f(), false);
        A3.b.r(parcel, 3, mostRecentGameInfoEntity.zza());
        A3.b.u(parcel, 4, mostRecentGameInfoEntity.c(), i9, false);
        A3.b.u(parcel, 5, mostRecentGameInfoEntity.a(), i9, false);
        A3.b.u(parcel, 6, mostRecentGameInfoEntity.zzb(), i9, false);
        A3.b.b(parcel, a9);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        java.lang.String str = null;
        java.lang.String str2 = null;
        android.net.Uri uri = null;
        android.net.Uri uri2 = null;
        android.net.Uri uri3 = null;
        long j9 = 0;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            switch (A3.a.w(D9)) {
                case 1:
                    str = A3.a.q(parcel, D9);
                    break;
                case 2:
                    str2 = A3.a.q(parcel, D9);
                    break;
                case 3:
                    j9 = A3.a.H(parcel, D9);
                    break;
                case 4:
                    uri = (android.net.Uri) A3.a.p(parcel, D9, android.net.Uri.CREATOR);
                    break;
                case 5:
                    uri2 = (android.net.Uri) A3.a.p(parcel, D9, android.net.Uri.CREATOR);
                    break;
                case 6:
                    uri3 = (android.net.Uri) A3.a.p(parcel, D9, android.net.Uri.CREATOR);
                    break;
                default:
                    A3.a.L(parcel, D9);
                    break;
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.games.internal.player.MostRecentGameInfoEntity(str, str2, j9, uri, uri2, uri3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.games.internal.player.MostRecentGameInfoEntity[i9];
    }
}
