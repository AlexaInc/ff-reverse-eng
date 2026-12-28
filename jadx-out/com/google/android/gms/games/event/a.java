package com.google.android.gms.games.event;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class a implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        java.lang.String str = null;
        java.lang.String str2 = null;
        java.lang.String str3 = null;
        android.net.Uri uri = null;
        java.lang.String str4 = null;
        com.google.android.gms.games.PlayerEntity playerEntity = null;
        java.lang.String str5 = null;
        long j9 = 0;
        boolean z9 = false;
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
                    str3 = A3.a.q(parcel, D9);
                    break;
                case 4:
                    uri = (android.net.Uri) A3.a.p(parcel, D9, android.net.Uri.CREATOR);
                    break;
                case 5:
                    str4 = A3.a.q(parcel, D9);
                    break;
                case 6:
                    playerEntity = (com.google.android.gms.games.PlayerEntity) A3.a.p(parcel, D9, com.google.android.gms.games.PlayerEntity.CREATOR);
                    break;
                case 7:
                    j9 = A3.a.H(parcel, D9);
                    break;
                case 8:
                    str5 = A3.a.q(parcel, D9);
                    break;
                case 9:
                    z9 = A3.a.x(parcel, D9);
                    break;
                default:
                    A3.a.L(parcel, D9);
                    break;
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.games.event.EventEntity(str, str2, str3, uri, str4, playerEntity, j9, str5, z9);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.games.event.EventEntity[i9];
    }
}
