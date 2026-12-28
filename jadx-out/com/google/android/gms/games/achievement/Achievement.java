package com.google.android.gms.games.achievement;

/* loaded from: /home/user/ff_apk/classes.dex */
public interface Achievement extends y3.e, android.os.Parcelable {
    long E0();

    java.lang.String G();

    long P1();

    java.lang.String X();

    java.lang.String a();

    java.lang.String c1();

    int e2();

    java.lang.String getDescription();

    java.lang.String getName();

    @com.google.android.gms.common.annotation.KeepName
    @java.lang.Deprecated
    java.lang.String getRevealedImageUrl();

    int getState();

    int getType();

    @com.google.android.gms.common.annotation.KeepName
    @java.lang.Deprecated
    java.lang.String getUnlockedImageUrl();

    android.net.Uri h1();

    int r1();

    android.net.Uri x();

    float zza();

    com.google.android.gms.games.Player zzb();
}
