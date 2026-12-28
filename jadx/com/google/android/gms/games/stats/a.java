package com.google.android.gms.games.stats;

import A3.b;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class a implements Parcelable.Creator {
    static void a(PlayerStatsEntity playerStatsEntity, Parcel parcel, int i5) {
        int a5 = b.a(parcel);
        b.k(parcel, 1, playerStatsEntity.G2());
        b.k(parcel, 2, playerStatsEntity.u());
        b.n(parcel, 3, playerStatsEntity.o2());
        b.n(parcel, 4, playerStatsEntity.l1());
        b.n(parcel, 5, playerStatsEntity.S());
        b.k(parcel, 6, playerStatsEntity.f1());
        b.k(parcel, 7, playerStatsEntity.a0());
        b.f(parcel, 8, playerStatsEntity.zza(), false);
        b.k(parcel, 9, playerStatsEntity.j1());
        b.k(parcel, 10, playerStatsEntity.l2());
        b.k(parcel, 11, playerStatsEntity.r0());
        b.b(parcel, a5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        Bundle bundle = null;
        float f5 = 0.0f;
        float f6 = 0.0f;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        float f7 = 0.0f;
        float f8 = 0.0f;
        float f9 = 0.0f;
        float f10 = 0.0f;
        float f11 = 0.0f;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            switch (A3.a.w(D5)) {
                case 1:
                    f5 = A3.a.B(parcel, D5);
                    break;
                case 2:
                    f6 = A3.a.B(parcel, D5);
                    break;
                case 3:
                    i5 = A3.a.F(parcel, D5);
                    break;
                case 4:
                    i6 = A3.a.F(parcel, D5);
                    break;
                case 5:
                    i7 = A3.a.F(parcel, D5);
                    break;
                case 6:
                    f7 = A3.a.B(parcel, D5);
                    break;
                case 7:
                    f8 = A3.a.B(parcel, D5);
                    break;
                case 8:
                    bundle = A3.a.f(parcel, D5);
                    break;
                case 9:
                    f9 = A3.a.B(parcel, D5);
                    break;
                case 10:
                    f10 = A3.a.B(parcel, D5);
                    break;
                case 11:
                    f11 = A3.a.B(parcel, D5);
                    break;
                default:
                    A3.a.L(parcel, D5);
                    break;
            }
        }
        A3.a.v(parcel, M5);
        return new PlayerStatsEntity(f5, f6, i5, i6, i7, f7, f8, bundle, f9, f10, f11);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new PlayerStatsEntity[i5];
    }
}
