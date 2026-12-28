package com.google.android.gms.games;

/* loaded from: /home/user/ff_apk/classes.dex */
final class b extends com.google.android.gms.games.c {
    b() {
    }

    @Override // com.google.android.gms.games.c
    public final com.google.android.gms.games.GameEntity a(android.os.Parcel parcel) {
        java.lang.Integer J22;
        boolean L22;
        boolean I22;
        J22 = com.google.android.gms.common.internal.DowngradeableSafeParcel.J2();
        L22 = com.google.android.gms.games.internal.GamesDowngradeableSafeParcel.L2(J22);
        if (!L22) {
            I22 = com.google.android.gms.common.internal.DowngradeableSafeParcel.I2(com.google.android.gms.games.GameEntity.class.getCanonicalName());
            if (!I22) {
                java.lang.String readString = parcel.readString();
                java.lang.String readString2 = parcel.readString();
                java.lang.String readString3 = parcel.readString();
                java.lang.String readString4 = parcel.readString();
                java.lang.String readString5 = parcel.readString();
                java.lang.String readString6 = parcel.readString();
                java.lang.String readString7 = parcel.readString();
                android.net.Uri parse = readString7 == null ? null : android.net.Uri.parse(readString7);
                java.lang.String readString8 = parcel.readString();
                android.net.Uri parse2 = readString8 == null ? null : android.net.Uri.parse(readString8);
                java.lang.String readString9 = parcel.readString();
                return new com.google.android.gms.games.GameEntity(readString, readString2, readString3, readString4, readString5, readString6, parse, parse2, readString9 != null ? android.net.Uri.parse(readString9) : null, parcel.readInt() > 0, parcel.readInt() > 0, parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt(), false, false, null, null, null, false, false, false, null, false, false);
            }
        }
        return super.a(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        return a(parcel);
    }
}
