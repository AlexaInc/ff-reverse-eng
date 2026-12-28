package com.google.android.gms.games.snapshot;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.games.GameEntity;
import com.google.android.gms.games.PlayerEntity;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        GameEntity gameEntity = null;
        PlayerEntity playerEntity = null;
        String str = null;
        Uri uri = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        long j5 = 0;
        long j6 = 0;
        long j7 = 0;
        float f5 = 0.0f;
        boolean z5 = false;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            switch (A3.a.w(D5)) {
                case 1:
                    gameEntity = (GameEntity) A3.a.p(parcel, D5, GameEntity.CREATOR);
                    break;
                case 2:
                    playerEntity = (PlayerEntity) A3.a.p(parcel, D5, PlayerEntity.CREATOR);
                    break;
                case 3:
                    str = A3.a.q(parcel, D5);
                    break;
                case 4:
                default:
                    A3.a.L(parcel, D5);
                    break;
                case 5:
                    uri = (Uri) A3.a.p(parcel, D5, Uri.CREATOR);
                    break;
                case 6:
                    str2 = A3.a.q(parcel, D5);
                    break;
                case 7:
                    str3 = A3.a.q(parcel, D5);
                    break;
                case 8:
                    str4 = A3.a.q(parcel, D5);
                    break;
                case 9:
                    j5 = A3.a.H(parcel, D5);
                    break;
                case 10:
                    j6 = A3.a.H(parcel, D5);
                    break;
                case 11:
                    f5 = A3.a.B(parcel, D5);
                    break;
                case 12:
                    str5 = A3.a.q(parcel, D5);
                    break;
                case 13:
                    z5 = A3.a.x(parcel, D5);
                    break;
                case 14:
                    j7 = A3.a.H(parcel, D5);
                    break;
                case 15:
                    str6 = A3.a.q(parcel, D5);
                    break;
            }
        }
        A3.a.v(parcel, M5);
        return new SnapshotMetadataEntity(gameEntity, playerEntity, str, uri, str2, str3, str4, j5, j6, f5, str5, z5, j7, str6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new SnapshotMetadataEntity[i5];
    }
}
