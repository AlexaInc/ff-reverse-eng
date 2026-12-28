package W3;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class c implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        com.google.android.gms.common.api.Status status = null;
        java.lang.String str = null;
        com.google.android.gms.games.internal.player.StockProfileImageEntity stockProfileImageEntity = null;
        com.google.android.gms.games.internal.player.zzh zzhVar = null;
        boolean z9 = false;
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        int i9 = 0;
        boolean z14 = false;
        boolean z15 = false;
        int i10 = 0;
        int i11 = 0;
        boolean z16 = false;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            switch (A3.a.w(D9)) {
                case 1:
                    status = (com.google.android.gms.common.api.Status) A3.a.p(parcel, D9, com.google.android.gms.common.api.Status.CREATOR);
                    break;
                case 2:
                    str = A3.a.q(parcel, D9);
                    break;
                case 3:
                    z9 = A3.a.x(parcel, D9);
                    break;
                case 4:
                    z10 = A3.a.x(parcel, D9);
                    break;
                case 5:
                    z11 = A3.a.x(parcel, D9);
                    break;
                case 6:
                    stockProfileImageEntity = (com.google.android.gms.games.internal.player.StockProfileImageEntity) A3.a.p(parcel, D9, com.google.android.gms.games.internal.player.StockProfileImageEntity.CREATOR);
                    break;
                case 7:
                    z12 = A3.a.x(parcel, D9);
                    break;
                case 8:
                    z13 = A3.a.x(parcel, D9);
                    break;
                case 9:
                    i9 = A3.a.F(parcel, D9);
                    break;
                case 10:
                    z14 = A3.a.x(parcel, D9);
                    break;
                case 11:
                    z15 = A3.a.x(parcel, D9);
                    break;
                case 12:
                    i10 = A3.a.F(parcel, D9);
                    break;
                case 13:
                    i11 = A3.a.F(parcel, D9);
                    break;
                case 14:
                    z16 = A3.a.x(parcel, D9);
                    break;
                case 15:
                    zzhVar = (com.google.android.gms.games.internal.player.zzh) A3.a.p(parcel, D9, com.google.android.gms.games.internal.player.zzh.CREATOR);
                    break;
                default:
                    A3.a.L(parcel, D9);
                    break;
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.games.internal.player.ProfileSettingsEntity(status, str, z9, z10, z11, stockProfileImageEntity, z12, z13, i9, z14, z15, i10, i11, z16, zzhVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.games.internal.player.ProfileSettingsEntity[i9];
    }
}
