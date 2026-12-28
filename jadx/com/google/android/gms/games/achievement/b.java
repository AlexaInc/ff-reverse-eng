package com.google.android.gms.games.achievement;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.games.PlayerEntity;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        String str = null;
        String str2 = null;
        String str3 = null;
        Uri uri = null;
        String str4 = null;
        Uri uri2 = null;
        String str5 = null;
        String str6 = null;
        PlayerEntity playerEntity = null;
        String str7 = null;
        String str8 = null;
        long j5 = 0;
        long j6 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        float f5 = -1.0f;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            switch (A3.a.w(D5)) {
                case 1:
                    str = A3.a.q(parcel, D5);
                    break;
                case 2:
                    i5 = A3.a.F(parcel, D5);
                    break;
                case 3:
                    str2 = A3.a.q(parcel, D5);
                    break;
                case 4:
                    str3 = A3.a.q(parcel, D5);
                    break;
                case 5:
                    uri = (Uri) A3.a.p(parcel, D5, Uri.CREATOR);
                    break;
                case 6:
                    str4 = A3.a.q(parcel, D5);
                    break;
                case 7:
                    uri2 = (Uri) A3.a.p(parcel, D5, Uri.CREATOR);
                    break;
                case 8:
                    str5 = A3.a.q(parcel, D5);
                    break;
                case 9:
                    i6 = A3.a.F(parcel, D5);
                    break;
                case 10:
                    str6 = A3.a.q(parcel, D5);
                    break;
                case 11:
                    playerEntity = (PlayerEntity) A3.a.p(parcel, D5, PlayerEntity.CREATOR);
                    break;
                case 12:
                    i7 = A3.a.F(parcel, D5);
                    break;
                case 13:
                    i8 = A3.a.F(parcel, D5);
                    break;
                case 14:
                    str7 = A3.a.q(parcel, D5);
                    break;
                case 15:
                    j5 = A3.a.H(parcel, D5);
                    break;
                case 16:
                    j6 = A3.a.H(parcel, D5);
                    break;
                case 17:
                    f5 = A3.a.B(parcel, D5);
                    break;
                case 18:
                    str8 = A3.a.q(parcel, D5);
                    break;
                default:
                    A3.a.L(parcel, D5);
                    break;
            }
        }
        A3.a.v(parcel, M5);
        return new AchievementEntity(str, i5, str2, str3, uri, str4, uri2, str5, i6, str6, playerEntity, i7, i8, str7, j5, j6, f5, str8);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new AchievementEntity[i5];
    }
}
