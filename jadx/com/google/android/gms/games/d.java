package com.google.android.gms.games;

import android.net.Uri;
import android.os.Parcel;
import com.google.android.gms.common.internal.DowngradeableSafeParcel;
import com.google.android.gms.games.internal.GamesDowngradeableSafeParcel;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class d extends e {
    d() {
    }

    @Override // com.google.android.gms.games.e
    public final PlayerEntity a(Parcel parcel) {
        Integer J22;
        boolean L22;
        boolean I22;
        J22 = DowngradeableSafeParcel.J2();
        L22 = GamesDowngradeableSafeParcel.L2(J22);
        if (!L22) {
            I22 = DowngradeableSafeParcel.I2(PlayerEntity.class.getCanonicalName());
            if (!I22) {
                String readString = parcel.readString();
                String readString2 = parcel.readString();
                String readString3 = parcel.readString();
                String readString4 = parcel.readString();
                return new PlayerEntity(readString, readString2, readString3 == null ? null : Uri.parse(readString3), readString4 != null ? Uri.parse(readString4) : null, parcel.readLong(), -1, -1L, null, null, null, null, null, true, false, parcel.readString(), parcel.readString(), null, null, null, null, -1L, null, null, false, null);
            }
        }
        return super.a(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        return a(parcel);
    }
}
