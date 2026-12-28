package com.google.android.gms.games.stats;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class a implements android.os.Parcelable.Creator {
    static void a(com.google.android.gms.games.stats.PlayerStatsEntity playerStatsEntity, android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.k(parcel, 1, playerStatsEntity.G2());
        A3.b.k(parcel, 2, playerStatsEntity.u());
        A3.b.n(parcel, 3, playerStatsEntity.o2());
        A3.b.n(parcel, 4, playerStatsEntity.l1());
        A3.b.n(parcel, 5, playerStatsEntity.S());
        A3.b.k(parcel, 6, playerStatsEntity.f1());
        A3.b.k(parcel, 7, playerStatsEntity.a0());
        A3.b.f(parcel, 8, playerStatsEntity.zza(), false);
        A3.b.k(parcel, 9, playerStatsEntity.j1());
        A3.b.k(parcel, 10, playerStatsEntity.l2());
        A3.b.k(parcel, 11, playerStatsEntity.r0());
        A3.b.b(parcel, a9);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        android.os.Bundle bundle = null;
        float f9 = 0.0f;
        float f10 = 0.0f;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        float f11 = 0.0f;
        float f12 = 0.0f;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            switch (A3.a.w(D9)) {
                case 1:
                    f9 = A3.a.B(parcel, D9);
                    break;
                case 2:
                    f10 = A3.a.B(parcel, D9);
                    break;
                case 3:
                    i9 = A3.a.F(parcel, D9);
                    break;
                case 4:
                    i10 = A3.a.F(parcel, D9);
                    break;
                case 5:
                    i11 = A3.a.F(parcel, D9);
                    break;
                case 6:
                    f11 = A3.a.B(parcel, D9);
                    break;
                case 7:
                    f12 = A3.a.B(parcel, D9);
                    break;
                case 8:
                    bundle = A3.a.f(parcel, D9);
                    break;
                case 9:
                    f13 = A3.a.B(parcel, D9);
                    break;
                case 10:
                    f14 = A3.a.B(parcel, D9);
                    break;
                case 11:
                    f15 = A3.a.B(parcel, D9);
                    break;
                default:
                    A3.a.L(parcel, D9);
                    break;
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.games.stats.PlayerStatsEntity(f9, f10, i9, i10, i11, f11, f12, bundle, f13, f14, f15);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.games.stats.PlayerStatsEntity[i9];
    }
}
