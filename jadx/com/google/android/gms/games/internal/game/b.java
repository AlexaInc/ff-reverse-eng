package com.google.android.gms.games.internal.game;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class b implements Parcelable.Creator {
    public GameBadgeEntity a(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        String str = null;
        String str2 = null;
        Uri uri = null;
        int i5 = 0;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            int w5 = A3.a.w(D5);
            if (w5 == 1) {
                i5 = A3.a.F(parcel, D5);
            } else if (w5 == 2) {
                str = A3.a.q(parcel, D5);
            } else if (w5 == 3) {
                str2 = A3.a.q(parcel, D5);
            } else if (w5 != 4) {
                A3.a.L(parcel, D5);
            } else {
                uri = (Uri) A3.a.p(parcel, D5, Uri.CREATOR);
            }
        }
        A3.a.v(parcel, M5);
        return new GameBadgeEntity(i5, str, str2, uri);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new GameBadgeEntity[i5];
    }
}
