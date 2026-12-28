package com.google.android.gms.games.internal.game;

/* loaded from: /home/user/ff_apk/classes.dex */
final class a extends com.google.android.gms.games.internal.game.b {
    a() {
    }

    @Override // com.google.android.gms.games.internal.game.b
    public final com.google.android.gms.games.internal.game.GameBadgeEntity a(android.os.Parcel parcel) {
        java.lang.Integer J22;
        boolean L22;
        boolean I22;
        J22 = com.google.android.gms.common.internal.DowngradeableSafeParcel.J2();
        L22 = com.google.android.gms.games.internal.GamesDowngradeableSafeParcel.L2(J22);
        if (!L22) {
            I22 = com.google.android.gms.common.internal.DowngradeableSafeParcel.I2(com.google.android.gms.games.internal.game.GameBadgeEntity.class.getCanonicalName());
            if (!I22) {
                int readInt = parcel.readInt();
                java.lang.String readString = parcel.readString();
                java.lang.String readString2 = parcel.readString();
                java.lang.String readString3 = parcel.readString();
                return new com.google.android.gms.games.internal.game.GameBadgeEntity(readInt, readString, readString2, readString3 == null ? null : android.net.Uri.parse(readString3));
            }
        }
        return super.a(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        return a(parcel);
    }
}
