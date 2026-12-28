package com.google.android.gms.games.multiplayer;

@com.google.android.apps.common.proguard.UsedByReflection("GamesGmsClientImpl.java")
@java.lang.Deprecated
/* loaded from: /home/user/ff_apk/classes.dex */
public final class ParticipantEntity extends com.google.android.gms.games.internal.GamesDowngradeableSafeParcel {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.games.multiplayer.ParticipantEntity> CREATOR = new com.google.android.gms.games.multiplayer.a();

    ParticipantEntity() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        if (!K2()) {
            A3.b.b(parcel, A3.b.a(parcel));
            return;
        }
        parcel.writeString("unsupported");
        parcel.writeString("unsupported");
        parcel.writeString(null);
        parcel.writeString(null);
        parcel.writeInt(0);
        parcel.writeString("unsupported");
        parcel.writeInt(0);
        parcel.writeInt(0);
    }
}
