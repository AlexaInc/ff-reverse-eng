package com.google.android.gms.games.internal.game;

import android.net.Uri;
import android.os.Parcel;
import com.google.android.gms.common.internal.DowngradeableSafeParcel;
import com.google.android.gms.games.internal.GamesDowngradeableSafeParcel;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class a extends b {
    a() {
    }

    @Override // com.google.android.gms.games.internal.game.b
    public final GameBadgeEntity a(Parcel parcel) {
        Integer J22;
        boolean L22;
        boolean I22;
        J22 = DowngradeableSafeParcel.J2();
        L22 = GamesDowngradeableSafeParcel.L2(J22);
        if (!L22) {
            I22 = DowngradeableSafeParcel.I2(GameBadgeEntity.class.getCanonicalName());
            if (!I22) {
                int readInt = parcel.readInt();
                String readString = parcel.readString();
                String readString2 = parcel.readString();
                String readString3 = parcel.readString();
                return new GameBadgeEntity(readInt, readString, readString2, readString3 == null ? null : Uri.parse(readString3));
            }
        }
        return super.a(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        return a(parcel);
    }
}
