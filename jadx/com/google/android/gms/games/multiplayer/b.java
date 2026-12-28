package com.google.android.gms.games.multiplayer;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class b implements Parcelable.Creator {
    public ParticipantEntity a(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            A3.a.w(D5);
            A3.a.L(parcel, D5);
        }
        A3.a.v(parcel, M5);
        return new ParticipantEntity();
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new ParticipantEntity[i5];
    }
}
