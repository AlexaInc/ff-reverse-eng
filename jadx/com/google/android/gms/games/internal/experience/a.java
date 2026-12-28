package com.google.android.gms.games.internal.experience;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.games.GameEntity;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        long j5 = 0;
        long j6 = 0;
        long j7 = 0;
        String str = null;
        GameEntity gameEntity = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        Uri uri = null;
        int i5 = 0;
        int i6 = 0;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            switch (A3.a.w(D5)) {
                case 1:
                    str = A3.a.q(parcel, D5);
                    break;
                case 2:
                    gameEntity = (GameEntity) A3.a.p(parcel, D5, GameEntity.CREATOR);
                    break;
                case 3:
                    str2 = A3.a.q(parcel, D5);
                    break;
                case 4:
                    str3 = A3.a.q(parcel, D5);
                    break;
                case 5:
                    str4 = A3.a.q(parcel, D5);
                    break;
                case 6:
                    uri = (Uri) A3.a.p(parcel, D5, Uri.CREATOR);
                    break;
                case 7:
                    j5 = A3.a.H(parcel, D5);
                    break;
                case 8:
                    j6 = A3.a.H(parcel, D5);
                    break;
                case 9:
                    j7 = A3.a.H(parcel, D5);
                    break;
                case 10:
                    i5 = A3.a.F(parcel, D5);
                    break;
                case 11:
                    i6 = A3.a.F(parcel, D5);
                    break;
                default:
                    A3.a.L(parcel, D5);
                    break;
            }
        }
        A3.a.v(parcel, M5);
        return new ExperienceEventEntity(str, gameEntity, str2, str3, str4, uri, j5, j6, j7, i5, i6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new ExperienceEventEntity[i5];
    }
}
