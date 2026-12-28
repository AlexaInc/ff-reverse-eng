package com.google.android.gms.games.multiplayer.realtime;

@com.google.android.apps.common.proguard.UsedByReflection("GamesGmsClientImpl.java")
@java.lang.Deprecated
/* loaded from: /home/user/ff_apk/classes.dex */
public final class RoomEntity extends com.google.android.gms.games.internal.GamesDowngradeableSafeParcel {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.games.multiplayer.realtime.RoomEntity> CREATOR = new com.google.android.gms.games.multiplayer.realtime.b();

    RoomEntity() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        if (!K2()) {
            A3.b.b(parcel, A3.b.a(parcel));
            return;
        }
        parcel.writeString("unsupported");
        parcel.writeString("unsupported");
        parcel.writeLong(0L);
        parcel.writeInt(0);
        parcel.writeString("unsupported");
        parcel.writeInt(-1);
        parcel.writeBundle(null);
        parcel.writeInt(0);
    }
}
