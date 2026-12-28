package com.google.android.gms.games.multiplayer.realtime;

/* loaded from: /home/user/ff_apk/classes.dex */
final class b extends com.google.android.gms.games.multiplayer.realtime.c {
    b() {
    }

    @Override // com.google.android.gms.games.multiplayer.realtime.c
    public final com.google.android.gms.games.multiplayer.realtime.RoomEntity a(android.os.Parcel parcel) {
        java.lang.Integer J22;
        boolean L22;
        boolean I22;
        J22 = com.google.android.gms.common.internal.DowngradeableSafeParcel.J2();
        L22 = com.google.android.gms.games.internal.GamesDowngradeableSafeParcel.L2(J22);
        if (!L22) {
            I22 = com.google.android.gms.common.internal.DowngradeableSafeParcel.I2(com.google.android.gms.games.multiplayer.realtime.RoomEntity.class.getCanonicalName());
            if (!I22) {
                return new com.google.android.gms.games.multiplayer.realtime.RoomEntity();
            }
        }
        return super.a(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        return a(parcel);
    }
}
